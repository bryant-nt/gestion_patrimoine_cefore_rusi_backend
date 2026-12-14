package bi.cefore.rusi.tresorerie.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.budget.service.ChaineDepenseService;
import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService.LigneGeneree;
import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.MoneyUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Trésorerie : autorisation et exécution des ordres de paiement, encaissements / décaissements / virements,
 * caisses (ouverture, fermeture, inventaire, écarts) et position de trésorerie. Chaque mouvement réel
 * génère son écriture comptable et met à jour l'exécution budgétaire.
 */
@Service
public class TresorerieOperationService {

    private final JdbcTemplate jdbc;
    private final ComptabilisationService compta;
    private final ChaineDepenseService budget;
    private final ParametreService parametres;
    private final GenerateurNumeroService numeros;
    private final AuditService audit;
    private final DataScopeService scope;
    private final RequestContext ctx;

    public TresorerieOperationService(JdbcTemplate jdbc, ComptabilisationService compta, ChaineDepenseService budget, ParametreService parametres,
                                      GenerateurNumeroService numeros, AuditService audit, DataScopeService scope, RequestContext ctx) {
        this.jdbc = jdbc;
        this.compta = compta;
        this.budget = budget;
        this.parametres = parametres;
        this.numeros = numeros;
        this.audit = audit;
        this.scope = scope;
        this.ctx = ctx;
    }

    /** Exécution d'un ordre de paiement. */
    public record ExecutionPaiementRequest(LocalDate datePaiement, Long compteBancaireId, Long caisseId, Long modePaiementId,
                                           String referenceTransaction, String observations) {
    }

    /** Opération de trésorerie hors chaîne de dépense. */
    public record OperationRequest(String type, LocalDate date, BigDecimal montant, String libelle, Long compteBancaireId, Long caisseId,
                                   Long destinationCompteBancaireId, Long destinationCaisseId, Long compteContrepartieId, Long tiersId,
                                   String reference) {
    }

    /** Compte de trésorerie résolu (banque ou caisse). */
    public record Tresor(Long compteBancaireId, Long caisseId, Long compteComptableId, Long journalId, Long deviseId, String libelle) {
    }

    // =============================================================== ordres de paiement

    @Transactional
    public void autoriserOrdre(Long ordreId) {
        Map<String, Object> o = ordre(ordreId);
        statut(o, "BROUILLON", "PREPARE", "SOUMIS");
        jdbc.update("UPDATE ordres_paiement SET statut = 'AUTORISE', autorise_par = ?, date_autorisation = NOW(), updated_at = NOW() WHERE id = ?",
                SecurityUtils.utilisateurIdCourant(), ordreId);
        audit.action("tresorerie", "ordres_paiement", ordreId, entite(o), "APPROBATION", "Ordre " + o.get("numero_ordre") + " autorisé");
    }

    @Transactional
    public void rejeterOrdre(Long ordreId, String motif) {
        Map<String, Object> o = ordre(ordreId);
        statut(o, "BROUILLON", "PREPARE", "SOUMIS", "AUTORISE");
        if (motif == null || motif.isBlank()) {
            throw new BusinessException("MOTIF_OBLIGATOIRE", "Le motif de rejet est obligatoire.");
        }
        jdbc.update("UPDATE ordres_paiement SET statut = 'REJETE', rejete_par = ?, motif_rejet = ?, updated_at = NOW() WHERE id = ?",
                SecurityUtils.utilisateurIdCourant(), motif, ordreId);
        audit.action("tresorerie", "ordres_paiement", ordreId, entite(o), "REJET", motif);
    }

