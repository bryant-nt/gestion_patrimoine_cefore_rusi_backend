package bi.cefore.rusi.achats.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.budget.service.ChaineDepenseService;
import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService.LigneGeneree;
import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.MoneyUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import bi.cefore.rusi.stocks.service.StockOperationService;
import bi.cefore.rusi.tresorerie.service.TresorerieOperationService;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Cycle d'achat : demande → approbation → bon de commande (engagement budgétaire) → réception (entrée en stock)
 * → facture fournisseur (rapprochement à trois pièces, dette, écriture) → règlement.
 */
@Service
public class AchatOperationService {

    private static final BigDecimal TOLERANCE_PRIX = new BigDecimal("0.05");

    private final JdbcTemplate jdbc;
    private final ComptabilisationService compta;
    private final ChaineDepenseService budget;
    private final StockOperationService stocks;
    private final TresorerieOperationService tresorerie;
    private final ParametreService parametres;
    private final GenerateurNumeroService numeros;
    private final AuditService audit;
    private final DataScopeService scope;

    public AchatOperationService(JdbcTemplate jdbc, ComptabilisationService compta, ChaineDepenseService budget, StockOperationService stocks,
                                 TresorerieOperationService tresorerie, ParametreService parametres, GenerateurNumeroService numeros,
                                 AuditService audit, DataScopeService scope) {
        this.jdbc = jdbc;
        this.compta = compta;
        this.budget = budget;
        this.stocks = stocks;
        this.tresorerie = tresorerie;
        this.parametres = parametres;
        this.numeros = numeros;
        this.audit = audit;
        this.scope = scope;
    }

    // ============================================================ demandes d'achat

    @Transactional
    public void soumettreDemande(Long id) {
        Map<String, Object> d = ligne("demandes_achat", id);
        statut(d, "BROUILLON", "REJETEE");
        BigDecimal total = MoneyUtils.nz(jdbc.queryForObject("SELECT COALESCE(SUM(montant_estime),0) FROM demandes_achat_lignes WHERE demande_achat_id = ? "
                + "AND deleted_at IS NULL", BigDecimal.class, id));
        jdbc.update("UPDATE demandes_achat SET statut = 'SOUMISE', montant_estime = ?, soumis_par = ?, date_soumission = NOW(), updated_at = NOW() WHERE id = ?",
                total, SecurityUtils.utilisateurIdCourant(), id);
    }

    @Transactional
    public void approuverDemande(Long id) {
        Map<String, Object> d = ligne("demandes_achat", id);
        statut(d, "SOUMISE");
        jdbc.update("UPDATE demandes_achat SET statut = 'APPROUVEE', approuve_par = ?, date_approbation = NOW(), updated_at = NOW() WHERE id = ?",
                SecurityUtils.utilisateurIdCourant(), id);
        audit.action("achats", "demandes_achat", id, lng(d.get("entite_id")), "APPROBATION", "Demande " + d.get("numero_demande") + " approuvée");
    }

    @Transactional
    public void rejeterDemande(Long id, String motif) {
        Map<String, Object> d = ligne("demandes_achat", id);
        statut(d, "SOUMISE");
        jdbc.update("UPDATE demandes_achat SET statut = 'REJETEE', motif_rejet = ?, updated_at = NOW() WHERE id = ?", motif, id);
    }

