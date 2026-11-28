package bi.cefore.rusi.declaration.service;

import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.MoneyUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Déclarations fiscales (IPR, TVA — OBR) et sociales (cotisations — INSS) préparées à partir de la paie et de la comptabilité.
 * Formats, taux et modalités de dépôt à valider avec les responsables compétents (cahier §8.18).
 */
@Service
public class DeclarationOperationService {

    private final JdbcTemplate jdbc;
    private final GenerateurNumeroService numeros;
    private final ParametreService parametres;
    private final DataScopeService scope;
    private final RequestContext ctx;

    public DeclarationOperationService(JdbcTemplate jdbc, GenerateurNumeroService numeros, ParametreService parametres, DataScopeService scope, RequestContext ctx) {
        this.jdbc = jdbc;
        this.numeros = numeros;
        this.parametres = parametres;
        this.scope = scope;
        this.ctx = ctx;
    }

    /** Déclaration sociale mensuelle (INSS) à partir des cotisations des bulletins validés de la période de paie. */
    @Transactional
    public Long genererSociale(Long periodePaieId, Long organismeId) {
        Map<String, Object> per = jdbc.queryForMap("SELECT * FROM periodes_paie WHERE id = ?", periodePaieId);
        Long entite = ((Number) per.get("entite_id")).longValue();
        scope.verifierEntite(entite);
        Long org = organismeId != null ? organismeId : jdbc.queryForObject("SELECT id FROM organismes_declaratifs WHERE code = 'INSS' LIMIT 1", Long.class);
        List<Map<String, Object>> lignes = jdbc.queryForList("SELECT t.code, t.libelle, COUNT(DISTINCT b.employe_id) AS nb, SUM(c.base_cotisation) AS base, "
                + "MAX(c.taux_salarial) AS ts, SUM(c.montant_salarial) AS ms, MAX(c.taux_patronal) AS tp, SUM(c.montant_patronal) AS mp FROM cotisations_paie c "
                + "JOIN bulletins_paie b ON b.id = c.bulletin_paie_id JOIN taux_cotisations t ON t.id = c.taux_cotisation_id WHERE b.periode_paie_id = ? "
                + "AND b.statut IN ('VALIDE','PAYE') AND (c.organisme_id = ? OR c.organisme_id IS NULL) GROUP BY t.code, t.libelle", periodePaieId, org);
        if (lignes.isEmpty()) {
            throw new BusinessException("DECLARATION", "Aucune cotisation validée pour cette période de paie.");
        }
        Map<String, Object> tot = jdbc.queryForMap("SELECT COUNT(DISTINCT employe_id) AS nb, COALESCE(SUM(salaire_brut),0) AS masse FROM bulletins_paie "
                + "WHERE periode_paie_id = ? AND statut IN ('VALIDE','PAYE')", periodePaieId);
        BigDecimal base = BigDecimal.ZERO;
        BigDecimal sal = BigDecimal.ZERO;
        BigDecimal pat = BigDecimal.ZERO;
        for (Map<String, Object> l : lignes) {
            base = base.add((BigDecimal) l.get("base"));
            sal = sal.add((BigDecimal) l.get("ms"));
            pat = pat.add((BigDecimal) l.get("mp"));
        }
        LocalDate fin = ((Date) per.get("date_fin")).toLocalDate();
        Long ex = ((Number) jdbc.queryForObject("SELECT id FROM exercices_comptables WHERE entite_id = ? AND date_debut <= ? AND date_fin >= ? LIMIT 1", Long.class,
                entite, fin, fin)).longValue();
        String num = numeros.prochainNumero(entite, "declarations_sociales");
        jdbc.update("INSERT INTO declarations_sociales (entite_id, organisme_id, exercice_comptable_id, periode_paie_id, code_declaration, numero_declaration, "
                        + "type_declaration, date_declaration, periode_debut, periode_fin, date_echeance, nombre_employes, masse_salariale, total_base_cotisation, "
                        + "total_part_salariale, total_part_patronale, montant_total, montant_restant, statut, preparee_par, created_at) "
                        + "VALUES (?,?,?,?,?,?,'COTISATIONS_MENSUELLES',CURDATE(),?,?,?,?,?,?,?,?,?,?,'EN_PREPARATION',?,NOW())", entite, org, ex, periodePaieId,
                "INSS-" + per.get("code"), num, per.get("date_debut"), fin, fin.plusDays(15), tot.get("nb"), tot.get("masse"), base, sal, pat, sal.add(pat), sal.add(pat),
                SecurityUtils.utilisateurIdCourant());
        Long id = jdbc.queryForObject("SELECT id FROM declarations_sociales WHERE entite_id = ? AND numero_declaration = ?", Long.class, entite, num);
        int o = 1;
        for (Map<String, Object> l : lignes) {
            jdbc.update("INSERT INTO declarations_sociales_lignes (declaration_sociale_id, code_rubrique, libelle, nombre_employes, base_cotisation, taux_salarial, "
                    + "montant_salarial, taux_patronal, montant_patronal, montant_total, ordre_affichage, created_at) VALUES (?,?,?,?,?,?,?,?,?,?,?,NOW())", id, l.get("code"),
                    l.get("libelle"), l.get("nb"), l.get("base"), MoneyUtils.nz((BigDecimal) l.get("ts")), l.get("ms"), MoneyUtils.nz((BigDecimal) l.get("tp")), l.get("mp"),
                    ((BigDecimal) l.get("ms")).add((BigDecimal) l.get("mp")), o++);
        }
        return id;
    }

