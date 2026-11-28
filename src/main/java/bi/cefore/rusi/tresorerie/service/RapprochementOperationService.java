package bi.cefore.rusi.tresorerie.service;

import bi.cefore.rusi.comptabilite.service.ImportComptableServiceAcces;
import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.HashUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Rapprochement bancaire : import de relevé (CSV : date;libellé;débit;crédit;référence;date de valeur), dédoublonnage par empreinte,
 * rapprochement automatique (montant, sens, ± 7 jours) et manuel, justification des écarts et validation.
 */
@Service
public class RapprochementOperationService {

    private final JdbcTemplate jdbc;
    private final GenerateurNumeroService numeros;
    private final TresorerieOperationService tresorerie;
    private final DataScopeService scope;
    private final RequestContext ctx;

    public RapprochementOperationService(JdbcTemplate jdbc, GenerateurNumeroService numeros, TresorerieOperationService tresorerie,
                                         DataScopeService scope, RequestContext ctx) {
        this.jdbc = jdbc;
        this.numeros = numeros;
        this.tresorerie = tresorerie;
        this.scope = scope;
        this.ctx = ctx;
    }

    @Transactional
    public Map<String, Object> importerReleve(Long compteBancaireId, InputStream in, String nomFichier, BigDecimal soldeInitial) {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        Map<String, Object> cb = jdbc.queryForMap("SELECT id, entite_id, devise_id FROM comptes_bancaires WHERE id = ?", compteBancaireId);
        List<String[]> lignes = ImportComptableServiceAcces.lire(in);
        if (lignes.isEmpty()) {
            throw new BusinessException("RELEVE", "Le relevé est vide.");
        }
        LocalDate debut = null;
        LocalDate fin = null;
        BigDecimal td = BigDecimal.ZERO;
        BigDecimal tc = BigDecimal.ZERO;
        for (String[] l : lignes) {
            LocalDate d = ImportComptableServiceAcces.date(l[0]);
            debut = debut == null || d.isBefore(debut) ? d : debut;
            fin = fin == null || d.isAfter(fin) ? d : fin;
            td = td.add(ImportComptableServiceAcces.montant(l.length > 2 ? l[2] : "0"));
            tc = tc.add(ImportComptableServiceAcces.montant(l.length > 3 ? l[3] : "0"));
        }
        BigDecimal si = soldeInitial == null ? BigDecimal.ZERO : soldeInitial;
        BigDecimal sf = si.add(tc).subtract(td);
        jdbc.update("INSERT INTO releves_bancaires (entite_id, compte_bancaire_id, numero_releve, date_debut, date_fin, date_reception, solde_initial, total_debits, "
                        + "total_credits, solde_final, devise_id, nom_fichier, format_import, statut, importe_par, created_at) VALUES (?,?,?,?,?,NOW(),?,?,?,?,?,?,'CSV','IMPORTE',?,NOW())",
                entite, compteBancaireId, numeros.prochainNumero(entite, "releves_bancaires"), debut, fin, si, td, tc, sf, cb.get("devise_id"), nomFichier,
                SecurityUtils.utilisateurIdCourant());
        Long releveId = jdbc.queryForObject("SELECT MAX(id) FROM releves_bancaires WHERE compte_bancaire_id = ?", Long.class, compteBancaireId);
        Set<String> existantes = new HashSet<>(jdbc.queryForList("SELECT rl.empreinte_operation FROM releves_bancaires_lignes rl JOIN releves_bancaires r "
                + "ON r.id = rl.releve_bancaire_id WHERE r.compte_bancaire_id = ? AND rl.empreinte_operation IS NOT NULL", String.class, compteBancaireId));
        int n = 0;
        int doublons = 0;
        BigDecimal solde = si;
        for (String[] l : lignes) {
            BigDecimal d = ImportComptableServiceAcces.montant(l.length > 2 ? l[2] : "0");
            BigDecimal c = ImportComptableServiceAcces.montant(l.length > 3 ? l[3] : "0");
            String ref = l.length > 4 ? l[4] : null;
            String empreinte = HashUtils.sha256(compteBancaireId + "|" + l[0] + "|" + l[1] + "|" + d + "|" + c + "|" + ref);
            if (existantes.contains(empreinte)) {
                doublons++;
                continue;
            }
            existantes.add(empreinte);
            solde = solde.add(c).subtract(d);
            jdbc.update("INSERT INTO releves_bancaires_lignes (releve_bancaire_id, numero_ligne, date_operation, date_valeur, reference_banque, libelle, debit, credit, "
                            + "solde, devise_id, empreinte_operation, statut_rapprochement, created_at) VALUES (?,?,?,?,?,?,?,?,?,?,?,'NON_RAPPROCHE',NOW())",
                    releveId, ++n, ImportComptableServiceAcces.date(l[0]), l.length > 5 && !l[5].isBlank() ? ImportComptableServiceAcces.date(l[5]) : null, ref,
                    l[1].length() > 255 ? l[1].substring(0, 255) : l[1], d, c, solde, cb.get("devise_id"), empreinte);
        }
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("releveId", releveId);
        r.put("lignesImportees", n);
        r.put("doublonsIgnores", doublons);
        r.put("soldeFinal", sf);
        return r;
    }

