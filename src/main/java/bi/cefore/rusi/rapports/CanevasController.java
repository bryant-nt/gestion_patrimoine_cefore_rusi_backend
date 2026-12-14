package bi.cefore.rusi.rapports;

import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.response.ApiResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Canevas CEFORE-RUSI : liste des canevas disponibles et données à reporter dans le modèle Excel.
 */
@RestController
@RequestMapping("/api/v1/rapports/canevas")
public class CanevasController {

    private final CanevasService service;
    private final PermissionChecker perm;

    public CanevasController(CanevasService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @GetMapping
    public ApiResponse<List<CanevasService.Canevas>> catalogue() {
        perm.exigerAuthentification();
        return ApiResponse.ok(CanevasService.CATALOGUE);
    }

    @GetMapping("/{code}")
    public ApiResponse<Map<String, Object>> donnees(@PathVariable String code,
                                                    @RequestParam(required = false) Long exerciceId,
                                                    @RequestParam(required = false) LocalDate du,
                                                    @RequestParam(required = false) LocalDate au,
                                                    @RequestParam(required = false) Long journalId,
                                                    @RequestParam(required = false) String compteDebut,
                                                    @RequestParam(required = false) String compteFin,
                                                    @RequestParam(required = false) Long tiersId,
                                                    @RequestParam(required = false) Long caisseId,
                                                    @RequestParam(required = false) Long compteBancaireId,
                                                    @RequestParam(required = false) Long pieceId,
                                                    @RequestParam(required = false) Long immobilisationId,
                                                    @RequestParam(required = false) Long articleId,
                                                    @RequestParam(required = false) Long periodePaieId,
                                                    @RequestParam(required = false) Long ordreProductionId,
                                                    @RequestParam(required = false) Long bailleurId,
                                                    @RequestParam(required = false) Long factureId) {
        perm.exiger(CanevasService.canevas(code).permission());
        return ApiResponse.ok(service.donnees(code, new CanevasService.Parametres(exerciceId, du, au, journalId, compteDebut, compteFin, tiersId,
                caisseId, compteBancaireId, pieceId, immobilisationId, articleId, periodePaieId, ordreProductionId, bailleurId, factureId)));
    }
}