    /** Déclaration fiscale : IPR retenu sur la paie de la période, ou TVA (collectée – déductible) d'une période comptable. */
    @Transactional
    public Long genererFiscale(String type, Long periodePaieId, LocalDate debut, LocalDate fin) {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        Long org = jdbc.queryForObject("SELECT id FROM organismes_declaratifs WHERE code = 'OBR' LIMIT 1", Long.class);
        BigDecimal base;
        BigDecimal brut;
        BigDecimal deduction = BigDecimal.ZERO;
        LocalDate d;
        LocalDate f;
        String libBase;
        if ("IPR".equalsIgnoreCase(type)) {
            Map<String, Object> per = jdbc.queryForMap("SELECT * FROM periodes_paie WHERE id = ?", periodePaieId);
            d = ((Date) per.get("date_debut")).toLocalDate();
            f = ((Date) per.get("date_fin")).toLocalDate();
            Map<String, Object> m = jdbc.queryForMap("SELECT COALESCE(SUM(CASE WHEN bl.code_rubrique = 'IPR' THEN bl.base_calcul ELSE 0 END),0) AS base, "
                    + "COALESCE(SUM(CASE WHEN bl.code_rubrique = 'IPR' THEN bl.montant ELSE 0 END),0) AS ipr FROM bulletins_paie_lignes bl JOIN bulletins_paie b "
                    + "ON b.id = bl.bulletin_paie_id WHERE b.periode_paie_id = ? AND b.statut IN ('VALIDE','PAYE')", periodePaieId);
            base = (BigDecimal) m.get("base");
            brut = (BigDecimal) m.get("ipr");
            libBase = "Impôt professionnel sur les rémunérations";
        } else if ("TVA".equalsIgnoreCase(type)) {
            d = debut;
            f = fin;
            if (d == null || f == null) {
                throw new BusinessException("DECLARATION", "Indiquez les dates de début et de fin de la période de TVA.");
            }
            String collectee = parametres.valeur(entite, "COMPTE_TVA_COLLECTEE", "4431");
            String deductible = parametres.valeur(entite, "COMPTE_TVA_DEDUCTIBLE", "4451");
            brut = MoneyUtils.nz(jdbc.queryForObject("SELECT COALESCE(SUM(credit - debit),0) FROM v_grand_livre WHERE entite_id = ? AND numero_compte LIKE ? "
                    + "AND date_comptable BETWEEN ? AND ?", BigDecimal.class, entite, collectee + "%", d, f));
            deduction = MoneyUtils.nz(jdbc.queryForObject("SELECT COALESCE(SUM(debit - credit),0) FROM v_grand_livre WHERE entite_id = ? AND numero_compte LIKE ? "
                    + "AND date_comptable BETWEEN ? AND ?", BigDecimal.class, entite, deductible + "%", d, f));
            base = brut;
            libBase = "TVA collectée";
        } else {
            throw new BusinessException("DECLARATION", "Type de déclaration fiscale non pris en charge : " + type + " (IPR ou TVA).");
        }
        Long ex = jdbc.queryForObject("SELECT id FROM exercices_comptables WHERE entite_id = ? AND date_debut <= ? AND date_fin >= ? LIMIT 1", Long.class, entite, f, f);
        String num = numeros.prochainNumero(entite, "declarations_fiscales");
        BigDecimal total = brut.subtract(deduction).max(BigDecimal.ZERO);
        jdbc.update("INSERT INTO declarations_fiscales (entite_id, organisme_id, exercice_comptable_id, code_declaration, numero_declaration, type_declaration, "
                        + "date_declaration, periode_debut, periode_fin, date_echeance, montant_base, montant_brut, montant_deductions, montant_total, montant_restant, statut, "
                        + "preparee_par, created_at) VALUES (?,?,?,?,?,?,CURDATE(),?,?,?,?,?,?,?,?,'EN_PREPARATION',?,NOW())", entite, org, ex,
                type.toUpperCase() + "-" + f.getYear() + "-" + String.format("%02d", f.getMonthValue()), num, type.toUpperCase(), d, f, f.plusDays(15), base, brut,
                deduction, total, total, SecurityUtils.utilisateurIdCourant());
        Long id = jdbc.queryForObject("SELECT id FROM declarations_fiscales WHERE entite_id = ? AND numero_declaration = ?", Long.class, entite, num);
        jdbc.update("INSERT INTO declarations_fiscales_lignes (declaration_fiscale_id, code_rubrique, libelle, base_imposable, montant_brut, montant_deduction, montant_net, "
                + "ordre_affichage, created_at) VALUES (?,?,?,?,?,?,?,1,NOW())", id, type.toUpperCase(), libBase, base, brut, deduction, total);
        return id;
    }

