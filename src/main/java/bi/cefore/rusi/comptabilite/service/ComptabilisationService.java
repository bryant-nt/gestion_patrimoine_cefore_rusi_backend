package bi.cefore.rusi.comptabilite.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.comptabilite.dto.request.SaisiePieceRequest;
import bi.cefore.rusi.comptabilite.dto.response.PieceDetailResponse;
import bi.cefore.rusi.comptabilite.entity.OperationExtourne;
import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.entity.PieceComptableLigne;
import bi.cefore.rusi.comptabilite.enums.StatutPieceComptable;
import bi.cefore.rusi.comptabilite.repository.LignePieceRepository;
import bi.cefore.rusi.comptabilite.repository.OperationExtourneRepository;
import bi.cefore.rusi.comptabilite.repository.PieceComptableRepository;
import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.AccessDeniedBusinessException;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.exception.ResourceNotFoundException;
import bi.cefore.rusi.shared.util.MoneyUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Moteur comptable : saisie des pièces, contrôles (équilibre, période ouverte, comptes autorisés, tiers et
 * analytique obligatoires), circuit de validation, comptabilisation avec numérotation sans trou, extourne,
 * duplication et génération automatique d'écritures depuis les autres modules.
 */
@Service
public class ComptabilisationService {

    private final PieceComptableRepository pieces;
    private final LignePieceRepository lignes;
    private final OperationExtourneRepository extournes;
    private final JdbcTemplate jdbc;
    private final GenerateurNumeroService numeros;
    private final ParametreService parametres;
    private final AuditService audit;
    private final RequestContext ctx;
    private final DataScopeService scope;
    private final bi.cefore.rusi.tresorerie.service.AlimentationTresorerieService tresorerie;

    public ComptabilisationService(PieceComptableRepository pieces, LignePieceRepository lignes, OperationExtourneRepository extournes,
                                   JdbcTemplate jdbc, GenerateurNumeroService numeros, ParametreService parametres, AuditService audit,
                                   RequestContext ctx, DataScopeService scope, bi.cefore.rusi.tresorerie.service.AlimentationTresorerieService tresorerie) {
        this.tresorerie = tresorerie;
        this.pieces = pieces;
        this.lignes = lignes;
        this.extournes = extournes;
        this.jdbc = jdbc;
        this.numeros = numeros;
        this.parametres = parametres;
        this.audit = audit;
        this.ctx = ctx;
        this.scope = scope;
    }

    /**
     * Ligne d'écriture générée automatiquement par un module (achats, paie, trésorerie, stocks…).
     */
    public record LigneGeneree(Long compteId, Long tiersId, String libelle, BigDecimal debit, BigDecimal credit, Long projetId,
                               LocalDate dateEcheance) {

        public static LigneGeneree debit(Long compte, Long tiers, String libelle, BigDecimal montant) {
            return new LigneGeneree(compte, tiers, libelle, montant, BigDecimal.ZERO, null, null);
        }

        public static LigneGeneree credit(Long compte, Long tiers, String libelle, BigDecimal montant) {
            return new LigneGeneree(compte, tiers, libelle, BigDecimal.ZERO, montant, null, null);
        }

        public LigneGeneree avecProjet(Long projet) {
            return new LigneGeneree(compteId, tiersId, libelle, debit, credit, projet, dateEcheance);
        }

        public LigneGeneree avecEcheance(LocalDate d) {
            return new LigneGeneree(compteId, tiersId, libelle, debit, credit, projetId, d);
        }
    }

    /** Période et exercice résolus pour une date. */
    record Periode(Long periodeId, String statutPeriode, Long exerciceId, String codeExercice, String statutExercice) {
    }

    /** Compte comptable et ses règles de saisie. */
    record Compte(Long id, String numero, boolean accepteEcriture, boolean actif, boolean exigeTiers, boolean exigeAnalytique) {
    }

    // =================================================================== saisie

