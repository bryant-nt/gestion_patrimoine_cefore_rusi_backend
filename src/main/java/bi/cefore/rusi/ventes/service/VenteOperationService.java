package bi.cefore.rusi.ventes.service;

import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService.LigneGeneree;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.MoneyUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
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
 * Ventes et recettes : validation des factures clients (écriture de vente, TVA collectée) et encaissements
 * (écriture de trésorerie, lettrage des montants restant dus).
 */
@Service
public class VenteOperationService {

    private final JdbcTemplate jdbc;
    private final ComptabilisationService compta;
    private final TresorerieOperationService tresorerie;
    private final ParametreService parametres;
    private final DataScopeService scope;

    public VenteOperationService(JdbcTemplate jdbc, ComptabilisationService compta, TresorerieOperationService tresorerie, ParametreService parametres,
                                 DataScopeService scope) {
        this.jdbc = jdbc;
        this.compta = compta;
        this.tresorerie = tresorerie;
        this.parametres = parametres;
        this.scope = scope;
    }

    @Transactional
    public Map<String, Object> validerFacture(Long factureId) {
        Map<String, Object> f = ligne("factures_clients", factureId);
        statut(f, "BROUILLON", "SOUMISE");
        Long entite = lng(f.get("entite_id"));
        String lib = "Facture client " + f.get("numero_facture");
        List<LigneGeneree> ecritures = new ArrayList<>();
        BigDecimal ht = BigDecimal.ZERO;
        BigDecimal tva = BigDecimal.ZERO;
        BigDecimal remise = BigDecimal.ZERO;
        for (Map<String, Object> l : jdbc.queryForList("SELECT * FROM factures_clients_lignes WHERE facture_client_id = ? AND deleted_at IS NULL", factureId)) {
            BigDecimal brut = ((BigDecimal) l.get("quantite")).multiply((BigDecimal) l.get("prix_unitaire"));
            BigDecimal r = MoneyUtils.nz((BigDecimal) l.get("remise"));
            BigDecimal mht = brut.subtract(r).setScale(4, RoundingMode.HALF_UP);
            BigDecimal mtx = MoneyUtils.pourcentage(mht, MoneyUtils.nz((BigDecimal) l.get("taux_taxe")));
            jdbc.update("UPDATE factures_clients_lignes SET montant_ht = ?, montant_taxe = ?, montant_ttc = ? WHERE id = ?", mht, mtx, mht.add(mtx), l.get("id"));
            Long compte = l.get("compte_comptable_id") != null ? lng(l.get("compte_comptable_id")) : parametres.compte(entite, "COMPTE_PRODUIT_DEFAUT");
            ecritures.add(LigneGeneree.credit(compte, null, lib + " — " + l.get("designation"), mht));
            ht = ht.add(mht);
            tva = tva.add(mtx);
            remise = remise.add(r);
        }
        if (ht.signum() == 0) {
            throw new BusinessException("FACTURE_VIDE", "La facture ne comporte aucune ligne.");
        }
        if (tva.signum() > 0) {
            ecritures.add(LigneGeneree.credit(parametres.compte(entite, "COMPTE_TVA_COLLECTEE"), null, "TVA " + lib, tva));
        }
        BigDecimal ttc = ht.add(tva);
        LocalDate date = ((Date) f.get("date_facture")).toLocalDate();
        LocalDate ech = f.get("date_echeance") == null ? date.plusDays(30) : ((Date) f.get("date_echeance")).toLocalDate();
        ecritures.add(0, LigneGeneree.debit(parametres.compteTiers(entite, "COMPTE_CLIENT", lng(f.get("client_id"))), lng(f.get("client_id")), lib, ttc).avecEcheance(ech));
        PieceComptable p = compta.generer(entite, "JOURNAL_VENTE", date, lib, "VENTE", "ventes", "factures_clients", factureId, ecritures);
        jdbc.update("UPDATE factures_clients SET montant_ht = ?, montant_taxes = ?, montant_remise = ?, montant_ttc = ?, montant_restant = ? - montant_encaisse, "
                        + "statut = 'VALIDEE', valide_par = ?, date_validation = CURDATE(), updated_at = NOW() WHERE id = ?", ht, tva, remise, ttc, ttc,
                SecurityUtils.utilisateurIdCourant(), factureId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("montantTtc", ttc);
        r.put("numeroPiece", p.getNumeroPiece());
        return r;
    }

    @Transactional
    public Map<String, Object> validerEncaissement(Long encaissementId) {
        Map<String, Object> e = ligne("encaissements_clients", encaissementId);
        statut(e, "BROUILLON");
        Long entite = lng(e.get("entite_id"));
        BigDecimal m = (BigDecimal) e.get("montant");
        TresorerieOperationService.Tresor t = tresorerie.tresor(entite, lng(e.get("compte_bancaire_id")), lng(e.get("caisse_id")));
        LocalDate d = ((Date) e.get("date_encaissement")).toLocalDate();
        String lib = "Encaissement " + e.get("numero_encaissement");
        PieceComptable p = compta.genererSurJournal(entite, t.journalId(), d, lib, "ENCAISSEMENT", "ventes", "encaissements_clients", encaissementId,
                List.of(LigneGeneree.debit(t.compteComptableId(), null, lib, m),
                        LigneGeneree.credit(parametres.compteTiers(entite, "COMPTE_CLIENT", lng(e.get("client_id"))), lng(e.get("client_id")), lib, m)));
        tresorerie.mouvement(entite, t, null, "ENCAISSEMENT_CLIENT", "ENTREE", d, m, lib, String.valueOf(e.get("numero_encaissement")), p.getId());
        if (e.get("facture_client_id") != null) {
            Map<String, Object> f = ligne("factures_clients", lng(e.get("facture_client_id")));
            BigDecimal reste = MoneyUtils.nz((BigDecimal) f.get("montant_restant")).subtract(m);
            jdbc.update("UPDATE factures_clients SET montant_encaisse = montant_encaisse + ?, montant_restant = ?, statut = ?, updated_at = NOW() WHERE id = ?", m,
                    reste.max(BigDecimal.ZERO), reste.signum() <= 0 ? "PAYEE" : "PARTIELLEMENT_PAYEE", f.get("id"));
        }
        jdbc.update("UPDATE encaissements_clients SET statut = 'VALIDE', confirme_par = ?, date_confirmation = CURDATE(), piece_comptable_id = ?, updated_at = NOW() "
                + "WHERE id = ?", SecurityUtils.utilisateurIdCourant(), p.getId(), encaissementId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("numeroPiece", p.getNumeroPiece());
        return r;
    }

    private Map<String, Object> ligne(String table, Long id) {
        List<Map<String, Object>> rs = jdbc.queryForList("SELECT * FROM " + table + " WHERE id = ? AND deleted_at IS NULL", id);
        if (rs.isEmpty()) {
            throw new BusinessException("INTROUVABLE", "Enregistrement introuvable (" + table + " #" + id + ").");
        }
        scope.verifierEntite(lng(rs.get(0).get("entite_id")));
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