    /** Transforme une demande approuvée en bon de commande pour un fournisseur. */
    @Transactional
    public Long commandeDepuisDemande(Long demandeId, Long fournisseurId, LocalDate livraison) {
        Map<String, Object> d = ligne("demandes_achat", demandeId);
        statut(d, "APPROUVEE");
        Long entite = lng(d.get("entite_id"));
        String num = numeros.prochainNumero(entite, "commandes_achat");
        jdbc.update("INSERT INTO commandes_achat (entite_id, exercice_budgetaire_id, demande_achat_id, fournisseur_id, numero_commande, date_commande, objet, devise_id, "
                        + "date_livraison_prevue, statut, prepare_par, created_at, created_by) VALUES (?,?,?,?,?,CURDATE(),?,?,?,'BROUILLON',?,NOW(),?)", entite,
                d.get("exercice_budgetaire_id"), demandeId, fournisseurId, num, d.get("objet"), d.get("devise_id"), livraison, SecurityUtils.utilisateurIdCourant(),
                SecurityUtils.utilisateurIdCourant());
        Long cid = jdbc.queryForObject("SELECT id FROM commandes_achat WHERE entite_id = ? AND numero_commande = ?", Long.class, entite, num);
        int o = 1;
        for (Map<String, Object> l : jdbc.queryForList("SELECT * FROM demandes_achat_lignes WHERE demande_achat_id = ? AND deleted_at IS NULL ORDER BY ordre_ligne", demandeId)) {
            BigDecimal q = (BigDecimal) l.get("quantite");
            BigDecimal pu = MoneyUtils.nz((BigDecimal) l.get("prix_unitaire_estime"));
            jdbc.update("INSERT INTO commandes_achat_lignes (commande_achat_id, article_id, designation, description, quantite_commandee, unite_mesure_id, prix_unitaire, "
                            + "taux_taxe, montant_ht, montant_taxe, montant_ttc, ligne_budgetaire_id, projet_id, ordre_ligne, created_at) VALUES (?,?,?,?,?,?,?,0,?,0,?,?,?,?,NOW())",
                    cid, l.get("article_id"), l.get("designation"), l.get("description"), q, l.get("unite_mesure_id"), pu, q.multiply(pu), q.multiply(pu),
                    l.get("ligne_budgetaire_id"), l.get("projet_id"), o++);
        }
        recalculerCommande(cid);
        jdbc.update("UPDATE demandes_achat SET statut = 'COMMANDEE', updated_at = NOW() WHERE id = ?", demandeId);
        return cid;
    }

    /** Valide le bon de commande et engage les crédits budgétaires des lignes imputées. */
    @Transactional
    public Map<String, Object> validerCommande(Long id) {
        Map<String, Object> c = ligne("commandes_achat", id);
        statut(c, "BROUILLON", "SOUMISE");
        Long entite = lng(c.get("entite_id"));
        recalculerCommande(id);
        List<Long> engagements = new ArrayList<>();
        for (Map<String, Object> g : jdbc.queryForList("SELECT ligne_budgetaire_id, MAX(projet_id) AS projet_id, SUM(montant_ttc) AS montant FROM commandes_achat_lignes "
                + "WHERE commande_achat_id = ? AND ligne_budgetaire_id IS NOT NULL AND deleted_at IS NULL GROUP BY ligne_budgetaire_id", id)) {
            String num = numeros.prochainNumero(entite, "engagements_budgetaires");
            jdbc.update("INSERT INTO engagements_budgetaires (entite_id, exercice_budgetaire_id, ligne_budgetaire_id, tiers_id, projet_id, numero_engagement, date_engagement, "
                            + "objet, montant_engage, devise_id, reference_externe, statut, demandeur_id, created_at, created_by) VALUES (?,?,?,?,?,?,CURDATE(),?,?,?,?,'BROUILLON',?,NOW(),?)",
                    entite, c.get("exercice_budgetaire_id"), g.get("ligne_budgetaire_id"), c.get("fournisseur_id"), g.get("projet_id"), num,
                    "Commande " + c.get("numero_commande") + " — " + c.get("objet"), g.get("montant"), c.get("devise_id"), c.get("numero_commande"),
                    SecurityUtils.utilisateurIdCourant(), SecurityUtils.utilisateurIdCourant());
            Long eid = jdbc.queryForObject("SELECT id FROM engagements_budgetaires WHERE entite_id = ? AND numero_engagement = ?", Long.class, entite, num);
            budget.validerEngagement(eid);
            engagements.add(eid);
        }
        jdbc.update("UPDATE commandes_achat SET statut = 'VALIDEE', approuve_par = ?, date_approbation = CURDATE(), updated_at = NOW() WHERE id = ?",
                SecurityUtils.utilisateurIdCourant(), id);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("engagements", engagements);
        return r;
    }

    // ============================================================ réceptions