    @Transactional
    public PieceComptable enregistrer(SaisiePieceRequest r) {
        Long entiteId = ctx.entiteId();
        scope.verifierEntite(entiteId);
        PieceComptable p;
        if (r.id() != null) {
            p = charger(r.id());
            StatutPieceComptable st = StatutPieceComptable.valueOf(p.getStatut());
            if (!st.estModifiable()) {
                throw new BusinessException("PIECE_VERROUILLEE", "Seule une pièce en brouillon ou rejetée peut être modifiée (statut actuel : " + p.getStatut() + ").");
            }
            lignes.deleteAll(lignes.findByPieceComptableIdOrderByOrdreLigneAsc(p.getId()));
            lignes.flush();
        } else {
            p = new PieceComptable();
            p.setEntiteId(entiteId);
            p.setCreePar(SecurityUtils.utilisateurIdCourant());
            p.setTypePiece(r.typePiece() == null || r.typePiece().isBlank() ? "OD" : r.typePiece());
        }
        if (r.typePiece() != null && !r.typePiece().isBlank()) {
            p.setTypePiece(r.typePiece());
        }
        remplirEntete(p, p.getEntiteId(), r.journalId(), r.datePiece(), r.libelle(), r.referenceExterne(), r.deviseId(), r.dateEcheance());
        p.setStatut(StatutPieceComptable.BROUILLON.name());
        p.setMotifRejet(null);
        p = pieces.save(p);
        int[] dec = decimales(p.getDeviseId());
        BigDecimal td = BigDecimal.ZERO;
        BigDecimal tc = BigDecimal.ZERO;
        int ordre = 1;
        List<PieceComptableLigne> aSauver = new ArrayList<>();
        for (SaisiePieceRequest.Ligne l : r.lignes()) {
            BigDecimal d = MoneyUtils.arrondir(MoneyUtils.nz(l.debit()), dec[0], mode(dec));
            BigDecimal c = MoneyUtils.arrondir(MoneyUtils.nz(l.credit()), dec[0], mode(dec));
            if (d.signum() == 0 && c.signum() == 0) {
                continue;
            }
            PieceComptableLigne pl = new PieceComptableLigne();
            pl.setPieceComptableId(p.getId());
            pl.setEntiteId(p.getEntiteId());
            pl.setCompteComptableId(l.compteComptableId());
            pl.setTiersId(l.tiersId());
            pl.setLibelle(l.libelle() == null || l.libelle().isBlank() ? p.getLibelle() : l.libelle());
            pl.setDebit(d);
            pl.setCredit(c);
            pl.setProjetId(l.projetId());
            pl.setCentreCoutId(l.centreCoutId());
            pl.setAxeAnalytiqueId(l.axeAnalytiqueId());
            pl.setDateEcheance(l.dateEcheance() != null ? l.dateEcheance() : r.dateEcheance());
            pl.setReference(l.reference());
            pl.setDeviseId(l.deviseId() == null ? p.getDeviseId() : l.deviseId());
            pl.setMontantDeviseOrigine(l.montantDevise());
            pl.setTauxChange(l.tauxChange());
            pl.setQuantite(l.quantite());
            pl.setOrdreLigne(ordre++);
            aSauver.add(pl);
            td = td.add(d);
            tc = tc.add(c);
        }
        if (aSauver.isEmpty()) {
            throw new BusinessException("PIECE_VIDE", "La pièce doit comporter au moins une ligne avec un montant.");
        }
        controlerLignes(aSauver);
        lignes.saveAll(aSauver);
        p.setTotalDebit(td);
        p.setTotalCredit(tc);
        p = pieces.save(p);
        audit.action("comptabilite", "pieces_comptables", p.getId(), p.getEntiteId(), r.id() == null ? "CREATION" : "MODIFICATION",
                "Saisie de pièce : " + p.getLibelle() + " (D " + td + " / C " + tc + ")");
        return p;
    }

    // =================================================================== circuit de validation

    @Transactional
    public PieceComptable soumettre(Long id) {
        PieceComptable p = charger(id);
        exigerStatut(p, StatutPieceComptable.BROUILLON, StatutPieceComptable.REJETEE);
        verifierEquilibre(p);
        return changerStatut(p, StatutPieceComptable.SOUMISE, null);
    }

    @Transactional
    public PieceComptable controler(Long id) {
        PieceComptable p = charger(id);
        exigerStatut(p, StatutPieceComptable.SOUMISE);
        verifierEquilibre(p);
        p.setControlePar(SecurityUtils.utilisateurIdCourant());
        return changerStatut(p, StatutPieceComptable.CONTROLEE, null);
    }

    @Transactional
    public PieceComptable approuver(Long id) {
        PieceComptable p = charger(id);
        exigerStatut(p, StatutPieceComptable.SOUMISE, StatutPieceComptable.CONTROLEE);
        p.setApprouvePar(SecurityUtils.utilisateurIdCourant());
        return changerStatut(p, StatutPieceComptable.APPROUVEE, null);
    }

