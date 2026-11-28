package bi.cefore.rusi.stocks.service;

import bi.cefore.rusi.audit.service.AuditService;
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
 * Stocks en inventaire permanent : validation des mouvements (entrées, sorties, transferts, retours, ajustements),
 * valorisation au coût unitaire moyen pondéré (CUMP), contrôle du stock disponible, écriture de consommation,
 * état des stocks, inventaires physiques et alertes de seuil.
 */
@Service
public class StockOperationService {

    private static final String ENTREES = "'ENTREE','RETOUR','AJUSTEMENT_PLUS'";
    private static final String SORTIES = "'SORTIE','AJUSTEMENT_MOINS'";

    private final JdbcTemplate jdbc;
    private final ComptabilisationService compta;
    private final ParametreService parametres;
    private final GenerateurNumeroService numeros;
    private final AuditService audit;
    private final DataScopeService scope;
    private final RequestContext ctx;

    public StockOperationService(JdbcTemplate jdbc, ComptabilisationService compta, ParametreService parametres, GenerateurNumeroService numeros,
                                 AuditService audit, DataScopeService scope, RequestContext ctx) {
        this.jdbc = jdbc;
        this.compta = compta;
        this.parametres = parametres;
        this.numeros = numeros;
        this.audit = audit;
        this.scope = scope;
        this.ctx = ctx;
    }

    public BigDecimal quantite(Long articleId, Long entrepotId) {
        BigDecimal q = jdbc.queryForObject("SELECT COALESCE(SUM(CASE "
                + "WHEN m.type_mouvement IN (" + ENTREES + ") AND m.entrepot_destination_id = ? THEN l.quantite "
                + "WHEN m.type_mouvement = 'TRANSFERT' AND m.entrepot_destination_id = ? THEN l.quantite "
                + "WHEN m.type_mouvement IN (" + SORTIES + ") AND m.entrepot_source_id = ? THEN -l.quantite "
                + "WHEN m.type_mouvement = 'TRANSFERT' AND m.entrepot_source_id = ? THEN -l.quantite ELSE 0 END), 0) "
                + "FROM mouvements_stock m JOIN mouvements_stock_lignes l ON l.mouvement_stock_id = m.id WHERE m.statut = 'VALIDE' AND m.deleted_at IS NULL "
                + "AND l.deleted_at IS NULL AND l.article_id = ?", BigDecimal.class, entrepotId, entrepotId, entrepotId, entrepotId, articleId);
        return MoneyUtils.nz(q);
    }

    public BigDecimal cump(Long articleId, Long entrepotId) {
        List<BigDecimal> c = jdbc.queryForList("SELECT cout_unitaire FROM historique_valorisation WHERE article_id = ? AND entrepot_id = ? AND deleted_at IS NULL "
                + "ORDER BY date_valorisation DESC, id DESC LIMIT 1", BigDecimal.class, articleId, entrepotId);
        if (!c.isEmpty()) {
            return c.get(0);
        }
        return MoneyUtils.nz(jdbc.queryForObject("SELECT prix_achat_reference FROM articles WHERE id = ?", BigDecimal.class, articleId));
    }