    /**
     * Rapprochement automatique d'un relevé avec les opérations bancaires internes non rapprochées.
     */
    @Transactional
    public Map<String, Object> rapprocherAutomatiquement(Long releveId) {
        Map<String, Object> rel = jdbc.queryForMap("SELECT * FROM releves_bancaires WHERE id = ?", releveId);
        Long entite = ((Number) rel.get("entite_id")).longValue();
        scope.verifierEntite(entite);
        Long cb = ((Number) rel.get("compte_bancaire_id")).longValue();
        Long rapId = rapprochement(rel, entite, cb);
        List<Map<String, Object>> lignes = jdbc.queryForList("SELECT * FROM releves_bancaires_lignes WHERE releve_bancaire_id = ? AND statut_rapprochement = 'NON_RAPPROCHE' "
                + "AND deleted_at IS NULL ORDER BY date_operation", releveId);
        List<Map<String, Object>> ops = jdbc.queryForList("SELECT * FROM operations_bancaires WHERE compte_bancaire_id = ? AND statut_rapprochement = 'NON_RAPPROCHE' "
                + "AND deleted_at IS NULL ORDER BY date_operation", cb);
        Set<Long> utilisees = new HashSet<>();
        int n = 0;
        for (Map<String, Object> l : lignes) {
            BigDecimal debit = (BigDecimal) l.get("debit");
            BigDecimal credit = (BigDecimal) l.get("credit");
            String sens = debit.signum() > 0 ? "SORTIE" : "ENTREE";
            BigDecimal montant = debit.signum() > 0 ? debit : credit;
            LocalDate d = ((Date) l.get("date_operation")).toLocalDate();
            Map<String, Object> best = null;
            long bestEcart = Long.MAX_VALUE;
            for (Map<String, Object> o : ops) {
                Long oid = ((Number) o.get("id")).longValue();
                if (utilisees.contains(oid) || !sens.equals(o.get("sens")) || ((BigDecimal) o.get("montant")).compareTo(montant) != 0) {
                    continue;
                }
                long ecart = Math.abs(ChronoUnit.DAYS.between(((Date) o.get("date_operation")).toLocalDate(), d));
                if (ecart <= 7 && ecart < bestEcart) {
                    best = o;
                    bestEcart = ecart;
                }
            }
            if (best != null) {
                Long oid = ((Number) best.get("id")).longValue();
                lier(rapId, ((Number) l.get("id")).longValue(), oid, montant, "AUTOMATIQUE");
                utilisees.add(oid);
                n++;
            }
        }
        recalculer(rapId);
        Map<String, Object> r = new LinkedHashMap<>(etat(rapId));
        r.put("rapprochementsAutomatiques", n);
        return r;
    }

    @Transactional
    public Map<String, Object> rapprocherManuellement(Long rapprochementId, Long releveLigneId, Long operationId, String motifEcart) {
        Map<String, Object> rap = jdbc.queryForMap("SELECT * FROM rapprochements_bancaires WHERE id = ?", rapprochementId);
        scope.verifierEntite(((Number) rap.get("entite_id")).longValue());
        if ("VALIDE".equals(rap.get("statut"))) {
            throw new BusinessException("RAPPROCHEMENT", "Rapprochement déjà validé.");
        }
        Map<String, Object> l = jdbc.queryForMap("SELECT * FROM releves_bancaires_lignes WHERE id = ?", releveLigneId);
        BigDecimal montant = ((BigDecimal) l.get("debit")).signum() > 0 ? (BigDecimal) l.get("debit") : (BigDecimal) l.get("credit");
        BigDecimal ecart = BigDecimal.ZERO;
        if (operationId != null) {
            BigDecimal mo = jdbc.queryForObject("SELECT montant FROM operations_bancaires WHERE id = ?", BigDecimal.class, operationId);
            ecart = montant.subtract(mo);
            if (ecart.signum() != 0 && (motifEcart == null || motifEcart.isBlank())) {
                throw new BusinessException("ECART", "Montants différents (écart " + ecart.toPlainString() + ") : motif obligatoire.");
            }
        }
        lier(rapprochementId, releveLigneId, operationId, montant, operationId == null ? "JUSTIFIE_SANS_OPERATION" : "MANUEL");
        if (ecart.signum() != 0 || motifEcart != null) {
            jdbc.update("UPDATE rapprochements_bancaires_lignes SET ecart = ?, motif_ecart = ? WHERE rapprochement_bancaire_id = ? AND releve_bancaire_ligne_id = ?",
                    ecart, motifEcart, rapprochementId, releveLigneId);
        }
        recalculer(rapprochementId);
        return etat(rapprochementId);
    }