    @Transactional
    public Long receptionDepuisCommande(Long commandeId) {
        Map<String, Object> c = ligne("commandes_achat", commandeId);
        statut(c, "VALIDEE", "PARTIELLEMENT_RECUE");
        Long entite = lng(c.get("entite_id"));
        String num = numeros.prochainNumero(entite, "receptions");
        jdbc.update("INSERT INTO receptions (entite_id, commande_achat_id, numero_reception, date_reception, type_reception, conformite_globale, statut, receptionne_par, "
                + "created_at) VALUES (?,?,?,CURDATE(),'TOTALE','CONFORME','BROUILLON',?,NOW())", entite, commandeId, num, SecurityUtils.utilisateurIdCourant());
        Long rid = jdbc.queryForObject("SELECT id FROM receptions WHERE entite_id = ? AND numero_reception = ?", Long.class, entite, num);
        for (Map<String, Object> l : jdbc.queryForList("SELECT * FROM commandes_achat_lignes WHERE commande_achat_id = ? AND deleted_at IS NULL", commandeId)) {
            BigDecimal reste = ((BigDecimal) l.get("quantite_commandee")).subtract(MoneyUtils.nz((BigDecimal) l.get("quantite_recue")));
            if (reste.signum() > 0) {
                jdbc.update("INSERT INTO receptions_lignes (reception_id, commande_achat_ligne_id, quantite_attendue, quantite_recue, quantite_acceptee, quantite_rejetee, "
                        + "etat_conformite, created_at) VALUES (?,?,?,?,?,0,'CONFORME',NOW())", rid, l.get("id"), reste, reste, reste);
            }
        }
        return rid;
    }

    /** Valide la réception : quantités reçues, entrée en stock des articles stockables au prix de la commande. */
    @Transactional
    public Map<String, Object> validerReception(Long receptionId, Long entrepotId) {
        Map<String, Object> r = ligne("receptions", receptionId);
        statut(r, "BROUILLON");
        Long entite = lng(r.get("entite_id"));
        Long commandeId = lng(r.get("commande_achat_id"));
        Map<String, Object> c = ligne("commandes_achat", commandeId);
        List<Object[]> entrees = new ArrayList<>();
        for (Map<String, Object> l : jdbc.queryForList("SELECT rl.*, cl.article_id, cl.prix_unitaire, cl.unite_mesure_id, a.est_stockable FROM receptions_lignes rl "
                + "JOIN commandes_achat_lignes cl ON cl.id = rl.commande_achat_ligne_id LEFT JOIN articles a ON a.id = cl.article_id "
                + "WHERE rl.reception_id = ? AND rl.deleted_at IS NULL", receptionId)) {
            BigDecimal acc = MoneyUtils.nz((BigDecimal) l.get("quantite_acceptee"));
            jdbc.update("UPDATE commandes_achat_lignes SET quantite_recue = quantite_recue + ? WHERE id = ?", acc, l.get("commande_achat_ligne_id"));
            Object stockable = l.get("est_stockable");
            if (l.get("article_id") != null && acc.signum() > 0 && (Boolean.TRUE.equals(stockable) || (stockable instanceof Number && ((Number) stockable).intValue() == 1))) {
                entrees.add(new Object[] {l.get("article_id"), acc, l.get("unite_mesure_id"), l.get("prix_unitaire")});
            }
        }
        Long mouvementId = null;
        if (!entrees.isEmpty()) {
            Long ent = entrepotId != null ? entrepotId
                    : jdbc.queryForList("SELECT id FROM entrepots WHERE entite_id = ? AND deleted_at IS NULL ORDER BY id LIMIT 1", Long.class, entite).stream().findFirst()
                    .orElseThrow(() -> new BusinessException("ENTREPOT", "Aucun entrepôt : créez un entrepôt pour réceptionner des articles stockés."));
            String num = numeros.prochainNumero(entite, "mouvements_stock");
            Long exC = jdbc.queryForList("SELECT id FROM exercices_comptables WHERE entite_id = ? AND date_debut <= ? AND date_fin >= ? LIMIT 1", Long.class, entite,
                    r.get("date_reception"), r.get("date_reception")).stream().findFirst().orElseThrow(() -> new BusinessException("EXERCICE", "Aucun exercice comptable."));
            jdbc.update("INSERT INTO mouvements_stock (entite_id, exercice_comptable_id, exercice_budgetaire_id, numero_mouvement, type_mouvement, date_mouvement, "
                            + "entrepot_destination_id, reference_document, fournisseur_id, motif, statut, prepare_par, created_at) VALUES (?,?,?,?,'ENTREE',?,?,?,?,?,'BROUILLON',?,NOW())",
                    entite, exC, c.get("exercice_budgetaire_id"), num, r.get("date_reception"), ent, r.get("numero_reception"), c.get("fournisseur_id"),
                    "Réception " + r.get("numero_reception"), SecurityUtils.utilisateurIdCourant());
            mouvementId = jdbc.queryForObject("SELECT id FROM mouvements_stock WHERE entite_id = ? AND numero_mouvement = ?", Long.class, entite, num);
            for (Object[] e : entrees) {
                jdbc.update("INSERT INTO mouvements_stock_lignes (mouvement_stock_id, article_id, quantite, unite_mesure_id, cout_unitaire, montant_total, created_at) "
                        + "VALUES (?,?,?,?,?,?,NOW())", mouvementId, e[0], e[1], e[2], e[3], ((BigDecimal) e[1]).multiply(MoneyUtils.nz((BigDecimal) e[3])));
            }
            stocks.valider(mouvementId);
        }
        BigDecimal reste = MoneyUtils.nz(jdbc.queryForObject("SELECT COALESCE(SUM(quantite_commandee - quantite_recue),0) FROM commandes_achat_lignes "
                + "WHERE commande_achat_id = ? AND deleted_at IS NULL", BigDecimal.class, commandeId));
        jdbc.update("UPDATE commandes_achat SET statut = ?, updated_at = NOW() WHERE id = ?", reste.signum() > 0 ? "PARTIELLEMENT_RECUE" : "RECEPTIONNEE", commandeId);
        jdbc.update("UPDATE receptions SET statut = 'VALIDEE', controle_par = ?, date_controle = CURDATE(), updated_at = NOW() WHERE id = ?",
                SecurityUtils.utilisateurIdCourant(), receptionId);
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("mouvementStockId", mouvementId);
        out.put("resteAReceptionner", reste);
        return out;
    }

