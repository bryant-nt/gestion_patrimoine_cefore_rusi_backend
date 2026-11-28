package bi.cefore.rusi.comptabilite.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Clôtures comptables : contrôle préalable, clôture et réouverture de période, clôture annuelle avec
 * génération des à-nouveaux (soldes des classes 1 à 5 et affectation du résultat) dans l'exercice suivant.
 */
@Service
public class ClotureExerciceService {

    private final JdbcTemplate jdbc;
    private final ComptabilisationService comptabilisation;
    private final ParametreService parametres;
    private final AuditService audit;
    private final DataScopeService scope;

    public ClotureExerciceService(JdbcTemplate jdbc, ComptabilisationService comptabilisation, ParametreService parametres,
                                   AuditService audit, DataScopeService scope) {
        this.jdbc = jdbc;
        this.comptabilisation = comptabilisation;
        this.parametres = parametres;
        this.audit = audit;
        this.scope = scope;
    }

    public Map<String, Object> controle(Long exerciceId) {
        Map<String, Object> ex = exercice(exerciceId);
        Long entite = ((Number) ex.get("entite_id")).longValue();
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("exercice", ex.get("code"));
        r.put("statut", ex.get("statut"));
        r.put("piecesNonComptabilisees", jdbc.queryForObject("SELECT COUNT(*) FROM pieces_comptables WHERE exercice_comptable_id = ? AND deleted_at IS NULL "
                + "AND statut IN ('BROUILLON','SOUMISE','CONTROLEE','APPROUVEE')", Long.class, exerciceId));
        r.put("periodesOuvertes", jdbc.queryForObject("SELECT COUNT(*) FROM periodes_comptables WHERE exercice_comptable_id = ? AND statut = 'OUVERTE' "
                + "AND deleted_at IS NULL", Long.class, exerciceId));
        String attente = parametres.valeur(entite, "COMPTE_ATTENTE", "4711");
        r.put("soldeCompteAttente", jdbc.queryForObject("SELECT COALESCE(SUM(debit - credit), 0) FROM v_grand_livre WHERE exercice_comptable_id = ? "
                + "AND numero_compte LIKE ?", BigDecimal.class, exerciceId, attente + "%"));
        r.put("resultat", jdbc.queryForObject("SELECT COALESCE(SUM(credit - debit), 0) FROM v_grand_livre WHERE exercice_comptable_id = ? "
                + "AND classe IN ('6','7','8')", BigDecimal.class, exerciceId));
        Map<String, Object> eq = jdbc.queryForMap("SELECT COALESCE(SUM(debit),0) AS d, COALESCE(SUM(credit),0) AS c FROM v_grand_livre WHERE exercice_comptable_id = ?",
                exerciceId);
        r.put("balanceEquilibree", ((BigDecimal) eq.get("d")).compareTo((BigDecimal) eq.get("c")) == 0);
        List<String> bloquants = new ArrayList<>();
        if (((Number) r.get("piecesNonComptabilisees")).longValue() > 0) {
            bloquants.add("Des pièces ne sont pas comptabilisées (comptabilisez-les ou supprimez les brouillons).");
        }
        if (((BigDecimal) r.get("soldeCompteAttente")).signum() != 0) {
            bloquants.add("Le compte d'attente n'est pas soldé.");
        }
        r.put("bloquants", bloquants);
        r.put("cloturePossible", bloquants.isEmpty() && "OUVERT".equals(ex.get("statut")));
        return r;
    }