    @Transactional
    public Map<String, Object> valider(Long rapprochementId) {
        Map<String, Object> rap = jdbc.queryForMap("SELECT * FROM rapprochements_bancaires WHERE id = ?", rapprochementId);
        scope.verifierEntite(((Number) rap.get("entite_id")).longValue());
        recalculer(rapprochementId);
        jdbc.update("UPDATE rapprochements_bancaires SET statut = 'VALIDE', valide_par = ?, updated_at = NOW() WHERE id = ?",
                SecurityUtils.utilisateurIdCourant(), rapprochementId);
        jdbc.update("UPDATE releves_bancaires SET statut = 'RAPPROCHE', updated_at = NOW() WHERE id = ?", rap.get("releve_bancaire_id"));
        return etat(rapprochementId);
    }

    public Map<String, Object> etat(Long rapprochementId) {
        Map<String, Object> rap = jdbc.queryForMap("SELECT * FROM rapprochements_bancaires WHERE id = ?", rapprochementId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("rapprochement", rap);
        r.put("lignesRapprochees", jdbc.queryForList("SELECT rl.*, l.date_operation AS date_releve, l.libelle AS libelle_releve, o.date_operation AS date_interne, "
                + "o.libelle AS libelle_interne FROM rapprochements_bancaires_lignes rl JOIN releves_bancaires_lignes l ON l.id = rl.releve_bancaire_ligne_id "
                + "LEFT JOIN operations_bancaires o ON o.id = rl.operation_bancaire_id WHERE rl.rapprochement_bancaire_id = ? AND rl.deleted_at IS NULL", rapprochementId));
        r.put("releveNonRapproche", jdbc.queryForList("SELECT * FROM releves_bancaires_lignes WHERE releve_bancaire_id = ? AND statut_rapprochement = 'NON_RAPPROCHE' "
                + "AND deleted_at IS NULL ORDER BY date_operation", rap.get("releve_bancaire_id")));
        r.put("operationsNonRapprochees", jdbc.queryForList("SELECT * FROM operations_bancaires WHERE compte_bancaire_id = ? AND statut_rapprochement = 'NON_RAPPROCHE' "
                + "AND deleted_at IS NULL ORDER BY date_operation", rap.get("compte_bancaire_id")));
        return r;
    }

    private Long rapprochement(Map<String, Object> rel, Long entite, Long cb) {
        List<Long> ex = jdbc.queryForList("SELECT id FROM rapprochements_bancaires WHERE releve_bancaire_id = ? AND statut <> 'VALIDE' AND deleted_at IS NULL",
                Long.class, rel.get("id"));
        if (!ex.isEmpty()) {
            return ex.get(0);
        }
        jdbc.update("INSERT INTO rapprochements_bancaires (entite_id, compte_bancaire_id, releve_bancaire_id, numero_rapprochement, date_debut, date_fin, "
                        + "date_rapprochement, solde_comptable, solde_bancaire, ecart, type_rapprochement, statut, rapproche_par, created_at) "
                        + "VALUES (?,?,?,?,?,?,NOW(),?,?,0,'AUTOMATIQUE','EN_COURS',?,NOW())", entite, cb, rel.get("id"),
                numeros.prochainNumero(entite, "rapprochements_bancaires"), rel.get("date_debut"), rel.get("date_fin"), tresorerie.soldeBanque(cb),
                rel.get("solde_final"), SecurityUtils.utilisateurIdCourant());
        return jdbc.queryForObject("SELECT MAX(id) FROM rapprochements_bancaires WHERE releve_bancaire_id = ?", Long.class, rel.get("id"));
    }

    private void lier(Long rapId, Long releveLigneId, Long operationId, BigDecimal montant, String type) {
        jdbc.update("INSERT INTO rapprochements_bancaires_lignes (rapprochement_bancaire_id, operation_bancaire_id, releve_bancaire_ligne_id, montant_rapproche, "
                + "type_correspondance, ecart, statut, created_at) VALUES (?,?,?,?,?,0,'RAPPROCHE',NOW())", rapId, operationId, releveLigneId, montant, type);
        jdbc.update("UPDATE releves_bancaires_lignes SET statut_rapprochement = 'RAPPROCHE' WHERE id = ?", releveLigneId);
        if (operationId != null) {
            jdbc.update("UPDATE operations_bancaires SET statut_rapprochement = 'RAPPROCHE', releve_bancaire_ligne_id = ? WHERE id = ?", releveLigneId, operationId);
        }
    }

    private void recalculer(Long rapId) {
        Map<String, Object> rap = jdbc.queryForMap("SELECT r.*, rb.solde_final FROM rapprochements_bancaires r JOIN releves_bancaires rb ON rb.id = r.releve_bancaire_id "
                + "WHERE r.id = ?", rapId);
        BigDecimal comptable = tresorerie.soldeBanque(((Number) rap.get("compte_bancaire_id")).longValue());
        BigDecimal bancaire = (BigDecimal) rap.get("solde_final");
        jdbc.update("UPDATE rapprochements_bancaires SET solde_comptable = ?, solde_bancaire = ?, ecart = ?, updated_at = NOW() WHERE id = ?",
                comptable, bancaire, bancaire.subtract(comptable), rapId);
    }
}