    @Transactional
    public PieceComptable rejeter(Long id, String motif) {
        PieceComptable p = charger(id);
        exigerStatut(p, StatutPieceComptable.SOUMISE, StatutPieceComptable.CONTROLEE, StatutPieceComptable.APPROUVEE);
        if (motif == null || motif.isBlank()) {
            throw new BusinessException("MOTIF_OBLIGATOIRE", "Le motif de rejet est obligatoire.");
        }
        p.setMotifRejet(motif);
        return changerStatut(p, StatutPieceComptable.REJETEE, motif);
    }

    /**
     * Comptabilisation : contrôles complets, attribution du numéro définitif sans trou, verrouillage.
     */
    @Transactional
    public PieceComptable comptabiliser(Long id) {
        PieceComptable p = charger(id);
        if (parametres.booleen(p.getEntiteId(), "SEPARATION_TACHES_PIECES", false)
                && Objects.equals(p.getCreePar(), SecurityUtils.utilisateurIdCourant())) {
            throw new BusinessException("SEPARATION_TACHES", "Séparation des tâches : l'auteur de la saisie ne peut pas la comptabiliser.");
        }
        return comptabiliserInterne(p);
    }

    @Transactional
    public List<Map<String, Object>> comptabiliserLot(List<Long> ids) {
        List<Map<String, Object>> res = new ArrayList<>();
        for (Long id : ids) {
            Map<String, Object> r = new HashMap<>();
            r.put("id", id);
            PieceComptable p = comptabiliser(id);
            r.put("numeroPiece", p.getNumeroPiece());
            r.put("statut", p.getStatut());
            res.add(r);
        }
        return res;
    }

    public PieceComptable comptabiliserInterne(PieceComptable p) {
        exigerStatut(p, StatutPieceComptable.BROUILLON, StatutPieceComptable.SOUMISE, StatutPieceComptable.CONTROLEE, StatutPieceComptable.APPROUVEE);
        Periode per = periode(p.getEntiteId(), p.getDatePiece());
        p.setPeriodeComptableId(per.periodeId());
        p.setExerciceComptableId(per.exerciceId());
        List<PieceComptableLigne> ls = lignes.findByPieceComptableIdOrderByOrdreLigneAsc(p.getId());
        controlerLignes(ls);
        verifierEquilibre(p, ls);
        Map<String, Object> j = jdbc.queryForMap("SELECT code, est_actif FROM journaux_comptables WHERE id = ?", p.getJournalId());
        String numero = numeros.numeroPiece(p.getEntiteId(), p.getJournalId(), per.exerciceId(), String.valueOf(j.get("code")), per.codeExercice());
        p.setNumeroPiece(numero);
        p.setDateComptabilisation(LocalDateTime.now());
        p.setComptabilisePar(SecurityUtils.utilisateurIdCourant());
        p.setDateValidation(LocalDateTime.now());
        p.setStatut(StatutPieceComptable.COMPTABILISEE.name());
        PieceComptable saved = pieces.save(p);
        historiser(saved, "COMPTABILISATION", null);
        // la trésorerie suit la comptabilité : lignes sur 56x (banques) et 57x (caisses) → mouvements de trésorerie
        tresorerie.apresComptabilisation(saved.getId(), saved.getNumeroPiece());
        return saved;
    }

    /**
     * Extourne (contrepassation) : une pièce comptabilisée n'est jamais modifiée ni supprimée.
     */
    @Transactional
    public PieceComptable extourner(Long id, LocalDate date, String motif) {
        PieceComptable o = charger(id);
        exigerStatut(o, StatutPieceComptable.COMPTABILISEE);
        if (motif == null || motif.isBlank()) {
            throw new BusinessException("MOTIF_OBLIGATOIRE", "Le motif de l'extourne est obligatoire.");
        }
        LocalDate d = date == null ? LocalDate.now() : date;
        PieceComptable x = new PieceComptable();
        x.setEntiteId(o.getEntiteId());
        x.setTypePiece("EXTOURNE");
        x.setCreePar(SecurityUtils.utilisateurIdCourant());
        remplirEntete(x, o.getEntiteId(), o.getJournalId(), d, tronquer("Extourne " + o.getNumeroPiece() + " — " + motif, 255),
                o.getNumeroPiece(), o.getDeviseId(), null);
        x.setPieceExtourneeId(o.getId());
        x.setSourceModule(o.getSourceModule());
        x.setSourceId(o.getSourceId());
        x.setTotalDebit(o.getTotalCredit());
        x.setTotalCredit(o.getTotalDebit());
        x.setStatut(StatutPieceComptable.BROUILLON.name());
        x = pieces.save(x);
        List<PieceComptableLigne> copies = new ArrayList<>();
        for (PieceComptableLigne l : lignes.findByPieceComptableIdOrderByOrdreLigneAsc(o.getId())) {
            PieceComptableLigne c = copier(l, x.getId());
            c.setDebit(l.getCredit());
            c.setCredit(l.getDebit());
            copies.add(c);
        }
        lignes.saveAll(copies);
        x = comptabiliserInterne(x);
        o.setStatut(StatutPieceComptable.EXTOURNEE.name());
        pieces.save(o);
        OperationExtourne op = new OperationExtourne();
        op.setPieceOrigineId(o.getId());
        op.setPieceExtourneId(x.getId());
        op.setDateExtourne(d);
        op.setMotif(motif);
        op.setUtilisateurId(SecurityUtils.utilisateurIdCourant());
        op.setStatut("EFFECTUEE");
        extournes.save(op);
        historiser(o, "EXTOURNE", motif);
        return x;
    }