    @Transactional
    public void cloturerPeriode(Long periodeId, String motif) {
        Map<String, Object> p = jdbc.queryForMap("SELECT p.*, e.entite_id, e.statut AS statut_exercice FROM periodes_comptables p "
                + "JOIN exercices_comptables e ON e.id = p.exercice_comptable_id WHERE p.id = ?", periodeId);
        Long entite = ((Number) p.get("entite_id")).longValue();
        scope.verifierEntite(entite);
        if (!"OUVERTE".equals(p.get("statut"))) {
            throw new BusinessException("PERIODE", "La période est déjà clôturée.");
        }
        Long enCours = jdbc.queryForObject("SELECT COUNT(*) FROM pieces_comptables WHERE periode_comptable_id = ? AND deleted_at IS NULL "
                + "AND statut IN ('BROUILLON','SOUMISE','CONTROLEE','APPROUVEE')", Long.class, periodeId);
        if (enCours != null && enCours > 0) {
            throw new BusinessException("PERIODE", enCours + " pièce(s) non comptabilisée(s) dans la période : clôture impossible.");
        }
        jdbc.update("UPDATE periodes_comptables SET statut = 'CLOTUREE', updated_at = ? WHERE id = ?", Timestamp.valueOf(LocalDateTime.now()), periodeId);
        enregistrerCloture(entite, ((Number) p.get("exercice_comptable_id")).longValue(), periodeId, "PERIODE", motif, "OUVERTE", "CLOTUREE");
    }

    @Transactional
    public void rouvrirPeriode(Long periodeId, String motif) {
        Map<String, Object> p = jdbc.queryForMap("SELECT p.*, e.entite_id, e.statut AS statut_exercice FROM periodes_comptables p "
                + "JOIN exercices_comptables e ON e.id = p.exercice_comptable_id WHERE p.id = ?", periodeId);
        Long entite = ((Number) p.get("entite_id")).longValue();
        scope.verifierEntite(entite);
        if (!"OUVERT".equals(p.get("statut_exercice"))) {
            throw new BusinessException("EXERCICE", "L'exercice est clôturé : rouvrez d'abord l'exercice.");
        }
        exigerMotif(motif);
        jdbc.update("UPDATE periodes_comptables SET statut = 'OUVERTE', updated_at = ? WHERE id = ?", Timestamp.valueOf(LocalDateTime.now()), periodeId);
        enregistrerCloture(entite, ((Number) p.get("exercice_comptable_id")).longValue(), periodeId, "REOUVERTURE_PERIODE", motif, "CLOTUREE", "OUVERTE");
    }

