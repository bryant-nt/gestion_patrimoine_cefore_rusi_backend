package bi.cefore.rusi.workflow.controller;

import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.response.ApiResponse;
import bi.cefore.rusi.workflow.service.WorkflowEngineService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Circuits de validation : démarrage, décisions, tâches de l'utilisateur et historique.
 */
@RestController
@RequestMapping("/api/v1/workflow/operations")
@Tag(name = "Workflows — Moteur")
public class WorkflowOperationsController {

    private final WorkflowEngineService service;
    private final PermissionChecker perm;

    public WorkflowOperationsController(WorkflowEngineService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    /** Démarrage d'un circuit. */
    public record DemarrageRequest(String table, Long id, String commentaire) {
    }

    /** Décision sur l'étape courante. */
    public record DecisionRequest(String decision, String commentaire) {
    }

    @PostMapping("/demarrer")
    public ApiResponse<Map<String, Object>> demarrer(@RequestBody DemarrageRequest req) {
        perm.exigerAuthentification();
        return ApiResponse.ok(service.demarrer(req.table(), req.id(), req.commentaire()), "Circuit de validation démarré");
    }

    @PostMapping("/instances/{id}/traiter")
    public ApiResponse<Map<String, Object>> traiter(@PathVariable Long id, @RequestBody DecisionRequest req) {
        perm.exiger("WORKFLOW_INSTANCES", "TRAITER");
        return ApiResponse.ok(service.traiter(id, req.decision(), req.commentaire()), "Décision enregistrée");
    }

    @GetMapping("/mes-taches")
    public ApiResponse<List<Map<String, Object>>> mesTaches() {
        perm.exigerAuthentification();
        return ApiResponse.ok(service.mesTaches());
    }

    @GetMapping("/historique")
    public ApiResponse<Map<String, Object>> historique(@RequestParam String table, @RequestParam Long id) {
        perm.exigerAuthentification();
        return ApiResponse.ok(service.historique(table, id));
    }
}