    /**
     * Paiement effectif : sortie de banque ou de caisse, écriture (fournisseur / trésorerie), imputation budgétaire.
     */
    @Transactional
    public Map<String, Object> executerOrdre(Long ordreId, ExecutionPaiementRequest req) {
        Map<String, Object> o = ordre(ordreId);
        statut(o, "AUTORISE");
        Long entite = entite(o);
        Long cb = req.compteBancaireId() != null ? req.compteBancaireId() : lng(o.get("compte_bancaire_id"));
        Long caisse = req.caisseId() != null ? req.caisseId() : lng(o.get("caisse_id"));
        if ((cb == null) == (caisse == null)) {
            throw new BusinessException("TRESORERIE", "Choisissez soit un compte bancaire, soit une caisse.");
        }
        Tresor t = tresor(entite, cb, caisse);
        BigDecimal montant = (BigDecimal) o.get("montant");
        LocalDate date = req.datePaiement() == null ? LocalDate.now() : req.datePaiement();
        if (caisse != null) {
            BigDecimal solde = soldeCaisse(caisse);
            if (solde.compareTo(montant) < 0) {
                throw new BusinessException("CAISSE_INSUFFISANTE", "Solde de caisse insuffisant (" + solde.toPlainString() + ").");
            }
        }
        Long tiers = lng(o.get("tiers_beneficiaire_id"));
        String lib = "Paiement " + o.get("numero_ordre") + " — " + o.get("objet");
        Long fournisseur = parametres.compteTiers(entite, "COMPTE_FOURNISSEUR", tiers);
        PieceComptable p = compta.genererSurJournal(entite, t.journalId(), date, lib, "PAIEMENT", "tresorerie", "ordres_paiement", ordreId,
                List.of(LigneGeneree.debit(fournisseur, tiers, lib, montant), LigneGeneree.credit(t.compteComptableId(), null, lib, montant)));
        String numero = numeros.prochainNumero(entite, "paiements");
        Long mode = req.modePaiementId() != null ? req.modePaiementId() : lng(o.get("mode_paiement_id"));
        jdbc.update("INSERT INTO paiements (entite_id, exercice_budgetaire_id, ordre_paiement_id, tiers_id, compte_bancaire_id, caisse_id, mode_paiement_id, "
                        + "devise_id, numero_paiement, date_paiement, montant, reference_transaction, statut, execute_par, date_execution, piece_comptable_id, "
                        + "observations, created_at, created_by) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,'EXECUTE',?,NOW(),?,?,NOW(),?)",
                entite, o.get("exercice_budgetaire_id"), ordreId, tiers, cb, caisse, mode, t.deviseId(), numero, date, montant, req.referenceTransaction(),
                SecurityUtils.utilisateurIdCourant(), p.getId(), req.observations(), SecurityUtils.utilisateurIdCourant());
        Long paiementId = jdbc.queryForObject("SELECT id FROM paiements WHERE entite_id = ? AND numero_paiement = ?", Long.class, entite, numero);
        mouvement(entite, t, paiementId, "PAIEMENT", "SORTIE", date, montant, lib, numero, p.getId());
        jdbc.update("UPDATE ordres_paiement SET statut = 'PAYE', compte_bancaire_id = ?, caisse_id = ?, reference_paiement = ?, updated_at = NOW() WHERE id = ?",
                cb, caisse, numero, ordreId);
        budget.imputerPaiement(lng(o.get("ordonnancement_id")), montant);
        audit.action("tresorerie", "paiements", paiementId, entite, "VALIDATION", "Paiement " + numero + " exécuté (" + montant.toPlainString() + ")");
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("paiementId", paiementId);
        r.put("numeroPaiement", numero);
        r.put("pieceComptable", p.getNumeroPiece());
        return r;
    }

    @Transactional
    public void confirmerPaiement(Long paiementId, String referenceBancaire) {
        Map<String, Object> p = jdbc.queryForMap("SELECT * FROM paiements WHERE id = ?", paiementId);
        scope.verifierEntite(entite(p));
        statut(p, "EXECUTE");
        jdbc.update("UPDATE paiements SET statut = 'CONFIRME', confirme_par = ?, date_confirmation = NOW(), reference_bancaire = ?, updated_at = NOW() WHERE id = ?",
                SecurityUtils.utilisateurIdCourant(), referenceBancaire, paiementId);
    }