    /**
     * Clôture annuelle : contrôles, clôture des périodes, création de l'exercice suivant si besoin,
     * pièce d'à-nouveaux comptabilisée dans le journal AN et traçabilité (soldes d'ouverture, reports).
     */
    @Transactional
    public Map<String, Object> cloturerExercice(Long exerciceId, String motif) {
        Map<String, Object> ex = exercice(exerciceId);
        Long entite = ((Number) ex.get("entite_id")).longValue();
        Map<String, Object> ctrl = controle(exerciceId);
        if (!Boolean.TRUE.equals(ctrl.get("cloturePossible"))) {
            throw new BusinessException("CLOTURE", "Clôture impossible : " + String.join(" ", castList(ctrl.get("bloquants"))));
        }
        LocalDate fin = ((Date) ex.get("date_fin")).toLocalDate();
        LocalDate debut = ((Date) ex.get("date_debut")).toLocalDate();
        Long suivantId = exerciceSuivant(entite, ex, debut, fin);
        LocalDate dateAn = fin.plusDays(1);
        List<ComptabilisationService.LigneGeneree> lignes = new ArrayList<>();
        List<Map<String, Object>> soldes = jdbc.queryForList("SELECT v.compte_comptable_id, v.numero_compte, v.tiers_id, SUM(v.debit - v.credit) AS solde "
                + "FROM v_grand_livre v WHERE v.exercice_comptable_id = ? AND v.classe IN ('1','2','3','4','5') "
                + "GROUP BY v.compte_comptable_id, v.numero_compte, v.tiers_id HAVING SUM(v.debit - v.credit) <> 0 ORDER BY v.numero_compte", exerciceId);
        for (Map<String, Object> s : soldes) {
            BigDecimal v = (BigDecimal) s.get("solde");
            Long compte = ((Number) s.get("compte_comptable_id")).longValue();
            Long tiers = s.get("tiers_id") == null ? null : ((Number) s.get("tiers_id")).longValue();
            lignes.add(v.signum() > 0 ? ComptabilisationService.LigneGeneree.debit(compte, tiers, "À-nouveau " + s.get("numero_compte"), v)
                    : ComptabilisationService.LigneGeneree.credit(compte, tiers, "À-nouveau " + s.get("numero_compte"), v.negate()));
        }
        BigDecimal resultat = (BigDecimal) ctrl.get("resultat");
        if (resultat.signum() > 0) {
            lignes.add(ComptabilisationService.LigneGeneree.credit(parametres.compte(entite, "COMPTE_RESULTAT_BENEFICE"), null,
                    "Résultat de l'exercice " + ex.get("code"), resultat));
        } else if (resultat.signum() < 0) {
            lignes.add(ComptabilisationService.LigneGeneree.debit(parametres.compte(entite, "COMPTE_RESULTAT_PERTE"), null,
                    "Résultat de l'exercice " + ex.get("code"), resultat.negate()));
        }
        jdbc.update("UPDATE periodes_comptables SET statut = 'CLOTUREE', updated_at = NOW() WHERE exercice_comptable_id = ? AND statut = 'OUVERTE'", exerciceId);
        PieceComptable an = null;
        if (!lignes.isEmpty()) {
            Long journalAn = parametres.journal(entite, "JOURNAL_AN");
            an = comptabilisation.genererSurJournal(entite, journalAn, dateAn, "À-nouveaux de l'exercice " + ex.get("code"), "OUVERTURE",
                    "comptabilite", "exercices_comptables", exerciceId, lignes);
            if (!"COMPTABILISEE".equals(an.getStatut())) {
                an = comptabilisation.comptabiliserInterne(an);
            }
            for (Map<String, Object> s : soldes) {
                BigDecimal v = (BigDecimal) s.get("solde");
                jdbc.update("INSERT INTO soldes_ouverture (entite_id, exercice_comptable_id, compte_comptable_id, devise_id, tiers_id, debit, credit, "
                                + "reference_origine, piece_comptable_id, date_generation, genere_par, statut, created_at) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)",
                        entite, suivantId, s.get("compte_comptable_id"), an.getDeviseId(), s.get("tiers_id"), v.signum() > 0 ? v : BigDecimal.ZERO,
                        v.signum() < 0 ? v.negate() : BigDecimal.ZERO, "Clôture " + ex.get("code"), an.getId(), Timestamp.valueOf(LocalDateTime.now()),
                        SecurityUtils.utilisateurIdCourant(), "GENERE", Timestamp.valueOf(LocalDateTime.now()));
                jdbc.update("INSERT INTO reports_a_nouveau (entite_id, exercice_origine_id, exercice_destination_id, compte_comptable_id, tiers_id, debit, credit, "
                                + "devise_id, date_report, piece_comptable_id, genere_par, statut, created_at) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)",
                        entite, exerciceId, suivantId, s.get("compte_comptable_id"), s.get("tiers_id"), v.signum() > 0 ? v : BigDecimal.ZERO,
                        v.signum() < 0 ? v.negate() : BigDecimal.ZERO, an.getDeviseId(), Timestamp.valueOf(LocalDateTime.now()), an.getId(),
                        SecurityUtils.utilisateurIdCourant(), "GENERE", Timestamp.valueOf(LocalDateTime.now()));
            }
        }
        jdbc.update("UPDATE exercices_comptables SET statut = 'CLOTURE', updated_at = NOW() WHERE id = ?", exerciceId);
        enregistrerCloture(entite, exerciceId, null, "ANNUELLE", motif, "OUVERT", "CLOTURE");
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("exerciceCloture", ex.get("code"));
        r.put("exerciceSuivantId", suivantId);
        r.put("pieceANouveauId", an == null ? null : an.getId());
        r.put("numeroPieceANouveau", an == null ? null : an.getNumeroPiece());
        r.put("resultat", resultat);
        r.put("comptesReportes", soldes.size());
        return r;
    }