    @Transactional
    public PieceComptable dupliquer(Long id) {
        PieceComptable o = charger(id);
        PieceComptable n = new PieceComptable();
        n.setEntiteId(o.getEntiteId());
        n.setTypePiece(o.getTypePiece());
        n.setCreePar(SecurityUtils.utilisateurIdCourant());
        remplirEntete(n, o.getEntiteId(), o.getJournalId(), LocalDate.now(), o.getLibelle(), o.getReferenceExterne(), o.getDeviseId(), null);
        n.setTotalDebit(o.getTotalDebit());
        n.setTotalCredit(o.getTotalCredit());
        n.setStatut(StatutPieceComptable.BROUILLON.name());
        n = pieces.save(n);
        List<PieceComptableLigne> copies = new ArrayList<>();
        for (PieceComptableLigne l : lignes.findByPieceComptableIdOrderByOrdreLigneAsc(o.getId())) {
            copies.add(copier(l, n.getId()));
        }
        lignes.saveAll(copies);
        return n;
    }

    @Transactional
    public void supprimerBrouillon(Long id) {
        PieceComptable p = charger(id);
        if (!StatutPieceComptable.valueOf(p.getStatut()).estModifiable()) {
            throw new BusinessException("PIECE_VERROUILLEE", "Seul un brouillon ou une pièce rejetée peut être supprimé.");
        }
        p.setDeletedAt(LocalDateTime.now());
        pieces.save(p);
        historiser(p, "SUPPRESSION", null);
    }

    // =================================================================== génération automatique

    /**
     * Génère une pièce depuis un module métier. La pièce est comptabilisée directement si le paramètre
     * COMPTABILISATION_AUTOMATIQUE vaut true, sinon elle reste en brouillon pour contrôle.
     */
    @Transactional
    public PieceComptable generer(Long entiteId, String parametreJournal, LocalDate date, String libelle, String typePiece,
                                  String module, String table, Long sourceId, List<LigneGeneree> lignesGen) {
        Long journalId = parametres.journal(entiteId, parametreJournal);
        return genererSurJournal(entiteId, journalId, date, libelle, typePiece, module, table, sourceId, lignesGen);
    }

    @Transactional
    public PieceComptable genererSurJournal(Long entiteId, Long journalId, LocalDate date, String libelle, String typePiece,
                                            String module, String table, Long sourceId, List<LigneGeneree> lignesGen) {
        return genererInterne(entiteId, journalId, date, libelle, typePiece, module, table, sourceId, lignesGen,
                parametres.booleen(entiteId, "COMPTABILISATION_AUTOMATIQUE", true));
    }

    /**
     * Génère une pièce en brouillon (écritures récurrentes, imports) : elle sera contrôlée puis comptabilisée par un comptable.
     */
    @Transactional
    public PieceComptable genererBrouillon(Long entiteId, Long journalId, LocalDate date, String libelle, String typePiece,
                                           String module, String table, Long sourceId, List<LigneGeneree> lignesGen) {
        return genererInterne(entiteId, journalId, date, libelle, typePiece, module, table, sourceId, lignesGen, false);
    }

