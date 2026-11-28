package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.service.ChaineDepenseService;
import bi.cefore.rusi.reporting.service.PdfReportService;
import bi.cefore.rusi.reporting.service.PdfReportService.Colonne;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.dto.MotifRequest;
import bi.cefore.rusi.shared.export.ExportService;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Opérations budgétaires : approbation du budget, chaîne de la dépense, modifications et exécution.
 */
@RestController
@RequestMapping("/api/v1/budget/operations")
@Tag(name = "Budget & PTBA — Opérations")
public class BudgetOperationsController {

    private final ChaineDepenseService service;
    private final PermissionChecker perm;
    private final RequestContext ctx;
    private final PdfReportService pdf;
    private final ExportService export;

    public BudgetOperationsController(ChaineDepenseService service, PermissionChecker perm, RequestContext ctx, PdfReportService pdf, ExportService export) {
        this.service = service;
        this.perm = perm;
        this.ctx = ctx;
        this.pdf = pdf;
        this.export = export;
    }

    @PostMapping("/budgets/{id}/soumettre")
    public ApiResponse<Object> soumettre(@PathVariable Long id) {
        perm.exiger("BUDGETS", "SOUMETTRE");
        return ApiResponse.ok(service.soumettreBudget(id).getStatut(), "Budget soumis à l'approbation");
    }

    @PostMapping("/budgets/{id}/approuver")
    public ApiResponse<Object> approuver(@PathVariable Long id) {
        perm.exiger("BUDGETS", "APPROUVER");
        return ApiResponse.ok(service.approuverBudget(id).getStatut(), "Budget approuvé");
    }

    @PostMapping("/budgets/{id}/rejeter")
    public ApiResponse<Object> rejeter(@PathVariable Long id, @RequestBody MotifRequest req) {
        perm.exiger("BUDGETS", "REJETER");
        return ApiResponse.ok(service.rejeterBudget(id, req.motif()).getStatut(), "Budget rejeté");
    }

    @GetMapping("/lignes/{id}/disponible")
    public ApiResponse<BigDecimal> disponible(@PathVariable Long id) {
        perm.exiger("LIGNES_BUDGETAIRES", "CONSULTER");
        return ApiResponse.ok(service.creditDisponible(id));
    }

    @PostMapping("/engagements/{id}/valider")
    public ApiResponse<Object> validerEngagement(@PathVariable Long id) {
        perm.exiger("ENGAGEMENTS_BUDGETAIRES", "VALIDER");
        return ApiResponse.ok(service.validerEngagement(id).getStatut(), "Engagement validé : crédits réservés");
    }

    @PostMapping("/engagements/{id}/annuler")
    public ApiResponse<Object> annulerEngagement(@PathVariable Long id, @RequestBody(required = false) MotifRequest req) {
        perm.exiger("ENGAGEMENTS_BUDGETAIRES", "ANNULER");
        return ApiResponse.ok(service.annulerEngagement(id, req == null ? null : req.motif()).getStatut(), "Engagement annulé");
    }

    @PostMapping("/liquidations/{id}/valider")
    public ApiResponse<Object> validerLiquidation(@PathVariable Long id) {
        perm.exiger("LIQUIDATIONS_BUDGETAIRES", "VALIDER");
        return ApiResponse.ok(service.validerLiquidation(id).getStatut(), "Liquidation validée et comptabilisée");
    }

    @PostMapping("/liquidations/{id}/annuler")
    public ApiResponse<Object> annulerLiquidation(@PathVariable Long id, @RequestBody(required = false) MotifRequest req) {
        perm.exiger("LIQUIDATIONS_BUDGETAIRES", "ANNULER");
        return ApiResponse.ok(service.annulerLiquidation(id, req == null ? null : req.motif()).getStatut(), "Liquidation annulée (écriture extournée)");
    }

    @PostMapping("/ordonnancements/{id}/valider")
    public ApiResponse<Object> validerOrdonnancement(@PathVariable Long id) {
        perm.exiger("ORDONNANCEMENTS_BUDGETAIRES", "VALIDER");
        return ApiResponse.ok(service.validerOrdonnancement(id).getStatut(), "Ordonnancement validé : ordre de paiement créé");
    }