    @Transactional
    public void changerStatut(String table, Long id, String nouveau, String reference) {
        if (!"declarations_fiscales".equals(table) && !"declarations_sociales".equals(table)) {
            throw new BusinessException("DECLARATION", "Table invalide.");
        }
        Map<String, Object> dcl = jdbc.queryForMap("SELECT entite_id, statut FROM " + table + " WHERE id = ?", id);
        scope.verifierEntite(((Number) dcl.get("entite_id")).longValue());
        if ("VALIDEE".equals(nouveau)) {
            jdbc.update("UPDATE " + table + " SET statut = 'VALIDEE', validee_par = ?, date_validation = CURDATE(), updated_at = NOW() WHERE id = ?",
                    SecurityUtils.utilisateurIdCourant(), id);
        } else if ("TRANSMISE".equals(nouveau)) {
            if (!"VALIDEE".equals(dcl.get("statut"))) {
                throw new BusinessException("DECLARATION", "La déclaration doit être validée avant transmission.");
            }
            jdbc.update("UPDATE " + table + " SET statut = 'TRANSMISE', reference_depot = ?, date_transmission = CURDATE(), updated_at = NOW() WHERE id = ?", reference, id);
        } else {
            throw new BusinessException("DECLARATION", "Statut cible non autorisé.");
        }
    }

    public Map<String, Object> calendrier() {
        Long entite = ctx.entiteId();
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("fiscales", jdbc.queryForList("SELECT id, numero_declaration, type_declaration, date_echeance, montant_total, statut FROM declarations_fiscales "
                + "WHERE entite_id = ? AND deleted_at IS NULL ORDER BY date_echeance DESC LIMIT 24", entite));
        r.put("sociales", jdbc.queryForList("SELECT id, numero_declaration, type_declaration, date_echeance, montant_total, statut FROM declarations_sociales "
                + "WHERE entite_id = ? AND deleted_at IS NULL ORDER BY date_echeance DESC LIMIT 24", entite));
        return r;
    }
}
