package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.service.AchatOperationService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.dto.MotifRequest;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Cycle d'achat : demandes, commandes, réceptions, factures et règlements fournisseurs.
 */
@RestController
@RequestMapping("/api/v1/achats/operations")
@Tag(name = "Achats & fournisseurs — Opérations")
public class AchatOperationsController {

    private final AchatOperationService service;
    private final PermissionChecker perm;

    public AchatOperationsController(AchatOperationService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    /** Règlement d'une facture fournisseur. */
    public record ReglementRequest(Long compteBancaireId, Long caisseId, BigDecimal montant, LocalDate date) {
    }

    @PostMapping("/demandes/{id}/soumettre")
    public ApiResponse<Void> soumettre(@PathVariable Long id) {
        perm.exiger("DEMANDES_ACHAT", "SOUMETTRE");
        service.soumettreDemande(id);
        return ApiResponse.ok(null, "Demande soumise");
    }

    @PostMapping("/demandes/{id}/approuver")
    public ApiResponse<Void> approuver(@PathVariable Long id) {
        perm.exiger("DEMANDES_ACHAT", "APPROUVER");
        service.approuverDemande(id);
        return ApiResponse.ok(null, "Demande approuvée");
    }

    @PostMapping("/demandes/{id}/rejeter")
    public ApiResponse<Void> rejeter(@PathVariable Long id, @RequestBody MotifRequest req) {
        perm.exiger("DEMANDES_ACHAT", "REJETER");
        service.rejeterDemande(id, req.motif());
        return ApiResponse.ok(null, "Demande rejetée");
    }

    @PostMapping("/demandes/{id}/commander")
    public ApiResponse<Long> commander(@PathVariable Long id, @RequestParam Long fournisseurId, @RequestParam(required = false) LocalDate dateLivraison) {
        perm.exiger("COMMANDES_ACHAT", "CREER");
        return ApiResponse.ok(service.commandeDepuisDemande(id, fournisseurId, dateLivraison), "Bon de commande créé");
    }

    @PostMapping("/commandes/{id}/valider")
    public ApiResponse<Map<String, Object>> validerCommande(@PathVariable Long id) {
        perm.exiger("COMMANDES_ACHAT", "VALIDER");
        return ApiResponse.ok(service.validerCommande(id), "Commande validée, crédits engagés");
    }

    @PostMapping("/commandes/{id}/receptionner")
    public ApiResponse<Long> receptionner(@PathVariable Long id) {
        perm.exiger("RECEPTIONS", "CREER");
        return ApiResponse.ok(service.receptionDepuisCommande(id), "Bon de réception préparé");
    }

    @PostMapping("/receptions/{id}/valider")
    public ApiResponse<Map<String, Object>> validerReception(@PathVariable Long id, @RequestParam(required = false) Long entrepotId) {
        perm.exiger("RECEPTIONS", "VALIDER");
        return ApiResponse.ok(service.validerReception(id, entrepotId), "Réception validée");
    }

    @PostMapping("/factures/{id}/valider")
    public ApiResponse<Map<String, Object>> validerFacture(@PathVariable Long id) {
        perm.exiger("FACTURES_FOURNISSEURS", "VALIDER");
        return ApiResponse.ok(service.validerFacture(id), "Facture contrôlée et comptabilisée");
    }

    @PostMapping("/factures/{id}/regler")
    public ApiResponse<Map<String, Object>> regler(@PathVariable Long id, @RequestBody ReglementRequest req) {
        perm.exiger("PAIEMENTS", "EXECUTER");
        return ApiResponse.ok(service.reglerFacture(id, req.compteBancaireId(), req.caisseId(), req.montant(), req.date()), "Règlement enregistré");
    }
}