    @Transactional
    public void annulerPaiement(Long paiementId, String motif) {
        Map<String, Object> p = jdbc.queryForMap("SELECT * FROM paiements WHERE id = ?", paiementId);
        Long entite = entite(p);
        scope.verifierEntite(entite);
        statut(p, "EXECUTE", "CONFIRME");
        if (motif == null || motif.isBlank()) {
            throw new BusinessException("MOTIF_OBLIGATOIRE", "Le motif d'annulation est obligatoire.");
        }
        Long piece = lng(p.get("piece_comptable_id"));
        if (piece != null) {
            compta.extourner(piece, LocalDate.now(), "Annulation paiement " + p.get("numero_paiement") + " : " + motif);
        }
        Tresor t = tresor(entite, lng(p.get("compte_bancaire_id")), lng(p.get("caisse_id")));
        mouvement(entite, t, paiementId, "ANNULATION_PAIEMENT", "ENTREE", LocalDate.now(), (BigDecimal) p.get("montant"),
                "Annulation paiement " + p.get("numero_paiement"), String.valueOf(p.get("numero_paiement")), null);
        jdbc.update("UPDATE paiements SET statut = 'ANNULE', observations = CONCAT(COALESCE(observations,''), ' Annulé : ', ?), updated_at = NOW() WHERE id = ?",
                motif, paiementId);
        Long ordreId = lng(p.get("ordre_paiement_id"));
        if (ordreId != null) {
            Map<String, Object> o = ordre(ordreId);
            jdbc.update("UPDATE ordres_paiement SET statut = 'AUTORISE', updated_at = NOW() WHERE id = ?", ordreId);
            budget.imputerPaiement(lng(o.get("ordonnancement_id")), ((BigDecimal) p.get("montant")).negate());
        }
        audit.action("tresorerie", "paiements", paiementId, entite, "MODIFICATION", "Paiement annulé : " + motif);
    }

    // =============================================================== opérations diverses

    @Transactional
    public Map<String, Object> operation(OperationRequest r) {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        if (r.montant() == null || r.montant().signum() <= 0) {
            throw new BusinessException("MONTANT", "Le montant doit être positif.");
        }
        LocalDate date = r.date() == null ? LocalDate.now() : r.date();
        String type = r.type() == null ? "" : r.type().toUpperCase();
        Tresor src = tresor(entite, r.compteBancaireId(), r.caisseId());
        String lib = r.libelle() == null || r.libelle().isBlank() ? type : r.libelle();
        PieceComptable p;
        switch (type) {
            case "ENCAISSEMENT": {
                Long contre = contrepartie(r, entite, "COMPTE_PRODUIT_DEFAUT");
                p = compta.genererSurJournal(entite, src.journalId(), date, lib, "ENCAISSEMENT", "tresorerie", "mouvements_tresorerie", 0L,
                        List.of(LigneGeneree.debit(src.compteComptableId(), null, lib, r.montant()), LigneGeneree.credit(contre, r.tiersId(), lib, r.montant())));
                mouvement(entite, src, null, "ENCAISSEMENT", "ENTREE", date, r.montant(), lib, r.reference(), p.getId());
                break;
            }
            case "DECAISSEMENT": {
                if (src.caisseId() != null && soldeCaisse(src.caisseId()).compareTo(r.montant()) < 0) {
                    throw new BusinessException("CAISSE_INSUFFISANTE", "Solde de caisse insuffisant.");
                }
                Long contre = contrepartie(r, entite, "COMPTE_CHARGE_DEFAUT");
                p = compta.genererSurJournal(entite, src.journalId(), date, lib, "DECAISSEMENT", "tresorerie", "mouvements_tresorerie", 0L,
                        List.of(LigneGeneree.debit(contre, r.tiersId(), lib, r.montant()), LigneGeneree.credit(src.compteComptableId(), null, lib, r.montant())));
                mouvement(entite, src, null, "DECAISSEMENT", "SORTIE", date, r.montant(), lib, r.reference(), p.getId());
                break;
            }
            case "VIREMENT": {
                Tresor dst = tresor(entite, r.destinationCompteBancaireId(), r.destinationCaisseId());
                if (src.caisseId() != null && soldeCaisse(src.caisseId()).compareTo(r.montant()) < 0) {
                    throw new BusinessException("CAISSE_INSUFFISANTE", "Solde de caisse insuffisant.");
                }
                p = compta.genererSurJournal(entite, src.journalId(), date, lib, "VIREMENT", "tresorerie", "mouvements_tresorerie", 0L,
                        List.of(LigneGeneree.debit(dst.compteComptableId(), null, lib, r.montant()), LigneGeneree.credit(src.compteComptableId(), null, lib, r.montant())));
                mouvement(entite, src, null, "VIREMENT_INTERNE", "SORTIE", date, r.montant(), lib, r.reference(), p.getId());
                mouvement(entite, dst, null, "VIREMENT_INTERNE", "ENTREE", date, r.montant(), lib, r.reference(), p.getId());
                break;
            }
            default:
                throw new BusinessException("TYPE", "Type d'opération inconnu (ENCAISSEMENT, DECAISSEMENT ou VIREMENT).");
        }
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("pieceComptableId", p.getId());
        out.put("numeroPiece", p.getNumeroPiece());
        return out;
    }

