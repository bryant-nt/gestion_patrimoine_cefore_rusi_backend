package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.service.ContexteExerciceService;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contexte de travail (entité, exercices) du sélecteur global.
 */
@RestController
@RequestMapping("/api/v1/contexte")
@Tag(name = "Exercices & périodes — Contexte")
public class ContexteController {

    private final ContexteExerciceService service;

    public ContexteController(ContexteExerciceService service) {
        this.service = service;
    }

    /** Choix mémorisé. */
    public record PreferenceRequest(Long entiteId, Long exerciceComptableId, Long exerciceBudgetaireId, String theme) {
    }

    @GetMapping
    public ApiResponse<Map<String, Object>> contexte() {
        return ApiResponse.ok(service.contexte());
    }

    @PutMapping("/preference")
    public ApiResponse<Void> preference(@RequestBody PreferenceRequest req) {
        service.memoriser(req.entiteId(), req.exerciceComptableId(), req.exerciceBudgetaireId(), req.theme());
        return ApiResponse.ok(null);
    }
}