    @Transactional
    public Map<String, Object> valider(Long mouvementId) {
        Map<String, Object> m = jdbc.queryForMap("SELECT * FROM mouvements_stock WHERE id = ? AND deleted_at IS NULL", mouvementId);
        Long entite = ((Number) m.get("entite_id")).longValue();
        scope.verifierEntite(entite);
        if (!"BROUILLON".equals(m.get("statut")) && !"SOUMIS".equals(m.get("statut"))) {
            throw new BusinessException("STOCK", "Mouvement déjà traité (" + m.get("statut") + ").");
        }
        String type = String.valueOf(m.get("type_mouvement"));
        Long src = m.get("entrepot_source_id") == null ? null : ((Number) m.get("entrepot_source_id")).longValue();
        Long dst = m.get("entrepot_destination_id") == null ? null : ((Number) m.get("entrepot_destination_id")).longValue();
        boolean entree = List.of("ENTREE", "RETOUR", "AJUSTEMENT_PLUS").contains(type);
        boolean sortie = List.of("SORTIE", "AJUSTEMENT_MOINS").contains(type);
        boolean transfert = "TRANSFERT".equals(type);
        if (!entree && !sortie && !transfert) {
            throw new BusinessException("STOCK", "Type de mouvement inconnu : " + type + " (ENTREE, SORTIE, TRANSFERT, RETOUR, AJUSTEMENT_PLUS, AJUSTEMENT_MOINS).");
        }
        if ((entree || transfert) && dst == null) {
            throw new BusinessException("STOCK", "L'entrepôt de destination est obligatoire.");
        }
        if ((sortie || transfert) && src == null) {
            throw new BusinessException("STOCK", "L'entrepôt source est obligatoire.");
        }
        List<Map<String, Object>> lignes = jdbc.queryForList("SELECT l.*, a.designation, a.compte_stock_id, a.compte_charge_id, a.est_stockable FROM mouvements_stock_lignes l "
                + "JOIN articles a ON a.id = l.article_id WHERE l.mouvement_stock_id = ? AND l.deleted_at IS NULL", mouvementId);
        if (lignes.isEmpty()) {
            throw new BusinessException("STOCK", "Le mouvement ne contient aucune ligne.");
        }
        LocalDate date = ((Date) m.get("date_mouvement")).toLocalDate();
        BigDecimal valeurSortie = BigDecimal.ZERO;
        List<LigneGeneree> ecritures = new ArrayList<>();
        Long exercice = m.get("exercice_comptable_id") == null ? null : ((Number) m.get("exercice_comptable_id")).longValue();
        for (Map<String, Object> l : lignes) {
            Long art = ((Number) l.get("article_id")).longValue();
            BigDecimal q = (BigDecimal) l.get("quantite");
            if (q.signum() <= 0) {
                throw new BusinessException("STOCK", "Quantité invalide pour " + l.get("designation"));
            }
            if (sortie || transfert) {
                BigDecimal dispo = quantite(art, src);
                if (dispo.compareTo(q) < 0) {
                    throw new BusinessException("STOCK_INSUFFISANT", "Stock insuffisant pour « " + l.get("designation") + " » : disponible " + dispo.toPlainString()
                            + ", demandé " + q.toPlainString() + ".");
                }
                BigDecimal cu = cump(art, src);
                BigDecimal total = cu.multiply(q).setScale(4, RoundingMode.HALF_UP);
                jdbc.update("UPDATE mouvements_stock_lignes SET cout_unitaire = ?, montant_total = ? WHERE id = ?", cu, total, l.get("id"));
                if (sortie) {
                    valeurSortie = valeurSortie.add(total);
                    Long charge = l.get("compte_charge_id") != null ? ((Number) l.get("compte_charge_id")).longValue()
                            : parametres.compte(entite, "AJUSTEMENT_MOINS".equals(type) ? "COMPTE_VARIATION_STOCK" : "COMPTE_CHARGE_DEFAUT");
                    Long stock = l.get("compte_stock_id") != null ? ((Number) l.get("compte_stock_id")).longValue() : parametres.compte(entite, "COMPTE_STOCK_DEFAUT");
                    ecritures.add(LigneGeneree.debit(charge, null, "Sortie " + l.get("designation"), total));
                    ecritures.add(LigneGeneree.credit(stock, null, "Sortie " + l.get("designation"), total));
                }
                if (transfert) {
                    valoriser(entite, exercice, art, dst, q, cu, date, m);
                }
            }
            if (entree) {
                BigDecimal cu = MoneyUtils.nz((BigDecimal) l.get("cout_unitaire"));
                if (cu.signum() == 0) {
                    cu = cump(art, dst);
                }
                jdbc.update("UPDATE mouvements_stock_lignes SET cout_unitaire = ?, montant_total = ? WHERE id = ?", cu, cu.multiply(q), l.get("id"));
                valoriser(entite, exercice, art, dst, q, cu, date, m);
                if ("AJUSTEMENT_PLUS".equals(type)) {
                    BigDecimal total = cu.multiply(q);
                    Long stock = l.get("compte_stock_id") != null ? ((Number) l.get("compte_stock_id")).longValue() : parametres.compte(entite, "COMPTE_STOCK_DEFAUT");
                    ecritures.add(LigneGeneree.debit(stock, null, "Ajustement " + l.get("designation"), total));
                    ecritures.add(LigneGeneree.credit(parametres.compte(entite, "COMPTE_VARIATION_STOCK"), null, "Ajustement " + l.get("designation"), total));
                }
            }
        }
        Long pieceId = null;
        if (!ecritures.isEmpty()) {
            pieceId = compta.generer(entite, "JOURNAL_STOCK", date, "Mouvement de stock " + m.get("numero_mouvement"), "STOCK", "stocks", "mouvements_stock",
                    mouvementId, ecritures).getId();
        }
        jdbc.update("UPDATE mouvements_stock SET statut = 'VALIDE', valide_par = ?, date_validation = CURDATE(), execute_par = ?, date_execution = CURDATE(), "
                + "piece_comptable_id = ?, updated_at = NOW() WHERE id = ?", SecurityUtils.utilisateurIdCourant(), SecurityUtils.utilisateurIdCourant(), pieceId, mouvementId);
        audit.action("stocks", "mouvements_stock", mouvementId, entite, "VALIDATION", type + " " + m.get("numero_mouvement"));
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("statut", "VALIDE");
        r.put("valeurSortie", valeurSortie);
        r.put("pieceComptableId", pieceId);
        return r;
    }

