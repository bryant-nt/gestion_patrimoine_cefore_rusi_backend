package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.service.ClotureExerciceService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.dto.MotifRequest;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exercices, périodes et clôtures comptables (calendrier libre, à-nouveaux automatiques).
 */
@RestController
@RequestMapping("/api/v1/comptabilite/cloture")
@Tag(name = "Comptabilité générale — Clôtures")
public class ClotureExerciceController {

    private final ClotureExerciceService service;
    private final PermissionChecker perm;
    private final RequestContext ctx;

    public ClotureExerciceController(ClotureExerciceService service, PermissionChecker perm, RequestContext ctx) {
        this.service = service;
        this.perm = perm;
        this.ctx = ctx;
    }

    /**
     * Création d'un exercice comptable avec génération des périodes mensuelles.
     */
    public record NouvelExercice(String code, String libelle, LocalDate dateDebut, LocalDate dateFin, Long exerciceBudgetaireId) {
    }

    @PostMapping("/exercices")
    public ApiResponse<Long> creerExercice(@RequestBody NouvelExercice req) {
        perm.exiger("EXERCICES_COMPTABLES", "CREER");
        return ApiResponse.ok(service.creerExercice(ctx.entiteId(), req.code(), req.libelle(), req.dateDebut(), req.dateFin(), req.exerciceBudgetaireId()),
                "Exercice créé avec ses périodes mensuelles");
    }

    @PostMapping("/exercices/{id}/regenerer-periodes")
    public ApiResponse<Integer> regenererPeriodes(@PathVariable Long id) {
        perm.exiger("PERIODES_COMPTABLES", "CREER");
        int n = service.regenererPeriodes(id);
        return ApiResponse.ok(n, n + " périodes recréées");
    }

    @PostMapping("/exercices/{id}/generer-periodes")
    public ApiResponse<Integer> genererPeriodes(@PathVariable Long id, @RequestBody(required = false) NouvelExercice req) {
        perm.exiger("PERIODES_COMPTABLES", "CREER");
        int n = req == null || req.dateDebut() == null || req.dateFin() == null
                ? service.genererPeriodes(id)
                : service.genererPeriodes(id, req.dateDebut(), req.dateFin());
        return ApiResponse.ok(n, n + " périodes générées");
    }

    @GetMapping("/exercices/{id}/controle")
    public ApiResponse<Map<String, Object>> controle(@PathVariable Long id) {
        perm.exiger("COMPTABILITE_ETATS_CONSULTER");
        return ApiResponse.ok(service.controle(id));
    }

    @PostMapping("/exercices/{id}/cloturer")
    public ApiResponse<Map<String, Object>> cloturerExercice(@PathVariable Long id, @RequestBody(required = false) MotifRequest req) {
        perm.exiger("COMPTABILITE_CLOTURE_EXERCICE");
        return ApiResponse.ok(service.cloturerExercice(id, req == null ? null : req.motif()), "Exercice clôturé, à-nouveaux générés");
    }

    @PostMapping("/exercices/{id}/rouvrir")
    public ApiResponse<Void> rouvrirExercice(@PathVariable Long id, @RequestBody MotifRequest req) {
        perm.exiger("EXERCICES_COMPTABLES", "ROUVRIR");
        service.rouvrirExercice(id, req.motif());
        return ApiResponse.ok(null, "Exercice rouvert (à-nouveaux extournés)");
    }

    @PostMapping("/periodes/{id}/cloturer")
    public ApiResponse<Void> cloturerPeriode(@PathVariable Long id, @RequestBody(required = false) MotifRequest req) {
        perm.exiger("PERIODES_COMPTABLES", "CLOTURER");
        service.cloturerPeriode(id, req == null ? null : req.motif());
        return ApiResponse.ok(null, "Période clôturée");
    }

    @PostMapping("/periodes/{id}/rouvrir")
    public ApiResponse<Void> rouvrirPeriode(@PathVariable Long id, @RequestBody MotifRequest req) {
        perm.exiger("PERIODES_COMPTABLES", "ROUVRIR");
        service.rouvrirPeriode(id, req.motif());
        return ApiResponse.ok(null, "Période rouverte");
    }
}
