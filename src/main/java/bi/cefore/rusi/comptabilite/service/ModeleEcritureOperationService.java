package bi.cefore.rusi.comptabilite.service;

import bi.cefore.rusi.comptabilite.dto.request.SaisiePieceRequest;
import bi.cefore.rusi.shared.exception.BusinessException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Modèles d'écritures (formules de montant) et écritures récurrentes (abonnements) générées automatiquement en brouillon.
 * Formules acceptées : MONTANT, MONTANT*0.18, MONTANT/1.18, MONTANT*18%, constantes et parenthèses.
 */
@Service
public class ModeleEcritureOperationService {

    private static final Logger LOG = LoggerFactory.getLogger(ModeleEcritureOperationService.class);
    private final JdbcTemplate jdbc;
    private final ComptabilisationService comptabilisation;

    public ModeleEcritureOperationService(JdbcTemplate jdbc, ComptabilisationService comptabilisation) {
        this.jdbc = jdbc;
        this.comptabilisation = comptabilisation;
    }

    /**
     * Prépare la saisie d'une pièce à partir d'un modèle (la grille est ensuite modifiable dans l'écran de saisie).
     */
    public SaisiePieceRequest appliquer(Long modeleId, BigDecimal montant, LocalDate date, String libelle, Long tiersId) {
        Map<String, Object> m = jdbc.queryForMap("SELECT id, journal_id, libelle FROM modeles_ecritures WHERE id = ? AND deleted_at IS NULL", modeleId);
        List<SaisiePieceRequest.Ligne> lignes = new ArrayList<>();
        for (Map<String, Object> l : jdbc.queryForList("SELECT ml.compte_comptable_id, ml.sens, ml.formule_montant, ml.libelle, c.exige_tiers "
                + "FROM modeles_ecritures_lignes ml JOIN comptes_comptables c ON c.id = ml.compte_comptable_id "
                + "WHERE ml.modele_ecriture_id = ? AND ml.deleted_at IS NULL ORDER BY ml.ordre_ligne", modeleId)) {
            BigDecimal v = evaluer(l.get("formule_montant") == null ? "MONTANT" : String.valueOf(l.get("formule_montant")), montant);
            boolean debit = "DEBIT".equalsIgnoreCase(String.valueOf(l.get("sens"))) || "D".equalsIgnoreCase(String.valueOf(l.get("sens")));
            Object exige = l.get("exige_tiers");
            boolean exigeTiers = exige instanceof Boolean ? (Boolean) exige : exige != null && !"0".equals(String.valueOf(exige));
            lignes.add(new SaisiePieceRequest.Ligne(((Number) l.get("compte_comptable_id")).longValue(), exigeTiers ? tiersId : null,
                    l.get("libelle") == null ? libelle : String.valueOf(l.get("libelle")), debit ? v : BigDecimal.ZERO, debit ? BigDecimal.ZERO : v,
                    null, null, null, null, null, null, null, null, null));
        }
        return new SaisiePieceRequest(null, ((Number) m.get("journal_id")).longValue(), date == null ? LocalDate.now() : date,
                libelle == null ? String.valueOf(m.get("libelle")) : libelle, null, "OD", null, null, lignes);
    }

    /**
     * Exécution quotidienne (02:00) des écritures récurrentes arrivées à échéance.
     */
    @Scheduled(cron = "0 0 2 * * *")
    public void executerPlanifiees() {
        executerEcheances(LocalDate.now());
    }