    // =============================================================== caisses

    @Transactional
    public Long ouvrirCaisse(Long caisseId, BigDecimal fondCaisse, String observations) {
        Map<String, Object> c = jdbc.queryForMap("SELECT * FROM caisses WHERE id = ?", caisseId);
        Long entite = c.get("entite_id") == null ? ctx.entiteId() : entite(c);
        scope.verifierEntite(entite);
        Long ouvertes = jdbc.queryForObject("SELECT COUNT(*) FROM ouvertures_caisses WHERE caisse_id = ? AND statut = 'OUVERTE' AND deleted_at IS NULL",
                Long.class, caisseId);
        if (ouvertes != null && ouvertes > 0) {
            throw new BusinessException("CAISSE_OUVERTE", "Cette caisse est déjà ouverte.");
        }
        BigDecimal solde = soldeCaisse(caisseId);
        jdbc.update("INSERT INTO ouvertures_caisses (entite_id, caisse_id, date_ouverture, solde_initial, montant_fond_caisse, devise_id, responsable_id, ouvert_par, "
                        + "statut, observations, created_at) VALUES (?,?,NOW(),?,?,?,?,?,'OUVERTE',?,NOW())", entite, caisseId, solde, MoneyUtils.nz(fondCaisse),
                c.get("devise_id"), c.get("responsable_id") != null ? c.get("responsable_id") : SecurityUtils.utilisateurIdCourant(),
                SecurityUtils.utilisateurIdCourant(), observations);
        return jdbc.queryForObject("SELECT MAX(id) FROM ouvertures_caisses WHERE caisse_id = ?", Long.class, caisseId);
    }