    private void valoriser(Long entite, Long exercice, Long article, Long entrepot, BigDecimal qEntree, BigDecimal cuEntree, LocalDate date, Map<String, Object> m) {
        BigDecimal qAvant = quantite(article, entrepot);
        BigDecimal cuAvant = cump(article, entrepot);
        BigDecimal qApres = qAvant.add(qEntree);
        BigDecimal cu = qApres.signum() <= 0 ? cuEntree
                : qAvant.multiply(cuAvant).add(qEntree.multiply(cuEntree)).divide(qApres, 6, RoundingMode.HALF_UP);
        Long methode = jdbc.queryForList("SELECT id FROM methodes_valorisation WHERE est_methode_par_defaut = TRUE ORDER BY id LIMIT 1", Long.class).stream().findFirst().orElse(1L);
        Long ex = exercice != null ? exercice : jdbc.queryForList("SELECT id FROM exercices_comptables WHERE entite_id = ? AND date_debut <= ? AND date_fin >= ? LIMIT 1",
                Long.class, entite, date, date).stream().findFirst().orElse(null);
        Long devise = jdbc.queryForList("SELECT devise_base_id FROM entites WHERE id = ?", Long.class, entite).stream().findFirst().orElse(1L);
        jdbc.update("INSERT INTO historique_valorisation (entite_id, exercice_comptable_id, article_id, entrepot_id, methode_valorisation_id, date_valorisation, "
                        + "quantite_stock, cout_unitaire, valeur_totale, devise_id, reference_operation, calcule_par, created_at) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,NOW())",
                entite, ex, article, entrepot, methode, date, qApres, cu, qApres.multiply(cu), devise == null ? 1L : devise, m.get("numero_mouvement"),
                SecurityUtils.utilisateurIdCourant() == null ? 1L : SecurityUtils.utilisateurIdCourant());
    }