    private PieceComptable genererInterne(Long entiteId, Long journalId, LocalDate date, String libelle, String typePiece,
                                          String module, String table, Long sourceId, List<LigneGeneree> lignesGen, boolean comptabiliser) {
        PieceComptable p = new PieceComptable();
        p.setEntiteId(entiteId);
        p.setTypePiece(typePiece);
        p.setCreePar(SecurityUtils.utilisateurIdCourant());
        remplirEntete(p, entiteId, journalId, date, tronquer(libelle, 255), table + "#" + sourceId, null, null);
        p.setSourceModule(module);
        p.setSourceId(table + ":" + sourceId);
        p.setStatut(StatutPieceComptable.BROUILLON.name());
        p = pieces.save(p);
        int[] dec = decimales(p.getDeviseId());
        BigDecimal td = BigDecimal.ZERO;
        BigDecimal tc = BigDecimal.ZERO;
        int ordre = 1;
        List<PieceComptableLigne> ls = new ArrayList<>();
        for (LigneGeneree g : lignesGen) {
            BigDecimal d = MoneyUtils.arrondir(MoneyUtils.nz(g.debit()), dec[0], mode(dec));
            BigDecimal c = MoneyUtils.arrondir(MoneyUtils.nz(g.credit()), dec[0], mode(dec));
            if (d.signum() == 0 && c.signum() == 0) {
                continue;
            }
            if (d.signum() < 0) {
                c = c.add(d.negate());
                d = BigDecimal.ZERO;
            }
            if (c.signum() < 0) {
                d = d.add(c.negate());
                c = BigDecimal.ZERO;
            }
            PieceComptableLigne l = new PieceComptableLigne();
            l.setPieceComptableId(p.getId());
            l.setEntiteId(entiteId);
            l.setCompteComptableId(g.compteId());
            l.setTiersId(g.tiersId());
            l.setLibelle(tronquer(g.libelle() == null ? libelle : g.libelle(), 255));
            l.setDebit(d);
            l.setCredit(c);
            l.setProjetId(g.projetId());
            l.setDateEcheance(g.dateEcheance());
            l.setDeviseId(p.getDeviseId());
            l.setOrdreLigne(ordre++);
            ls.add(l);
            td = td.add(d);
            tc = tc.add(c);
        }
        BigDecimal ecart = td.subtract(tc);
        BigDecimal unite = BigDecimal.ONE.movePointLeft(dec[0]).multiply(BigDecimal.valueOf(Math.max(ls.size(), 1)));
        if (ecart.signum() != 0 && ecart.abs().compareTo(unite) <= 0) {
            PieceComptableLigne a = new PieceComptableLigne();
            a.setPieceComptableId(p.getId());
            a.setEntiteId(entiteId);
            a.setLibelle("Écart d'arrondi");
            a.setDeviseId(p.getDeviseId());
            a.setOrdreLigne(ordre);
            if (ecart.signum() > 0) {
                a.setCompteComptableId(parametres.compte(entiteId, "COMPTE_ECART_PRODUIT"));
                a.setDebit(BigDecimal.ZERO);
                a.setCredit(ecart);
                tc = tc.add(ecart);
            } else {
                a.setCompteComptableId(parametres.compte(entiteId, "COMPTE_ECART_CHARGE"));
                a.setDebit(ecart.negate());
                a.setCredit(BigDecimal.ZERO);
                td = td.add(ecart.negate());
            }
            ls.add(a);
        }
        controlerLignes(ls);
        lignes.saveAll(ls);
        p.setTotalDebit(td);
        p.setTotalCredit(tc);
        p = pieces.save(p);
        verifierEquilibre(p, ls);
        if (comptabiliser) {
            p = comptabiliserInterne(p);
        }
        jdbc.update("INSERT INTO generations_comptables (entite_id, source_module, source_table, source_id, piece_comptable_id, date_generation, "
                        + "statut, genere_par, created_at) VALUES (?,?,?,?,?,?,?,?,?)",
                entiteId, module, table, sourceId, p.getId(), Timestamp.valueOf(LocalDateTime.now()), "GENEREE",
                SecurityUtils.utilisateurIdCourant(), Timestamp.valueOf(LocalDateTime.now()));
        return p;
    }

    // =================================================================== consultation