    @Transactional
    public Map<String, Object> fermerCaisse(Long ouvertureId, BigDecimal soldePhysique, String motifEcart) {
        Map<String, Object> o = jdbc.queryForMap("SELECT * FROM ouvertures_caisses WHERE id = ?", ouvertureId);
        Long entite = entite(o);
        scope.verifierEntite(entite);
        statut(o, "OUVERTE");
        Long caisseId = lng(o.get("caisse_id"));
        Map<String, Object> mv = jdbc.queryForMap("SELECT COALESCE(SUM(CASE WHEN sens = 'ENTREE' THEN montant ELSE 0 END),0) AS e, "
                + "COALESCE(SUM(CASE WHEN sens = 'SORTIE' THEN montant ELSE 0 END),0) AS s FROM mouvements_caisse WHERE ouverture_caisse_id = ? "
                + "AND statut <> 'ANNULE' AND deleted_at IS NULL", ouvertureId);
        BigDecimal theorique = soldeCaisse(caisseId);
        BigDecimal physique = MoneyUtils.nz(soldePhysique);
        BigDecimal ecart = physique.subtract(theorique);
        if (ecart.signum() != 0) {
            if (motifEcart == null || motifEcart.isBlank()) {
                throw new BusinessException("ECART_CAISSE", "Écart de caisse de " + ecart.toPlainString() + " : le motif est obligatoire.");
            }
            Tresor t = tresor(entite, null, caisseId);
            String lib = "Écart de caisse — " + motifEcart;
            PieceComptable p;
            if (ecart.signum() > 0) {
                p = compta.genererSurJournal(entite, t.journalId(), LocalDate.now(), lib, "ECART_CAISSE", "tresorerie", "ouvertures_caisses", ouvertureId,
                        List.of(LigneGeneree.debit(t.compteComptableId(), null, lib, ecart), LigneGeneree.credit(parametres.compte(entite, "COMPTE_ECART_PRODUIT"), null, lib, ecart)));
                mouvement(entite, t, null, "ECART_CAISSE", "ENTREE", LocalDate.now(), ecart, lib, null, p.getId());
            } else {
                p = compta.genererSurJournal(entite, t.journalId(), LocalDate.now(), lib, "ECART_CAISSE", "tresorerie", "ouvertures_caisses", ouvertureId,
                        List.of(LigneGeneree.debit(parametres.compte(entite, "COMPTE_ECART_CHARGE"), null, lib, ecart.negate()),
                                LigneGeneree.credit(t.compteComptableId(), null, lib, ecart.negate())));
                mouvement(entite, t, null, "ECART_CAISSE", "SORTIE", LocalDate.now(), ecart.negate(), lib, null, p.getId());
            }
        }
        jdbc.update("INSERT INTO fermetures_caisses (ouverture_caisse_id, caisse_id, date_fermeture, solde_theorique, solde_physique, ecart, total_entrees, "
                        + "total_sorties, ferme_par, motif_ecart, statut, created_at) VALUES (?,?,NOW(),?,?,?,?,?,?,?,'FERMEE',NOW())", ouvertureId, caisseId,
                theorique, physique, ecart, mv.get("e"), mv.get("s"), SecurityUtils.utilisateurIdCourant(), motifEcart);
        Long fermetureId = jdbc.queryForObject("SELECT MAX(id) FROM fermetures_caisses WHERE ouverture_caisse_id = ?", Long.class, ouvertureId);
        jdbc.update("INSERT INTO inventaires_caisses (entite_id, caisse_id, fermeture_caisse_id, date_inventaire, solde_theorique, solde_physique, ecart, "
                        + "devise_id, inventorie_par, statut, created_at) VALUES (?,?,?,NOW(),?,?,?,?,?,'VALIDE',NOW())", entite, caisseId, fermetureId, theorique,
                physique, ecart, o.get("devise_id"), SecurityUtils.utilisateurIdCourant());
        jdbc.update("UPDATE ouvertures_caisses SET statut = 'FERMEE', updated_at = NOW() WHERE id = ?", ouvertureId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("soldeTheorique", theorique);
        r.put("soldePhysique", physique);
        r.put("ecart", ecart);
        r.put("totalEntrees", mv.get("e"));
        r.put("totalSorties", mv.get("s"));
        return r;
    }

    // =============================================================== position

    public Map<String, Object> position() {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        List<Map<String, Object>> banques = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        for (Map<String, Object> cb : jdbc.queryForList("SELECT cb.id, cb.code, cb.libelle, cb.numero_masque, b.nom AS banque, d.code AS devise "
                + "FROM comptes_bancaires cb LEFT JOIN banques b ON b.id = cb.banque_id LEFT JOIN devises d ON d.id = cb.devise_id "
                + "WHERE cb.entite_id = ? AND cb.deleted_at IS NULL ORDER BY cb.code", entite)) {
            BigDecimal s = soldeBanque(lng(cb.get("id")));
            cb.put("solde", s);
            BigDecimal enBase = enDeviseDeBase(s, (String) cb.get("devise"));
            cb.put("soldeDeviseBase", enBase);
            if (enBase != null) {
                total = total.add(enBase);
            } else {
                cb.put("horsTotal", true);
            }
            banques.add(cb);
        }
        List<Map<String, Object>> caisses = new ArrayList<>();
        for (Map<String, Object> c : jdbc.queryForList("SELECT c.id, c.code, c.libelle, c.plafond, d.code AS devise, "
                + "(SELECT COUNT(*) FROM ouvertures_caisses o WHERE o.caisse_id = c.id AND o.statut = 'OUVERTE' AND o.deleted_at IS NULL) AS ouverte, "
                + "(SELECT MAX(o.id) FROM ouvertures_caisses o WHERE o.caisse_id = c.id AND o.statut = 'OUVERTE' AND o.deleted_at IS NULL) AS ouverture_id "
                + "FROM caisses c LEFT JOIN devises d ON d.id = c.devise_id WHERE (c.entite_id = ? OR c.entite_id IS NULL) AND c.deleted_at IS NULL ORDER BY c.code", entite)) {
            BigDecimal s = soldeCaisse(lng(c.get("id")));
            c.put("solde", s);
            BigDecimal enBase = enDeviseDeBase(s, (String) c.get("devise"));
            c.put("soldeDeviseBase", enBase);
            if (enBase != null) {
                total = total.add(enBase);
            } else {
                c.put("horsTotal", true);
            }
            caisses.add(c);
        }
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("banques", banques);
        r.put("caisses", caisses);
        r.put("total", total);
        // un compte comptable partagé par plusieurs comptes bancaires empêche de savoir quelle banque a bougé
        r.put("comptesPartages", jdbc.queryForList("SELECT c.numero_compte, GROUP_CONCAT(cb.code ORDER BY cb.code SEPARATOR ', ') AS comptes "
                + "FROM comptes_bancaires cb JOIN comptes_comptables c ON c.id = cb.compte_comptable_id WHERE cb.entite_id = ? AND cb.deleted_at IS NULL "
                + "GROUP BY c.numero_compte HAVING COUNT(*) > 1", entite));
        r.put("ordresAPayer", jdbc.queryForMap("SELECT COUNT(*) AS nombre, COALESCE(SUM(montant),0) AS montant FROM ordres_paiement WHERE entite_id = ? "
                + "AND statut IN ('BROUILLON','AUTORISE') AND deleted_at IS NULL", entite));
        r.put("fluxParMois", jdbc.queryForList("SELECT DATE_FORMAT(date_mouvement, '%Y-%m') AS mois, "
                + "SUM(CASE WHEN sens = 'ENTREE' THEN montant ELSE 0 END) AS entrees, SUM(CASE WHEN sens = 'SORTIE' THEN montant ELSE 0 END) AS sorties "
                + "FROM mouvements_tresorerie WHERE entite_id = ? AND statut <> 'ANNULE' AND deleted_at IS NULL AND date_mouvement >= DATE_SUB(CURDATE(), INTERVAL 12 MONTH) "
                + "GROUP BY DATE_FORMAT(date_mouvement, '%Y-%m') ORDER BY mois", entite));
        return r;
    }

    /**
     * Convertit un solde dans la devise de base (BIF) avec le dernier taux de change saisi.
     * Renvoie null s'il n'existe aucun taux : le solde est alors affiché sans être additionné au total.
     */
    private BigDecimal enDeviseDeBase(BigDecimal montant, String devise) {
        List<String> base = jdbc.queryForList("SELECT code FROM devises WHERE est_devise_base = TRUE AND deleted_at IS NULL LIMIT 1", String.class);
        if (devise == null || base.isEmpty() || base.get(0).equalsIgnoreCase(devise)) {
            return montant;
        }
        List<BigDecimal> direct = jdbc.queryForList("SELECT t.taux FROM taux_change t JOIN devises s ON s.id = t.devise_source_id "
                + "JOIN devises c ON c.id = t.devise_cible_id WHERE s.code = ? AND c.code = ? AND t.deleted_at IS NULL AND t.date_application <= CURDATE() "
                + "ORDER BY t.date_application DESC LIMIT 1", BigDecimal.class, devise, base.get(0));
        if (!direct.isEmpty() && direct.get(0) != null && direct.get(0).signum() > 0) {
            return montant.multiply(direct.get(0)).setScale(2, java.math.RoundingMode.HALF_UP);
        }
        List<BigDecimal> inverse = jdbc.queryForList("SELECT t.taux FROM taux_change t JOIN devises s ON s.id = t.devise_source_id "
                + "JOIN devises c ON c.id = t.devise_cible_id WHERE s.code = ? AND c.code = ? AND t.deleted_at IS NULL AND t.date_application <= CURDATE() "
                + "ORDER BY t.date_application DESC LIMIT 1", BigDecimal.class, base.get(0), devise);
        if (!inverse.isEmpty() && inverse.get(0) != null && inverse.get(0).signum() > 0) {
            return montant.divide(inverse.get(0), 2, java.math.RoundingMode.HALF_UP);
        }
        return null;
    }

    public BigDecimal soldeBanque(Long compteBancaireId) {
        BigDecimal init = jdbc.queryForObject("SELECT COALESCE(solde_initial,0) FROM comptes_bancaires WHERE id = ?", BigDecimal.class, compteBancaireId);
        BigDecimal mv = jdbc.queryForObject("SELECT COALESCE(SUM(CASE WHEN sens = 'ENTREE' THEN montant ELSE -montant END),0) FROM mouvements_tresorerie "
                + "WHERE compte_bancaire_id = ? AND statut <> 'ANNULE' AND deleted_at IS NULL", BigDecimal.class, compteBancaireId);
        return MoneyUtils.nz(init).add(MoneyUtils.nz(mv));
    }

    public BigDecimal soldeCaisse(Long caisseId) {
        BigDecimal init = jdbc.queryForObject("SELECT COALESCE(solde_initial,0) FROM caisses WHERE id = ?", BigDecimal.class, caisseId);
        BigDecimal mv = jdbc.queryForObject("SELECT COALESCE(SUM(CASE WHEN sens = 'ENTREE' THEN montant ELSE -montant END),0) FROM mouvements_tresorerie "
                + "WHERE caisse_id = ? AND statut <> 'ANNULE' AND deleted_at IS NULL", BigDecimal.class, caisseId);
        return MoneyUtils.nz(init).add(MoneyUtils.nz(mv));
    }

    // =============================================================== outils

    /**
     * Enregistre le mouvement de trésorerie et son détail bancaire ou de caisse.
     */
    public void mouvement(Long entite, Tresor t, Long paiementId, String type, String sens, LocalDate date, BigDecimal montant, String libelle,
                          String reference, Long pieceId) {
        String lib = libelle.length() > 255 ? libelle.substring(0, 255) : libelle;
        BigDecimal avant = t.caisseId() != null ? soldeCaisse(t.caisseId()) : soldeBanque(t.compteBancaireId());
        BigDecimal apres = "ENTREE".equals(sens) ? avant.add(montant) : avant.subtract(montant);
        Timestamp quand = Timestamp.valueOf(date.atTime(LocalDateTime.now().toLocalTime()));
        jdbc.update("INSERT INTO mouvements_tresorerie (entite_id, compte_bancaire_id, caisse_id, paiement_id, type_mouvement, sens, date_mouvement, montant, "
                        + "devise_id, libelle, reference, solde_apres, statut, piece_comptable_id, created_at, created_by) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,'VALIDE',?,NOW(),?)",
                entite, t.compteBancaireId(), t.caisseId(), paiementId, type, sens, quand, montant, t.deviseId(), lib, reference, apres, pieceId,
                SecurityUtils.utilisateurIdCourant());
        if (t.compteBancaireId() != null) {
            jdbc.update("INSERT INTO operations_bancaires (entite_id, compte_bancaire_id, paiement_id, date_operation, date_valeur, reference_banque, libelle, "
                            + "type_operation, sens, montant, devise_id, statut_rapprochement, piece_comptable_id, created_at, created_by) "
                            + "VALUES (?,?,?,?,?,?,?,?,?,?,?,'NON_RAPPROCHE',?,NOW(),?)", entite, t.compteBancaireId(), paiementId, date, date, reference, lib, type,
                    sens, montant, t.deviseId(), pieceId, SecurityUtils.utilisateurIdCourant());
        } else {
            List<Long> ouv = jdbc.queryForList("SELECT id FROM ouvertures_caisses WHERE caisse_id = ? AND statut = 'OUVERTE' AND deleted_at IS NULL ORDER BY id DESC LIMIT 1",
                    Long.class, t.caisseId());
            if (ouv.isEmpty() && !"ECART_CAISSE".equals(type)) {
                throw new BusinessException("CAISSE_FERMEE", "La caisse n'est pas ouverte : ouvrez la caisse avant toute opération.");
            }
            jdbc.update("INSERT INTO mouvements_caisse (entite_id, caisse_id, paiement_id, ouverture_caisse_id, numero_mouvement, date_mouvement, type_mouvement, sens, "
                            + "libelle, montant, solde_avant, solde_apres, reference, piece_comptable_id, effectue_par, statut, created_at, created_by) "
                            + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'VALIDE',NOW(),?)", entite, t.caisseId(), paiementId, ouv.isEmpty() ? null : ouv.get(0),
                    numeros.prochainNumero(entite, "mouvements_caisse"), quand, type, sens, lib, montant, avant, apres, reference, pieceId,
                    SecurityUtils.utilisateurIdCourant(), SecurityUtils.utilisateurIdCourant());
        }
    }