    /**
     * État des stocks valorisé par article et entrepôt, avec indicateur de seuil.
     */
    public Map<String, Object> etat(Long entrepotId) {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        List<Map<String, Object>> rows = new ArrayList<>();
        BigDecimal valeur = BigDecimal.ZERO;
        int alertes = 0;
        List<Map<String, Object>> entrepots = jdbc.queryForList("SELECT id, code, libelle FROM entrepots WHERE entite_id = ? AND deleted_at IS NULL"
                + (entrepotId != null ? " AND id = " + entrepotId.longValue() : ""), entite);
        for (Map<String, Object> e : entrepots) {
            Long eid = ((Number) e.get("id")).longValue();
            for (Map<String, Object> a : jdbc.queryForList("SELECT a.id, a.code, a.designation, a.stock_minimum, u.symbole AS unite, "
                    + "(SELECT s.quantite_minimale FROM seuils_stock s WHERE s.article_id = a.id AND s.entrepot_id = ? AND s.deleted_at IS NULL LIMIT 1) AS seuil "
                    + "FROM articles a LEFT JOIN unites_mesure u ON u.id = a.unite_mesure_id WHERE a.entite_id = ? AND a.deleted_at IS NULL AND a.est_stockable = TRUE "
                    + "ORDER BY a.code", eid, entite)) {
                Long aid = ((Number) a.get("id")).longValue();
                BigDecimal q = quantite(aid, eid);
                BigDecimal cu = cump(aid, eid);
                BigDecimal seuil = a.get("seuil") != null ? (BigDecimal) a.get("seuil") : MoneyUtils.nz((BigDecimal) a.get("stock_minimum"));
                Map<String, Object> r = new LinkedHashMap<>();
                r.put("entrepot", e.get("libelle"));
                r.put("entrepotId", eid);
                r.put("articleId", aid);
                r.put("code", a.get("code"));
                r.put("designation", a.get("designation"));
                r.put("unite", a.get("unite"));
                r.put("quantite", q);
                r.put("coutUnitaire", cu);
                r.put("valeur", q.multiply(cu).setScale(2, RoundingMode.HALF_UP));
                r.put("seuil", seuil);
                boolean alerte = seuil.signum() > 0 && q.compareTo(seuil) <= 0;
                r.put("alerte", alerte);
                if (alerte) {
                    alertes++;
                }
                valeur = valeur.add(q.multiply(cu));
                rows.add(r);
            }
        }
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("lignes", rows);
        out.put("valeurTotale", valeur.setScale(2, RoundingMode.HALF_UP));
        out.put("articlesSousSeuil", alertes);
        return out;
    }

    /** Génère les lignes théoriques d'un inventaire à partir du stock calculé. */
    @Transactional
    public int preparerInventaire(Long inventaireId) {
        Map<String, Object> inv = jdbc.queryForMap("SELECT * FROM inventaires_stock WHERE id = ?", inventaireId);
        scope.verifierEntite(((Number) inv.get("entite_id")).longValue());
        Long entrepot = ((Number) inv.get("entrepot_id")).longValue();
        jdbc.update("DELETE FROM inventaires_stock_lignes WHERE inventaire_stock_id = ?", inventaireId);
        int n = 0;
        for (Map<String, Object> a : jdbc.queryForList("SELECT id, unite_mesure_id FROM articles WHERE entite_id = ? AND est_stockable = TRUE AND deleted_at IS NULL",
                inv.get("entite_id"))) {
            Long aid = ((Number) a.get("id")).longValue();
            BigDecimal q = quantite(aid, entrepot);
            jdbc.update("INSERT INTO inventaires_stock_lignes (inventaire_stock_id, article_id, quantite_theorique, quantite_physique, ecart_quantite, cout_unitaire, "
                    + "montant_ecart, unite_mesure_id, created_at) VALUES (?,?,?,?,0,?,0,?,NOW())", inventaireId, aid, q, q, cump(aid, entrepot), a.get("unite_mesure_id"));
            n++;
        }
        jdbc.update("UPDATE inventaires_stock SET statut = 'EN_COURS', updated_at = NOW() WHERE id = ?", inventaireId);
        return n;
    }

