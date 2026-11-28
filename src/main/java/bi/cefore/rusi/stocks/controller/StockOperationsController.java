package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.response.ApiResponse;
import bi.cefore.rusi.stocks.service.StockOperationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Stocks : validation des mouvements, état valorisé, inventaires.
 */
@RestController
@RequestMapping("/api/v1/stocks/operations")
@Tag(name = "Stocks — Opérations")
public class StockOperationsController {

    private final StockOperationService service;
    private final PermissionChecker perm;

    public StockOperationsController(StockOperationService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @PostMapping("/mouvements/{id}/valider")
    public ApiResponse<Map<String, Object>> valider(@PathVariable Long id) {
        perm.exiger("MOUVEMENTS_STOCK", "VALIDER");
        return ApiResponse.ok(service.valider(id), "Mouvement de stock validé");
    }

    @GetMapping("/etat")
    public ApiResponse<Map<String, Object>> etat(@RequestParam(required = false) Long entrepotId) {
        perm.exiger("ARTICLES", "CONSULTER");
        return ApiResponse.ok(service.etat(entrepotId));
    }

    @GetMapping("/disponible")
    public ApiResponse<BigDecimal> disponible(@RequestParam Long articleId, @RequestParam Long entrepotId) {
        perm.exiger("ARTICLES", "CONSULTER");
        return ApiResponse.ok(service.quantite(articleId, entrepotId));
    }

    @PostMapping("/inventaires/{id}/preparer")
    public ApiResponse<Integer> preparer(@PathVariable Long id) {
        perm.exiger("INVENTAIRES_STOCK", "MODIFIER");
        return ApiResponse.ok(service.preparerInventaire(id), "Lignes d'inventaire générées");
    }

    @PostMapping("/inventaires/{id}/valider")
    public ApiResponse<Map<String, Object>> validerInventaire(@PathVariable Long id) {
        perm.exiger("INVENTAIRES_STOCK", "VALIDER");
        return ApiResponse.ok(service.validerInventaire(id), "Inventaire validé, écarts ajustés");
    }
}