    public Tresor tresor(Long entite, Long compteBancaireId, Long caisseId) {
        if (compteBancaireId != null) {
            Map<String, Object> cb = jdbc.queryForMap("SELECT * FROM comptes_bancaires WHERE id = ? AND deleted_at IS NULL", compteBancaireId);
            if (!entite.equals(entite(cb))) {
                throw new BusinessException("TRESORERIE", "Le compte bancaire n'appartient pas à l'entité.");
            }
            Long compte = lng(cb.get("compte_comptable_id"));
            if (compte == null) {
                compte = parametres.compteParNumero("5611");
            }
            Long journal = lng(cb.get("journal_comptable_id"));
            if (journal == null) {
                journal = parametres.journal(entite, "JOURNAL_BANQUE");
            }
            return new Tresor(compteBancaireId, null, compte, journal, lng(cb.get("devise_id")), String.valueOf(cb.get("libelle")));
        }
        if (caisseId != null) {
            Map<String, Object> c = jdbc.queryForMap("SELECT * FROM caisses WHERE id = ? AND deleted_at IS NULL", caisseId);
            Long compte = lng(c.get("compte_comptable_id"));
            if (compte == null) {
                compte = parametres.compteParNumero("571");
            }
            return new Tresor(null, caisseId, compte, parametres.journal(entite, "JOURNAL_CAISSE"), lng(c.get("devise_id")), String.valueOf(c.get("libelle")));
        }
        throw new BusinessException("TRESORERIE", "Compte bancaire ou caisse obligatoire.");
    }

    private Long contrepartie(OperationRequest r, Long entite, String defaut) {
        return r.compteContrepartieId() != null ? r.compteContrepartieId() : parametres.compte(entite, defaut);
    }

    private Map<String, Object> ordre(Long id) {
        List<Map<String, Object>> rs = jdbc.queryForList("SELECT * FROM ordres_paiement WHERE id = ? AND deleted_at IS NULL", id);
        if (rs.isEmpty()) {
            throw new BusinessException("ORDRE", "Ordre de paiement introuvable.");
        }
        scope.verifierEntite(entite(rs.get(0)));
        return rs.get(0);
    }

    private static void statut(Map<String, Object> row, String... autorises) {
        String s = String.valueOf(row.get("statut"));
        for (String a : autorises) {
            if (a.equals(s)) {
                return;
            }
        }
        throw new BusinessException("STATUT_INVALIDE", "Opération impossible au statut « " + s + " ».");
    }

    private static Long entite(Map<String, Object> row) {
        return lng(row.get("entite_id"));
    }

    static Long lng(Object o) {
        return o == null ? null : ((Number) o).longValue();
    }
}