    // ============================================================ factures fournisseurs

    /** Rapprochement à trois pièces (commande / réception / facture), dette fournisseur et écriture d'achat. */
    @Transactional
    public Map<String, Object> validerFacture(Long factureId) {
        Map<String, Object> f = ligne("factures_fournisseurs", factureId);
        statut(f, "RECUE", "BROUILLON", "A_VERIFIER");
        Long entite = lng(f.get("entite_id"));
        BigDecimal ht = BigDecimal.ZERO;
        BigDecimal tva = BigDecimal.ZERO;
        List<LigneGeneree> ecritures = new ArrayList<>();
        String lib = "Facture " + f.get("numero_facture");
        for (Map<String, Object> l : jdbc.queryForList("SELECT fl.*, cl.prix_unitaire AS prix_commande, cl.quantite_recue, cl.quantite_facturee, a.est_stockable, "
                + "a.compte_stock_id, a.compte_charge_id FROM factures_fournisseurs_lignes fl LEFT JOIN commandes_achat_lignes cl ON cl.id = fl.commande_achat_ligne_id "
                + "LEFT JOIN articles a ON a.id = fl.article_id WHERE fl.facture_fournisseur_id = ? AND fl.deleted_at IS NULL ORDER BY fl.ordre_ligne", factureId)) {
            BigDecimal q = (BigDecimal) l.get("quantite");
            BigDecimal pu = (BigDecimal) l.get("prix_unitaire");
            if (l.get("commande_achat_ligne_id") != null) {
                BigDecimal facturable = MoneyUtils.nz((BigDecimal) l.get("quantite_recue")).subtract(MoneyUtils.nz((BigDecimal) l.get("quantite_facturee")));
                if (q.compareTo(facturable) > 0) {
                    throw new BusinessException("RAPPROCHEMENT_3_VOIES", "« " + l.get("designation") + " » : quantité facturée " + q.toPlainString()
                            + " supérieure à la quantité reçue non facturée " + facturable.toPlainString() + ".");
                }
                BigDecimal pc = MoneyUtils.nz((BigDecimal) l.get("prix_commande"));
                if (pc.signum() > 0 && pu.subtract(pc).abs().compareTo(pc.multiply(TOLERANCE_PRIX)) > 0) {
                    throw new BusinessException("RAPPROCHEMENT_3_VOIES", "« " + l.get("designation") + " » : prix facturé " + pu.toPlainString()
                            + " différent du prix commandé " + pc.toPlainString() + " (tolérance 5 %).");
                }
                jdbc.update("UPDATE commandes_achat_lignes SET quantite_facturee = quantite_facturee + ? WHERE id = ?", q, l.get("commande_achat_ligne_id"));
            }
            BigDecimal mht = q.multiply(pu).setScale(4, RoundingMode.HALF_UP);
            BigDecimal mtx = MoneyUtils.pourcentage(mht, MoneyUtils.nz((BigDecimal) l.get("taux_taxe")));
            jdbc.update("UPDATE factures_fournisseurs_lignes SET montant_ht = ?, montant_taxe = ?, montant_ttc = ? WHERE id = ?", mht, mtx, mht.add(mtx), l.get("id"));
            Long compte = lng(l.get("compte_comptable_id"));
            Object stockable = l.get("est_stockable");
            boolean stock = Boolean.TRUE.equals(stockable) || (stockable instanceof Number && ((Number) stockable).intValue() == 1);
            if (compte == null) {
                compte = stock ? (l.get("compte_stock_id") != null ? lng(l.get("compte_stock_id")) : parametres.compte(entite, "COMPTE_STOCK_DEFAUT"))
                        : (l.get("compte_charge_id") != null ? lng(l.get("compte_charge_id")) : parametres.compte(entite, "COMPTE_CHARGE_DEFAUT"));
            }
            ecritures.add(LigneGeneree.debit(compte, null, lib + " — " + l.get("designation"), mht).avecProjet(lng(l.get("projet_id"))));
            ht = ht.add(mht);
            tva = tva.add(mtx);
        }
        if (ht.signum() == 0) {
            ht = (BigDecimal) f.get("montant_ht");
            tva = MoneyUtils.nz((BigDecimal) f.get("montant_taxes"));
            ecritures.add(LigneGeneree.debit(parametres.compte(entite, "COMPTE_CHARGE_DEFAUT"), null, lib, ht));
        }
        if (tva.signum() > 0) {
            ecritures.add(LigneGeneree.debit(parametres.compte(entite, "COMPTE_TVA_DEDUCTIBLE"), null, "TVA " + lib, tva));
        }
        BigDecimal ttc = ht.add(tva);
        LocalDate echeance = f.get("date_echeance") != null ? ((Date) f.get("date_echeance")).toLocalDate() : ((Date) f.get("date_facture")).toLocalDate().plusDays(30);
        ecritures.add(LigneGeneree.credit(parametres.compteTiers(entite, "COMPTE_FOURNISSEUR", lng(f.get("fournisseur_id"))), lng(f.get("fournisseur_id")), lib, ttc).avecEcheance(echeance));
        PieceComptable p = compta.generer(entite, "JOURNAL_ACHAT", ((Date) f.get("date_facture")).toLocalDate(), lib, "ACHAT", "achats", "factures_fournisseurs",
                factureId, ecritures);
        BigDecimal paye = MoneyUtils.nz((BigDecimal) f.get("montant_paye"));
        jdbc.update("UPDATE factures_fournisseurs SET montant_ht = ?, montant_taxes = ?, montant_ttc = ?, montant_restant = ?, statut = 'COMPTABILISEE', "
                        + "controle_par = ?, date_controle = CURDATE(), approuve_par = ?, date_approbation = CURDATE(), piece_comptable_id = ?, updated_at = NOW() WHERE id = ?",
                ht, tva, ttc, ttc.subtract(paye), SecurityUtils.utilisateurIdCourant(), SecurityUtils.utilisateurIdCourant(), p.getId(), factureId);
        jdbc.update("INSERT INTO dettes_fournisseurs (entite_id, exercice_budgetaire_id, fournisseur_id, facture_fournisseur_id, numero_dette, date_constatation, "
                        + "date_echeance, montant_initial, montant_regle, montant_restant, devise_id, statut, created_at) VALUES (?,?,?,?,?,CURDATE(),?,?,?,?,?,'A_PAYER',NOW())",
                entite, f.get("exercice_budgetaire_id"), f.get("fournisseur_id"), factureId, numeros.prochainNumero(entite, "dettes_fournisseurs"), echeance, ttc, paye,
                ttc.subtract(paye), f.get("devise_id"));
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("montantTtc", ttc);
        r.put("numeroPiece", p.getNumeroPiece());
        return r;
    }

