package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.service.RhOperationService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.dto.MotifRequest;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Ressources humaines : congés, prêts, fiche employé et effectifs.
 */
@RestController
@RequestMapping("/api/v1/rh/operations")
@Tag(name = "Ressources humaines — Opérations")
public class RhOperationsController {

    private final RhOperationService service;
    private final PermissionChecker perm;

    public RhOperationsController(RhOperationService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @PostMapping("/conges/initialiser")
    public ApiResponse<Integer> initialiser(@RequestParam int annee) {
        perm.exiger("CONGES", "CREER");
        return ApiResponse.ok(service.initialiserSoldesConges(annee), "Soldes de congés initialisés");
    }

    @PostMapping("/demandes-conges/{id}/soumettre")
    public ApiResponse<Map<String, Object>> soumettre(@PathVariable Long id) {
        perm.exiger("DEMANDES_CONGES", "SOUMETTRE");
        return ApiResponse.ok(service.soumettreConge(id), "Demande soumise");
    }

    @PostMapping("/demandes-conges/{id}/approuver")
    public ApiResponse<Void> approuver(@PathVariable Long id) {
        perm.exiger("DEMANDES_CONGES", "APPROUVER");
        service.approuverConge(id);
        return ApiResponse.ok(null, "Congé approuvé");
    }

    @PostMapping("/demandes-conges/{id}/rejeter")
    public ApiResponse<Void> rejeter(@PathVariable Long id, @RequestBody MotifRequest req) {
        perm.exiger("DEMANDES_CONGES", "REJETER");
        service.rejeterConge(id, req.motif());
        return ApiResponse.ok(null, "Congé refusé");
    }

    @GetMapping("/employes/{id}/solde-conges")
    public ApiResponse<BigDecimal> solde(@PathVariable Long id, @RequestParam int annee) {
        perm.exiger("CONGES", "CONSULTER");
        return ApiResponse.ok(service.solde(id, annee));
    }

    @PostMapping("/prets/{id}/accorder")
    public ApiResponse<Map<String, Object>> accorder(@PathVariable Long id, @RequestParam(required = false) BigDecimal montant,
                                                     @RequestParam(required = false) LocalDate premiereEcheance) {
        perm.exiger("PRETS_PERSONNEL", "MODIFIER");
        return ApiResponse.ok(service.accorderPret(id, montant, premiereEcheance), "Prêt accordé, échéancier généré");
    }

    @GetMapping("/employes/{id}/fiche")
    public ApiResponse<Map<String, Object>> fiche(@PathVariable Long id) {
        perm.exiger("EMPLOYES", "CONSULTER");
        return ApiResponse.ok(service.ficheEmploye(id));
    }

    @GetMapping("/effectifs")
    public ApiResponse<Map<String, Object>> effectifs() {
        perm.exiger("EMPLOYES", "CONSULTER");
        return ApiResponse.ok(service.effectifs());
    }
}