    @Transactional
    public int executerEcheances(LocalDate jusquA) {
        int n = 0;
        for (Map<String, Object> r : jdbc.queryForList("SELECT er.*, me.journal_id, me.libelle AS modele_libelle FROM ecritures_recurrentes er "
                + "JOIN modeles_ecritures me ON me.id = er.modele_ecriture_id WHERE er.deleted_at IS NULL AND er.statut IN ('ACTIF','ACTIVE') "
                + "AND COALESCE(er.prochaine_execution, er.date_debut) <= ? AND (er.date_fin IS NULL OR er.date_fin >= COALESCE(er.prochaine_execution, er.date_debut))",
                jusquA)) {
            LocalDate d = r.get("prochaine_execution") != null ? ((Date) r.get("prochaine_execution")).toLocalDate() : ((Date) r.get("date_debut")).toLocalDate();
            try {
                SaisiePieceRequest s = appliquer(((Number) r.get("modele_ecriture_id")).longValue(), BigDecimal.ZERO, d,
                        String.valueOf(r.get("libelle")), null);
                List<ComptabilisationService.LigneGeneree> lg = new ArrayList<>();
                for (SaisiePieceRequest.Ligne l : s.lignes()) {
                    lg.add(new ComptabilisationService.LigneGeneree(l.compteComptableId(), l.tiersId(), l.libelle(), l.debit(), l.credit(), null, null));
                }
                comptabilisation.genererBrouillon(((Number) r.get("entite_id")).longValue(), s.journalId(), d, s.libelle(), "RECURRENTE",
                        "comptabilite", "ecritures_recurrentes", ((Number) r.get("id")).longValue(), lg);
                jdbc.update("UPDATE ecritures_recurrentes SET derniere_execution = NOW(), prochaine_execution = ? WHERE id = ?",
                        suivante(d, String.valueOf(r.get("periodicite"))), r.get("id"));
                n++;
            } catch (RuntimeException e) {
                LOG.warn("Écriture récurrente #{} non générée : {}", r.get("id"), e.getMessage());
            }
        }
        return n;
    }

    static LocalDate suivante(LocalDate d, String periodicite) {
        String p = periodicite == null ? "MENSUELLE" : periodicite.toUpperCase();
        if (p.startsWith("HEBDO")) {
            return d.plusWeeks(1);
        }
        if (p.startsWith("TRIM")) {
            return d.plusMonths(3);
        }
        if (p.startsWith("SEM")) {
            return d.plusMonths(6);
        }
        if (p.startsWith("ANN")) {
            return d.plusYears(1);
        }
        if (p.startsWith("QUOT")) {
            return d.plusDays(1);
        }
        return d.plusMonths(1);
    }

    // ------------------------------------------------------------- évaluateur de formules

    public static BigDecimal evaluer(String formule, BigDecimal montant) {
        String f = formule.toUpperCase().replace(" ", "").replace(",", ".");
        if (f.isEmpty()) {
            return BigDecimal.ZERO;
        }
        Parseur p = new Parseur(f, montant == null ? BigDecimal.ZERO : montant);
        BigDecimal v = p.expression();
        if (p.pos != f.length()) {
            throw new BusinessException("FORMULE", "Formule de montant invalide : " + formule);
        }
        return v.setScale(4, RoundingMode.HALF_UP);
    }

    private static final class Parseur {
        private final String s;
        private final BigDecimal montant;
        private int pos;

        Parseur(String s, BigDecimal montant) {
            this.s = s;
            this.montant = montant;
        }

        BigDecimal expression() {
            BigDecimal v = terme();
            while (pos < s.length() && (s.charAt(pos) == '+' || s.charAt(pos) == '-')) {
                char op = s.charAt(pos++);
                BigDecimal t = terme();
                v = op == '+' ? v.add(t) : v.subtract(t);
            }
            return v;
        }

        BigDecimal terme() {
            BigDecimal v = facteur();
            while (pos < s.length() && (s.charAt(pos) == '*' || s.charAt(pos) == '/')) {
                char op = s.charAt(pos++);
                BigDecimal f = facteur();
                if (op == '*') {
                    v = v.multiply(f);
                } else {
                    if (f.signum() == 0) {
                        throw new BusinessException("FORMULE", "Division par zéro dans la formule.");
                    }
                    v = v.divide(f, 10, RoundingMode.HALF_UP);
                }
            }
            return v;
        }

        BigDecimal facteur() {
            if (pos >= s.length()) {
                throw new BusinessException("FORMULE", "Formule incomplète.");
            }
            char c = s.charAt(pos);
            BigDecimal v;
            if (c == '(') {
                pos++;
                v = expression();
                if (pos >= s.length() || s.charAt(pos) != ')') {
                    throw new BusinessException("FORMULE", "Parenthèse manquante.");
                }
                pos++;
            } else if (c == '-') {
                pos++;
                v = facteur().negate();
            } else if (s.startsWith("MONTANT", pos)) {
                pos += 7;
                v = montant;
            } else {
                int d = pos;
                while (pos < s.length() && (Character.isDigit(s.charAt(pos)) || s.charAt(pos) == '.')) {
                    pos++;
                }
                if (d == pos) {
                    throw new BusinessException("FORMULE", "Caractère inattendu dans la formule : " + c);
                }
                v = new BigDecimal(s.substring(d, pos));
            }
            if (pos < s.length() && s.charAt(pos) == '%') {
                pos++;
                v = v.divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);
            }
            return v;
        }
    }
}