    public PieceDetailResponse detail(Long id) {
        charger(id);
        Map<String, Object> piece = jdbc.queryForMap(
                "SELECT p.*, j.code AS journal_code, j.libelle AS journal_libelle, e.code AS exercice_code, per.libelle AS periode_libelle, "
                        + "d.code AS devise_code, d.nombre_decimales, CONCAT(COALESCE(u.prenom,''),' ',COALESCE(u.nom,'')) AS cree_par_nom, "
                        + "CONCAT(COALESCE(uc.prenom,''),' ',COALESCE(uc.nom,'')) AS comptabilise_par_nom "
                        + "FROM pieces_comptables p JOIN journaux_comptables j ON j.id = p.journal_id "
                        + "LEFT JOIN exercices_comptables e ON e.id = p.exercice_comptable_id "
                        + "LEFT JOIN periodes_comptables per ON per.id = p.periode_comptable_id LEFT JOIN devises d ON d.id = p.devise_id "
                        + "LEFT JOIN utilisateurs u ON u.id = p.cree_par LEFT JOIN utilisateurs uc ON uc.id = p.comptabilise_par WHERE p.id = ?", id);
        List<Map<String, Object>> ls = jdbc.queryForList(
                "SELECT l.*, c.numero_compte, c.libelle AS compte_libelle, t.code AS tiers_code, t.nom AS tiers_nom, pr.code AS projet_code "
                        + "FROM pieces_comptables_lignes l JOIN comptes_comptables c ON c.id = l.compte_comptable_id "
                        + "LEFT JOIN tiers t ON t.id = l.tiers_id LEFT JOIN projets pr ON pr.id = l.projet_id "
                        + "WHERE l.piece_comptable_id = ? AND l.deleted_at IS NULL ORDER BY l.ordre_ligne", id);
        BigDecimal td = BigDecimal.ZERO;
        BigDecimal tc = BigDecimal.ZERO;
        for (Map<String, Object> l : ls) {
            td = td.add((BigDecimal) l.get("debit"));
            tc = tc.add((BigDecimal) l.get("credit"));
        }
        return new PieceDetailResponse(piece, ls, td.compareTo(tc) == 0 && td.signum() > 0, td, tc);
    }

    public PieceComptable charger(Long id) {
        PieceComptable p = pieces.findById(id).orElseThrow(() -> new ResourceNotFoundException("pieces_comptables", id));
        if (p.getDeletedAt() != null) {
            throw new ResourceNotFoundException("pieces_comptables", id);
        }
        if (!scope.estAutorisee(p.getEntiteId())) {
            throw new AccessDeniedBusinessException("Pièce hors de votre périmètre.");
        }
        return p;
    }

    // =================================================================== contrôles

    private void remplirEntete(PieceComptable p, Long entiteId, Long journalId, LocalDate date, String libelle, String reference,
                               Long deviseId, LocalDate echeance) {
        if (date == null) {
            throw new BusinessException("DATE_OBLIGATOIRE", "La date de la pièce est obligatoire.");
        }
        List<Map<String, Object>> j = jdbc.queryForList("SELECT entite_id, est_actif FROM journaux_comptables WHERE id = ? AND deleted_at IS NULL", journalId);
        if (j.isEmpty()) {
            throw new BusinessException("JOURNAL", "Journal comptable introuvable.");
        }
        if (!Objects.equals(((Number) j.get(0).get("entite_id")).longValue(), entiteId)) {
            throw new BusinessException("JOURNAL", "Le journal n'appartient pas à l'entité de la pièce.");
        }
        if (Boolean.FALSE.equals(j.get(0).get("est_actif"))) {
            throw new BusinessException("JOURNAL", "Le journal est inactif.");
        }
        Periode per = periode(entiteId, date);
        p.setJournalId(journalId);
        p.setDatePiece(date);
        p.setPeriodeComptableId(per.periodeId());
        p.setExerciceComptableId(per.exerciceId());
        p.setLibelle(libelle);
        p.setReferenceExterne(reference);
        p.setDateEcheance(echeance);
        p.setDeviseId(deviseId != null ? deviseId : deviseBase(entiteId));
    }

    Periode periode(Long entiteId, LocalDate date) {
        List<Map<String, Object>> rs = jdbc.queryForList(
                "SELECT p.id, p.statut, e.id AS exercice_id, e.code, e.statut AS statut_exercice FROM periodes_comptables p "
                        + "JOIN exercices_comptables e ON e.id = p.exercice_comptable_id WHERE e.entite_id = ? AND p.date_debut <= ? "
                        + "AND p.date_fin >= ? AND p.deleted_at IS NULL AND e.deleted_at IS NULL ORDER BY p.id LIMIT 1", entiteId, date, date);
        if (rs.isEmpty()) {
            throw new BusinessException("PERIODE_INEXISTANTE", "Aucune période comptable ne couvre la date " + date + " pour cette entité.");
        }
        Map<String, Object> r = rs.get(0);
        Periode p = new Periode(((Number) r.get("id")).longValue(), String.valueOf(r.get("statut")), ((Number) r.get("exercice_id")).longValue(),
                String.valueOf(r.get("code")), String.valueOf(r.get("statut_exercice")));
        if (!"OUVERT".equals(p.statutExercice())) {
            throw new BusinessException("EXERCICE_CLOTURE", "L'exercice " + p.codeExercice() + " n'est pas ouvert : saisie impossible.");
        }
        if (!"OUVERTE".equals(p.statutPeriode())) {
            throw new BusinessException("PERIODE_CLOTUREE", "La période du " + date + " est clôturée : saisie impossible.");
        }
        return p;
    }