    @PostMapping("/ordonnancements/{id}/annuler")
    public ApiResponse<Object> annulerOrdonnancement(@PathVariable Long id, @RequestBody(required = false) MotifRequest req) {
        perm.exiger("ORDONNANCEMENTS_BUDGETAIRES", "ANNULER");
        return ApiResponse.ok(service.annulerOrdonnancement(id, req == null ? null : req.motif()).getStatut(), "Ordonnancement annulé");
    }

    @PostMapping("/reallocations/{id}/approuver")
    public ApiResponse<Object> approuverReallocation(@PathVariable Long id) {
        perm.exiger("REALLOCATIONS_BUDGETAIRES", "APPROUVER");
        return ApiResponse.ok(service.approuverReallocation(id).getStatut(), "Réallocation approuvée");
    }

    @PostMapping("/revisions/{id}/approuver")
    public ApiResponse<Object> approuverRevision(@PathVariable Long id) {
        perm.exiger("REVISIONS_BUDGETAIRES", "APPROUVER");
        return ApiResponse.ok(service.approuverRevision(id).getStatut(), "Révision approuvée");
    }

    @GetMapping("/situation")
    public ApiResponse<Map<String, Object>> situation(@RequestParam(required = false) Long budgetId) {
        perm.exiger("BUDGET_EXECUTION_CONSULTER");
        return ApiResponse.ok(service.situation(ctx.entiteId(), ctx.exerciceBudgetaireId(), budgetId));
    }

    @GetMapping("/situation/export")
    public ResponseEntity<byte[]> situationExport(@RequestParam(defaultValue = "pdf") String format, @RequestParam(required = false) Long budgetId) {
        perm.exiger("BUDGET_EXECUTION_CONSULTER");
        Map<String, Object> s = service.situation(ctx.entiteId(), ctx.exerciceBudgetaireId(), budgetId);
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> rows = new ArrayList<>((List<Map<String, Object>>) s.get("lignes"));
        Map<String, Object> t = new LinkedHashMap<>();
        t.put("_total", true);
        t.put("libelle", "TOTAL");
        t.put("dotation", s.get("dotation"));
        t.put("montant_engage", s.get("engage"));
        t.put("montant_liquide", s.get("liquide"));
        t.put("montant_ordonnance", s.get("ordonnance"));
        t.put("montant_paye", s.get("paye"));
        t.put("credit_disponible", s.get("disponible"));
        t.put("taux_execution", s.get("tauxExecution"));
        rows.add(t);
        List<Colonne> cols = List.of(Colonne.texte("code", "Ligne", 1f), Colonne.texte("libelle", "Libellé", 3f), Colonne.montant("dotation", "Dotation"),
                Colonne.montant("montant_engage", "Engagé"), Colonne.montant("montant_liquide", "Liquidé"), Colonne.montant("montant_ordonnance", "Ordonnancé"),
                Colonne.montant("montant_paye", "Payé"), Colonne.montant("credit_disponible", "Disponible"), Colonne.montant("taux_execution", "Taux %"));
        if ("pdf".equalsIgnoreCase(format)) {
            return pdf.reponse(pdf.tableau("Situation d'exécution budgétaire", null, cols, rows, true), "execution_budgetaire");
        }
        List<Map<String, Object>> plats = new ArrayList<>();
        for (Map<String, Object> r : rows) {
            Map<String, Object> m = new LinkedHashMap<>();
            for (Colonne c : cols) {
                m.put(c.titre(), r.get(c.cle()));
            }
            plats.add(m);
        }
        return export.reponse(plats, format, "execution_budgetaire");
    }

    @PostMapping("/situation/photographier")
    public ApiResponse<Integer> photographier() {
        perm.exiger("EXECUTIONS_BUDGETAIRES", "CONSULTER");
        return ApiResponse.ok(service.photographier(ctx.entiteId(), ctx.exerciceBudgetaireId()), "Situation enregistrée");
    }
}