    /** Valide l'inventaire : écarts constatés → ajustements de stock comptabilisés. */
    @Transactional
    public Map<String, Object> validerInventaire(Long inventaireId) {
        Map<String, Object> inv = jdbc.queryForMap("SELECT * FROM inventaires_stock WHERE id = ?", inventaireId);
        Long entite = ((Number) inv.get("entite_id")).longValue();
        scope.verifierEntite(entite);
        Long entrepot = ((Number) inv.get("entrepot_id")).longValue();
        BigDecimal plus = BigDecimal.ZERO;
        BigDecimal moins = BigDecimal.ZERO;
        List<Map<String, Object>> lignes = jdbc.queryForList("SELECT * FROM inventaires_stock_lignes WHERE inventaire_stock_id = ? AND deleted_at IS NULL", inventaireId);
        List<Object[]> ajoutPlus = new ArrayList<>();
        List<Object[]> ajoutMoins = new ArrayList<>();
        for (Map<String, Object> l : lignes) {
            BigDecimal ecart = ((BigDecimal) l.get("quantite_physique")).subtract((BigDecimal) l.get("quantite_theorique"));
            BigDecimal cu = (BigDecimal) l.get("cout_unitaire");
            jdbc.update("UPDATE inventaires_stock_lignes SET ecart_quantite = ?, montant_ecart = ? WHERE id = ?", ecart, ecart.multiply(cu), l.get("id"));
            if (ecart.signum() > 0) {
                plus = plus.add(ecart.multiply(cu));
                ajoutPlus.add(new Object[] {l.get("article_id"), ecart, l.get("unite_mesure_id"), cu});
            } else if (ecart.signum() < 0) {
                moins = moins.add(ecart.negate().multiply(cu));
                ajoutMoins.add(new Object[] {l.get("article_id"), ecart.negate(), l.get("unite_mesure_id"), cu});
            }
        }
        for (Object[] grp : new Object[][] {{"AJUSTEMENT_PLUS", ajoutPlus}, {"AJUSTEMENT_MOINS", ajoutMoins}}) {
            @SuppressWarnings("unchecked")
            List<Object[]> ls = (List<Object[]>) grp[1];
            if (ls.isEmpty()) {
                continue;
            }
            String type = (String) grp[0];
            String num = numeros.prochainNumero(entite, "mouvements_stock");
            Long exC = jdbc.queryForList("SELECT id FROM exercices_comptables WHERE entite_id = ? AND date_debut <= CURDATE() AND date_fin >= CURDATE() LIMIT 1", Long.class, entite)
                    .stream().findFirst().orElseThrow(() -> new BusinessException("EXERCICE", "Aucun exercice comptable ouvert."));
            Long exB = jdbc.queryForList("SELECT id FROM exercices_budgetaires WHERE entite_id = ? AND date_debut <= CURDATE() AND date_fin >= CURDATE() LIMIT 1", Long.class, entite)
                    .stream().findFirst().orElseThrow(() -> new BusinessException("EXERCICE", "Aucun exercice budgétaire ouvert."));
            jdbc.update("INSERT INTO mouvements_stock (entite_id, exercice_comptable_id, exercice_budgetaire_id, numero_mouvement, type_mouvement, date_mouvement, "
                            + "entrepot_source_id, entrepot_destination_id, reference_document, motif, statut, prepare_par, created_at) VALUES (?,?,?,?,?,CURDATE(),?,?,?,?,'BROUILLON',?,NOW())",
                    entite, exC, exB, num, type, "AJUSTEMENT_MOINS".equals(type) ? entrepot : null, "AJUSTEMENT_PLUS".equals(type) ? entrepot : null,
                    inv.get("numero_inventaire"), "Écarts d'inventaire", SecurityUtils.utilisateurIdCourant());
            Long mid = jdbc.queryForObject("SELECT id FROM mouvements_stock WHERE entite_id = ? AND numero_mouvement = ?", Long.class, entite, num);
            for (Object[] l : ls) {
                jdbc.update("INSERT INTO mouvements_stock_lignes (mouvement_stock_id, article_id, quantite, unite_mesure_id, cout_unitaire, montant_total, created_at) "
                        + "VALUES (?,?,?,?,?,?,NOW())", mid, l[0], l[1], l[2], l[3], ((BigDecimal) l[1]).multiply((BigDecimal) l[3]));
            }
            valider(mid);
        }
        jdbc.update("UPDATE inventaires_stock SET statut = 'VALIDE', total_ecarts_positifs = ?, total_ecarts_negatifs = ?, date_fin = CURDATE(), updated_at = NOW() WHERE id = ?",
                plus, moins, inventaireId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("ecartsPositifs", plus);
        r.put("ecartsNegatifs", moins);
        return r;
    }
}
