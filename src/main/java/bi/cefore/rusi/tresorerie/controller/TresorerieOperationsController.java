package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.dto.MotifRequest;
import bi.cefore.rusi.shared.response.ApiResponse;
import bi.cefore.rusi.tresorerie.service.RapprochementOperationService;
import bi.cefore.rusi.tresorerie.service.TresorerieOperationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * Opérations de trésorerie : ordres, paiements, encaissements, virements, caisses, rapprochements et position.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/operations")
@Tag(name = "Trésorerie — Opérations")
public class TresorerieOperationsController {

    private final TresorerieOperationService service;
    private final RapprochementOperationService rapprochement;
    private final PermissionChecker perm;

    public TresorerieOperationsController(TresorerieOperationService service, RapprochementOperationService rapprochement, PermissionChecker perm) {
        this.service = service;
        this.rapprochement = rapprochement;
        this.perm = perm;
    }

    /** Montant + observation (ouverture / fermeture de caisse). */
    public record CaisseRequest(BigDecimal montant, String observations) {
    }

    /** Rapprochement manuel d'une ligne de relevé. */
    public record RapprochementManuelRequest(Long releveLigneId, Long operationBancaireId, String motifEcart) {
    }

    @GetMapping("/position")
    public ApiResponse<Map<String, Object>> position() {
        perm.exiger("MOUVEMENTS_TRESORERIE", "CONSULTER");
        return ApiResponse.ok(service.position());
    }

    @PostMapping("/ordres/{id}/autoriser")
    public ApiResponse<Void> autoriser(@PathVariable Long id) {
        perm.exiger("ORDRES_PAIEMENT", "AUTORISER");
        service.autoriserOrdre(id);
        return ApiResponse.ok(null, "Ordre de paiement autorisé");
    }

    @PostMapping("/ordres/{id}/rejeter")
    public ApiResponse<Void> rejeter(@PathVariable Long id, @RequestBody MotifRequest req) {
        perm.exiger("ORDRES_PAIEMENT", "REJETER");
        service.rejeterOrdre(id, req.motif());
        return ApiResponse.ok(null, "Ordre de paiement rejeté");
    }

    @PostMapping("/ordres/{id}/executer")
    public ApiResponse<Map<String, Object>> executer(@PathVariable Long id, @RequestBody TresorerieOperationService.ExecutionPaiementRequest req) {
        perm.exiger("PAIEMENTS", "EXECUTER");
        return ApiResponse.ok(service.executerOrdre(id, req), "Paiement exécuté et comptabilisé");
    }

    @PostMapping("/paiements/{id}/confirmer")
    public ApiResponse<Void> confirmer(@PathVariable Long id, @RequestParam(required = false) String referenceBancaire) {
        perm.exiger("PAIEMENTS", "CONFIRMER");
        service.confirmerPaiement(id, referenceBancaire);
        return ApiResponse.ok(null, "Paiement confirmé");
    }

    @PostMapping("/paiements/{id}/annuler")
    public ApiResponse<Void> annuler(@PathVariable Long id, @RequestBody MotifRequest req) {
        perm.exiger("PAIEMENTS", "ANNULER");
        service.annulerPaiement(id, req.motif());
        return ApiResponse.ok(null, "Paiement annulé (écriture extournée)");
    }

    @PostMapping("/mouvements")
    public ApiResponse<Map<String, Object>> operation(@RequestBody TresorerieOperationService.OperationRequest req) {
        perm.exiger("MOUVEMENTS_TRESORERIE", "CREER");
        return ApiResponse.ok(service.operation(req), "Opération enregistrée et comptabilisée");
    }

    @PostMapping("/caisses/{caisseId}/ouvrir")
    public ApiResponse<Long> ouvrirCaisse(@PathVariable Long caisseId, @RequestBody(required = false) CaisseRequest req) {
        perm.exiger("OUVERTURES_CAISSES", "OUVRIR");
        return ApiResponse.ok(service.ouvrirCaisse(caisseId, req == null ? null : req.montant(), req == null ? null : req.observations()), "Caisse ouverte");
    }

    @PostMapping("/ouvertures/{ouvertureId}/fermer")
    public ApiResponse<Map<String, Object>> fermerCaisse(@PathVariable Long ouvertureId, @RequestBody CaisseRequest req) {
        perm.exiger("FERMETURES_CAISSES", "FERMER");
        return ApiResponse.ok(service.fermerCaisse(ouvertureId, req.montant(), req.observations()), "Caisse fermée");
    }

    @PostMapping(value = "/releves/importer", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<Map<String, Object>> importerReleve(@RequestParam Long compteBancaireId, @RequestParam("fichier") MultipartFile fichier,
                                                           @RequestParam(required = false) BigDecimal soldeInitial) throws IOException {
        perm.exiger("RELEVES_BANCAIRES", "IMPORTER");
        return ApiResponse.ok(rapprochement.importerReleve(compteBancaireId, fichier.getInputStream(), fichier.getOriginalFilename(), soldeInitial),
                "Relevé importé");
    }

    @PostMapping("/releves/{releveId}/rapprocher")
    public ApiResponse<Map<String, Object>> rapprocherAuto(@PathVariable Long releveId) {
        perm.exiger("RAPPROCHEMENTS_BANCAIRES", "RAPPROCHER");
        return ApiResponse.ok(rapprochement.rapprocherAutomatiquement(releveId), "Rapprochement automatique effectué");
    }

    @PostMapping("/rapprochements/{id}/manuel")
    public ApiResponse<Map<String, Object>> rapprocherManuel(@PathVariable Long id, @RequestBody RapprochementManuelRequest req) {
        perm.exiger("RAPPROCHEMENTS_BANCAIRES", "RAPPROCHER");
        return ApiResponse.ok(rapprochement.rapprocherManuellement(id, req.releveLigneId(), req.operationBancaireId(), req.motifEcart()));
    }

    @GetMapping("/rapprochements/{id}")
    public ApiResponse<Map<String, Object>> etat(@PathVariable Long id) {
        perm.exiger("RAPPROCHEMENTS_BANCAIRES", "CONSULTER");
        return ApiResponse.ok(rapprochement.etat(id));
    }

    @PostMapping("/rapprochements/{id}/valider")
    public ApiResponse<Map<String, Object>> valider(@PathVariable Long id) {
        perm.exiger("RAPPROCHEMENTS_BANCAIRES", "VALIDER");
        return ApiResponse.ok(rapprochement.valider(id), "Rapprochement validé");
    }
}