    private void controlerLignes(List<PieceComptableLigne> ls) {
        if (ls.isEmpty()) {
            return;
        }
        StringJoiner ids = new StringJoiner(",");
        for (PieceComptableLigne l : ls) {
            if (l.getCompteComptableId() == null) {
                throw new BusinessException("COMPTE_OBLIGATOIRE", "Chaque ligne doit avoir un compte.");
            }
            if (MoneyUtils.nz(l.getDebit()).signum() < 0 || MoneyUtils.nz(l.getCredit()).signum() < 0) {
                throw new BusinessException("MONTANT_NEGATIF", "Les montants au débit et au crédit doivent être positifs.");
            }
            if (MoneyUtils.nz(l.getDebit()).signum() > 0 && MoneyUtils.nz(l.getCredit()).signum() > 0) {
                throw new BusinessException("DEBIT_CREDIT", "Une ligne ne peut pas être à la fois au débit et au crédit.");
            }
            ids.add(String.valueOf(l.getCompteComptableId().longValue()));
        }
        Map<Long, Compte> comptes = new HashMap<>();
        for (Map<String, Object> r : jdbc.queryForList("SELECT id, numero_compte, accepte_ecriture, est_actif, exige_tiers, exige_analytique "
                + "FROM comptes_comptables WHERE deleted_at IS NULL AND id IN (" + ids + ")")) {
            Compte c = new Compte(((Number) r.get("id")).longValue(), String.valueOf(r.get("numero_compte")), vrai(r.get("accepte_ecriture")),
                    vrai(r.get("est_actif")), vrai(r.get("exige_tiers")), vrai(r.get("exige_analytique")));
            comptes.put(c.id(), c);
        }
        for (PieceComptableLigne l : ls) {
            Compte c = comptes.get(l.getCompteComptableId());
            if (c == null) {
                throw new BusinessException("COMPTE_INEXISTANT", "Compte comptable introuvable (#" + l.getCompteComptableId() + ").");
            }
            if (!c.actif()) {
                throw new BusinessException("COMPTE_INACTIF", "Le compte " + c.numero() + " est inactif.");
            }
            if (!c.accepteEcriture()) {
                throw new BusinessException("COMPTE_TOTALISATEUR", "Le compte " + c.numero() + " est un compte de regroupement : choisissez un sous-compte.");
            }
            if (c.exigeTiers() && l.getTiersId() == null) {
                throw new BusinessException("TIERS_OBLIGATOIRE", "Le compte " + c.numero() + " exige un tiers (compte auxiliaire).");
            }
            if (c.exigeAnalytique() && l.getProjetId() == null && l.getCentreCoutId() == null && l.getAxeAnalytiqueId() == null) {
                throw new BusinessException("ANALYTIQUE_OBLIGATOIRE", "Le compte " + c.numero() + " exige une imputation analytique.");
            }
        }
    }

    private void verifierEquilibre(PieceComptable p) {
        verifierEquilibre(p, lignes.findByPieceComptableIdOrderByOrdreLigneAsc(p.getId()));
    }

    private void verifierEquilibre(PieceComptable p, List<PieceComptableLigne> ls) {
        BigDecimal d = BigDecimal.ZERO;
        BigDecimal c = BigDecimal.ZERO;
        for (PieceComptableLigne l : ls) {
            d = d.add(MoneyUtils.nz(l.getDebit()));
            c = c.add(MoneyUtils.nz(l.getCredit()));
        }
        if (d.signum() == 0) {
            throw new BusinessException("PIECE_VIDE", "La pièce ne comporte aucun montant.");
        }
        if (d.compareTo(c) != 0) {
            throw new BusinessException("PIECE_DESEQUILIBREE", "Pièce déséquilibrée : total débit " + d.toPlainString()
                    + " ≠ total crédit " + c.toPlainString() + " (écart " + d.subtract(c).toPlainString() + ").");
        }
    }