    /** Règlement (total ou partiel) d'une facture fournisseur par banque ou caisse. */
    @Transactional
    public Map<String, Object> reglerFacture(Long factureId, Long compteBancaireId, Long caisseId, BigDecimal montant, LocalDate date) {
        Map<String, Object> f = ligne("factures_fournisseurs", factureId);
        statut(f, "COMPTABILISEE", "PARTIELLEMENT_PAYEE");
        Long entite = lng(f.get("entite_id"));
        BigDecimal reste = (BigDecimal) f.get("montant_restant");
        BigDecimal m = montant == null ? reste : montant;
        if (m.signum() <= 0 || m.compareTo(reste) > 0) {
            throw new BusinessException("REGLEMENT", "Montant invalide : reste à payer " + reste.toPlainString() + ".");
        }
        TresorerieOperationService.Tresor t = tresorerie.tresor(entite, compteBancaireId, caisseId);
        LocalDate d = date == null ? LocalDate.now() : date;
        String lib = "Règlement facture " + f.get("numero_facture");
        PieceComptable p = compta.genererSurJournal(entite, t.journalId(), d, lib, "REGLEMENT", "achats", "factures_fournisseurs", factureId,
                List.of(LigneGeneree.debit(parametres.compteTiers(entite, "COMPTE_FOURNISSEUR", lng(f.get("fournisseur_id"))), lng(f.get("fournisseur_id")), lib, m),
                        LigneGeneree.credit(t.compteComptableId(), null, lib, m)));
        tresorerie.mouvement(entite, t, null, "REGLEMENT_FOURNISSEUR", "SORTIE", d, m, lib, String.valueOf(f.get("numero_facture")), p.getId());
        BigDecimal nouveauReste = reste.subtract(m);
        jdbc.update("UPDATE factures_fournisseurs SET montant_paye = montant_paye + ?, montant_restant = ?, statut = ?, updated_at = NOW() WHERE id = ?", m, nouveauReste,
                nouveauReste.signum() == 0 ? "PAYEE" : "PARTIELLEMENT_PAYEE", factureId);
        jdbc.update("UPDATE dettes_fournisseurs SET montant_regle = montant_regle + ?, montant_restant = montant_restant - ?, derniere_date_reglement = ?, "
                + "statut = CASE WHEN montant_restant - ? <= 0 THEN 'SOLDEE' ELSE 'PARTIELLEMENT_PAYEE' END, updated_at = NOW() WHERE facture_fournisseur_id = ?",
                m, m, d, m, factureId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("resteAPayer", nouveauReste);
        r.put("numeroPiece", p.getNumeroPiece());
        return r;
    }

    // ============================================================ outils

    private void recalculerCommande(Long id) {
        jdbc.update("UPDATE commandes_achat_lignes SET montant_ht = quantite_commandee * prix_unitaire, montant_taxe = ROUND(quantite_commandee * prix_unitaire * taux_taxe / 100, 4), "
                + "montant_ttc = quantite_commandee * prix_unitaire + ROUND(quantite_commandee * prix_unitaire * taux_taxe / 100, 4) WHERE commande_achat_id = ?", id);
        jdbc.update("UPDATE commandes_achat c SET montant_ht = (SELECT COALESCE(SUM(montant_ht),0) FROM commandes_achat_lignes WHERE commande_achat_id = c.id AND deleted_at IS NULL), "
                + "montant_taxes = (SELECT COALESCE(SUM(montant_taxe),0) FROM commandes_achat_lignes WHERE commande_achat_id = c.id AND deleted_at IS NULL), "
                + "montant_ttc = (SELECT COALESCE(SUM(montant_ttc),0) FROM commandes_achat_lignes WHERE commande_achat_id = c.id AND deleted_at IS NULL) WHERE c.id = ?", id);
    }

    private Map<String, Object> ligne(String table, Long id) {
        List<Map<String, Object>> rs = jdbc.queryForList("SELECT * FROM " + table + " WHERE id = ? AND deleted_at IS NULL", id);
        if (rs.isEmpty()) {
            throw new BusinessException("INTROUVABLE", "Enregistrement introuvable (" + table + " #" + id + ").");
        }
        if (rs.get(0).get("entite_id") != null) {
            scope.verifierEntite(lng(rs.get(0).get("entite_id")));
        }
        return rs.get(0);
    }

    private static void statut(Map<String, Object> row, String... ok) {
        String s = String.valueOf(row.get("statut"));
        for (String o : ok) {
            if (o.equals(s)) {
                return;
            }
        }
        throw new BusinessException("STATUT_INVALIDE", "Opération impossible au statut « " + s + " ».");
    }

    static Long lng(Object o) {
        return o == null ? null : ((Number) o).longValue();
    }
}