    /**
     * Réouverture exceptionnelle et auditée : la pièce d'à-nouveaux est extournée.
     */
    @Transactional
    public void rouvrirExercice(Long exerciceId, String motif) {
        Map<String, Object> ex = exercice(exerciceId);
        Long entite = ((Number) ex.get("entite_id")).longValue();
        exigerMotif(motif);
        if (!"CLOTURE".equals(ex.get("statut"))) {
            throw new BusinessException("EXERCICE", "L'exercice n'est pas clôturé.");
        }
        List<Long> pieces = jdbc.queryForList("SELECT DISTINCT piece_comptable_id FROM reports_a_nouveau WHERE exercice_origine_id = ? "
                + "AND statut = 'GENERE' AND piece_comptable_id IS NOT NULL", Long.class, exerciceId);
        for (Long pid : pieces) {
            String statut = jdbc.queryForObject("SELECT statut FROM pieces_comptables WHERE id = ?", String.class, pid);
            if ("COMPTABILISEE".equals(statut)) {
                PieceComptable an = comptabilisation.charger(pid);
                comptabilisation.extourner(pid, an.getDatePiece(), "Réouverture de l'exercice " + ex.get("code") + " : " + motif);
            }
        }
        jdbc.update("UPDATE reports_a_nouveau SET statut = 'ANNULE', updated_at = NOW() WHERE exercice_origine_id = ?", exerciceId);
        jdbc.update("UPDATE soldes_ouverture SET statut = 'ANNULE', updated_at = NOW() WHERE reference_origine = ?", "Clôture " + ex.get("code"));
        jdbc.update("UPDATE exercices_comptables SET statut = 'OUVERT', updated_at = NOW() WHERE id = ?", exerciceId);
        jdbc.update("UPDATE periodes_comptables SET statut = 'OUVERTE', updated_at = NOW() WHERE exercice_comptable_id = ? "
                + "AND numero = (SELECT m FROM (SELECT MAX(numero) m FROM periodes_comptables WHERE exercice_comptable_id = ?) x)", exerciceId, exerciceId);
        enregistrerCloture(entite, exerciceId, null, "REOUVERTURE_EXERCICE", motif, "CLOTURE", "OUVERT");
    }

    /**
     * Crée un exercice comptable et ses périodes mensuelles (calendrier libre).
     */
    @Transactional
    public Long creerExercice(Long entiteId, String code, String libelle, LocalDate debut, LocalDate fin, Long exerciceBudgetaireId) {
        scope.verifierEntite(entiteId);
        if (fin.isBefore(debut)) {
            throw new BusinessException("EXERCICE", "La date de fin doit suivre la date de début.");
        }
        List<Long> plan = jdbc.queryForList("SELECT id FROM plans_comptables WHERE est_actif = TRUE AND deleted_at IS NULL ORDER BY id LIMIT 1", Long.class);
        jdbc.update("INSERT INTO exercices_comptables (entite_id, exercice_budgetaire_id, plan_comptable_id, code, libelle, date_debut, date_fin, statut, "
                        + "created_at, created_by) VALUES (?,?,?,?,?,?,?,'OUVERT',NOW(),?)", entiteId, exerciceBudgetaireId, plan.isEmpty() ? null : plan.get(0),
                code, libelle, debut, fin, SecurityUtils.utilisateurIdCourant());
        Long id = jdbc.queryForObject("SELECT id FROM exercices_comptables WHERE entite_id = ? AND code = ?", Long.class, entiteId, code);
        genererPeriodes(id, debut, fin);
        return id;
    }