    private void exigerStatut(PieceComptable p, StatutPieceComptable... autorises) {
        for (StatutPieceComptable s : autorises) {
            if (s.name().equals(p.getStatut())) {
                return;
            }
        }
        throw new BusinessException("STATUT_INVALIDE", "Opération impossible pour une pièce au statut « " + p.getStatut() + " ».");
    }

    private PieceComptable changerStatut(PieceComptable p, StatutPieceComptable s, String motif) {
        String ancien = p.getStatut();
        p.setStatut(s.name());
        PieceComptable saved = pieces.save(p);
        jdbc.update("INSERT INTO historique_statuts (entite_id, module_source, table_source, enregistrement_id, ancien_statut, nouveau_statut, motif, "
                        + "modifie_par, date_modification, adresse_ip, created_at) VALUES (?,?,?,?,?,?,?,?,?,?,?)",
                p.getEntiteId(), "comptabilite", "pieces_comptables", p.getId(), ancien, s.name(), motif, SecurityUtils.utilisateurIdCourant(),
                Timestamp.valueOf(LocalDateTime.now()), ctx.adresseIp(), Timestamp.valueOf(LocalDateTime.now()));
        audit.action("comptabilite", "pieces_comptables", p.getId(), p.getEntiteId(), s == StatutPieceComptable.REJETEE ? "REJET" : "VALIDATION",
                "Pièce " + ancien + " → " + s.name());
        return saved;
    }

    private void historiser(PieceComptable p, String action, String motif) {
        audit.action("comptabilite", "pieces_comptables", p.getId(), p.getEntiteId(), "COMPTABILISATION".equals(action) ? "VALIDATION" : "MODIFICATION",
                action + " pièce " + (p.getNumeroPiece() == null ? "#" + p.getId() : p.getNumeroPiece()) + (motif == null ? "" : " — " + motif));
    }

    private PieceComptableLigne copier(PieceComptableLigne l, Long pieceId) {
        PieceComptableLigne c = new PieceComptableLigne();
        c.setPieceComptableId(pieceId);
        c.setEntiteId(l.getEntiteId());
        c.setCompteComptableId(l.getCompteComptableId());
        c.setTiersId(l.getTiersId());
        c.setDeviseId(l.getDeviseId());
        c.setAxeAnalytiqueId(l.getAxeAnalytiqueId());
        c.setProjetId(l.getProjetId());
        c.setCentreCoutId(l.getCentreCoutId());
        c.setLibelle(l.getLibelle());
        c.setDebit(l.getDebit());
        c.setCredit(l.getCredit());
        c.setMontantDeviseOrigine(l.getMontantDeviseOrigine());
        c.setTauxChange(l.getTauxChange());
        c.setReference(l.getReference());
        c.setOrdreLigne(l.getOrdreLigne());
        c.setDateEcheance(l.getDateEcheance());
        c.setQuantite(l.getQuantite());
        return c;
    }

    Long deviseBase(Long entiteId) {
        List<Long> d = jdbc.queryForList("SELECT devise_base_id FROM entites WHERE id = ? AND devise_base_id IS NOT NULL", Long.class, entiteId);
        if (!d.isEmpty()) {
            return d.get(0);
        }
        List<Long> b = jdbc.queryForList("SELECT id FROM devises WHERE est_devise_base = TRUE ORDER BY id LIMIT 1", Long.class);
        return b.isEmpty() ? null : b.get(0);
    }

    int[] decimales(Long deviseId) {
        if (deviseId == null) {
            return new int[] {2, 0};
        }
        List<Map<String, Object>> r = jdbc.queryForList("SELECT nombre_decimales, mode_arrondi FROM devises WHERE id = ?", deviseId);
        if (r.isEmpty()) {
            return new int[] {2, 0};
        }
        int dec = ((Number) r.get(0).get("nombre_decimales")).intValue();
        String mode = String.valueOf(r.get(0).get("mode_arrondi"));
        return new int[] {dec, "HALF_EVEN".equals(mode) ? 1 : ("DOWN".equals(mode) ? 2 : 0)};
    }

    private static String mode(int[] dec) {
        return dec[1] == 1 ? "HALF_EVEN" : (dec[1] == 2 ? "DOWN" : "HALF_UP");
    }

    private static boolean vrai(Object o) {
        if (o instanceof Boolean) {
            return (Boolean) o;
        }
        if (o instanceof Number) {
            return ((Number) o).intValue() != 0;
        }
        return o != null && "true".equalsIgnoreCase(String.valueOf(o));
    }

    static String tronquer(String s, int n) {
        return s == null ? null : (s.length() > n ? s.substring(0, n) : s);
    }
}