    @Transactional
    public int genererPeriodes(Long exerciceId, LocalDate debut, LocalDate fin) {
        Long existantes = jdbc.queryForObject("SELECT COUNT(*) FROM periodes_comptables WHERE exercice_comptable_id = ? AND deleted_at IS NULL", Long.class, exerciceId);
        if (existantes != null && existantes > 0) {
            throw new BusinessException("PERIODES", "Les périodes de cet exercice existent déjà.");
        }
        int n = 0;
        LocalDate d = debut;
        while (!d.isAfter(fin)) {
            LocalDate f = YearMonth.from(d).atEndOfMonth();
            if (f.isAfter(fin)) {
                f = fin;
            }
            n++;
            String lib = d.getMonth().getDisplayName(TextStyle.FULL, Locale.FRENCH) + " " + d.getYear();
            jdbc.update("INSERT INTO periodes_comptables (exercice_comptable_id, numero, libelle, date_debut, date_fin, statut, created_at) "
                    + "VALUES (?,?,?,?,?,'OUVERTE',NOW())", exerciceId, n, lib.substring(0, 1).toUpperCase() + lib.substring(1), d, f);
            d = f.plusDays(1);
        }
        return n;
    }

    private Long exerciceSuivant(Long entite, Map<String, Object> ex, LocalDate debut, LocalDate fin) {
        LocalDate nd = fin.plusDays(1);
        List<Long> ids = jdbc.queryForList("SELECT id FROM exercices_comptables WHERE entite_id = ? AND date_debut = ? AND deleted_at IS NULL",
                Long.class, entite, nd);
        if (!ids.isEmpty()) {
            String st = jdbc.queryForObject("SELECT statut FROM exercices_comptables WHERE id = ?", String.class, ids.get(0));
            if (!"OUVERT".equals(st)) {
                throw new BusinessException("EXERCICE", "L'exercice suivant n'est pas ouvert.");
            }
            return ids.get(0);
        }
        long mois = java.time.temporal.ChronoUnit.MONTHS.between(debut.withDayOfMonth(1), fin.withDayOfMonth(1)) + 1;
        LocalDate nf = nd.plusMonths(mois).minusDays(1);
        String code = "EC" + nf.getYear();
        if (code.equals(ex.get("code"))) {
            code = code + "-" + nd.getYear();
        }
        return creerExercice(entite, code, "Exercice comptable " + nd.getYear(), nd, nf, null);
    }

    private void enregistrerCloture(Long entite, Long exerciceId, Long periodeId, String type, String motif, String ancien, String nouveau) {
        Long user = SecurityUtils.utilisateurIdCourant();
        jdbc.update("INSERT INTO clotures_comptables (entite_id, exercice_comptable_id, periode_comptable_id, type_cloture, date_cloture, cloture_par, "
                + "statut, motif, created_at) VALUES (?,?,?,?,NOW(),?,?,?,NOW())", entite, exerciceId, periodeId, type, user, "EFFECTUEE", motif);
        Long cid = jdbc.queryForObject("SELECT MAX(id) FROM clotures_comptables WHERE exercice_comptable_id = ?", Long.class, exerciceId);
        jdbc.update("INSERT INTO historique_clotures (cloture_comptable_id, utilisateur_id, action, ancien_statut, nouveau_statut, motif, date_action, created_at) "
                + "VALUES (?,?,?,?,?,?,NOW(),NOW())", cid, user, type, ancien, nouveau, motif);
        audit.action("comptabilite", periodeId == null ? "exercices_comptables" : "periodes_comptables", periodeId == null ? exerciceId : periodeId,
                entite, "VALIDATION", type + " : " + ancien + " → " + nouveau + (motif == null ? "" : " (" + motif + ")"));
    }

    private Map<String, Object> exercice(Long id) {
        List<Map<String, Object>> rs = jdbc.queryForList("SELECT * FROM exercices_comptables WHERE id = ? AND deleted_at IS NULL", id);
        if (rs.isEmpty()) {
            throw new BusinessException("EXERCICE", "Exercice introuvable.");
        }
        scope.verifierEntite(((Number) rs.get(0).get("entite_id")).longValue());
        return rs.get(0);
    }

    private static void exigerMotif(String motif) {
        if (motif == null || motif.isBlank()) {
            throw new BusinessException("MOTIF_OBLIGATOIRE", "Le motif est obligatoire pour une réouverture.");
        }
    }

    @SuppressWarnings("unchecked")
    private static List<String> castList(Object o) {
        return (List<String>) o;
    }
}
