package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.ExtourneRequest;
import bi.cefore.rusi.comptabilite.dto.request.ModeleApplicationRequest;
import bi.cefore.rusi.comptabilite.dto.request.SaisiePieceRequest;
import bi.cefore.rusi.comptabilite.dto.response.PieceDetailResponse;
import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService;
import bi.cefore.rusi.comptabilite.service.ModeleEcritureOperationService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.dto.IdsRequest;
import bi.cefore.rusi.shared.dto.MotifRequest;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Saisie comptable par journal (multi-lignes) et circuit de la pièce : soumission, contrôle,
 * approbation, rejet, comptabilisation, extourne, duplication, modèles.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/saisie")
@Tag(name = "Comptabilité générale — Saisie des pièces")
public class SaisieComptableController {

    private static final String R = "PIECES_COMPTABLES";
    private final ComptabilisationService service;
    private final ModeleEcritureOperationService modeles;
    private final PermissionChecker perm;

    public SaisieComptableController(ComptabilisationService service, ModeleEcritureOperationService modeles, PermissionChecker perm) {
        this.service = service;
        this.modeles = modeles;
        this.perm = perm;
    }

    @PostMapping
    public ApiResponse<PieceDetailResponse> enregistrer(@Valid @RequestBody SaisiePieceRequest req) {
        perm.exiger(R, req.id() == null ? "CREER" : "MODIFIER");
        PieceComptable p = service.enregistrer(req);
        return ApiResponse.ok(service.detail(p.getId()), "Pièce enregistrée en brouillon");
    }

    @GetMapping("/{id}")
    public ApiResponse<PieceDetailResponse> detail(@PathVariable Long id) {
        perm.exiger(R, "CONSULTER");
        return ApiResponse.ok(service.detail(id));
    }

    @PostMapping("/{id}/soumettre")
    public ApiResponse<PieceDetailResponse> soumettre(@PathVariable Long id) {
        perm.exiger(R, "SOUMETTRE");
        service.soumettre(id);
        return ApiResponse.ok(service.detail(id), "Pièce soumise au contrôle");
    }

    @PostMapping("/{id}/controler")
    public ApiResponse<PieceDetailResponse> controler(@PathVariable Long id) {
        perm.exiger(R, "CONTROLER");
        service.controler(id);
        return ApiResponse.ok(service.detail(id), "Pièce contrôlée");
    }

    @PostMapping("/{id}/approuver")
    public ApiResponse<PieceDetailResponse> approuver(@PathVariable Long id) {
        perm.exiger(R, "APPROUVER");
        service.approuver(id);
        return ApiResponse.ok(service.detail(id), "Pièce approuvée");
    }

    @PostMapping("/{id}/rejeter")
    public ApiResponse<PieceDetailResponse> rejeter(@PathVariable Long id, @RequestBody MotifRequest req) {
        perm.exiger(R, "REJETER");
        service.rejeter(id, req.motif());
        return ApiResponse.ok(service.detail(id), "Pièce rejetée");
    }

    @PostMapping("/{id}/comptabiliser")
    public ApiResponse<PieceDetailResponse> comptabiliser(@PathVariable Long id) {
        perm.exiger(R, "COMPTABILISER");
        PieceComptable p = service.comptabiliser(id);
        return ApiResponse.ok(service.detail(id), "Pièce comptabilisée sous le n° " + p.getNumeroPiece());
    }

    @PostMapping("/comptabiliser-lot")
    public ApiResponse<List<Map<String, Object>>> comptabiliserLot(@RequestBody IdsRequest req) {
        perm.exiger(R, "COMPTABILISER");
        return ApiResponse.ok(service.comptabiliserLot(req.ids()), "Pièces comptabilisées");
    }

    @PostMapping("/{id}/extourner")
    public ApiResponse<PieceDetailResponse> extourner(@PathVariable Long id, @RequestBody ExtourneRequest req) {
        perm.exiger(R, "EXTOURNER");
        PieceComptable x = service.extourner(id, req.dateExtourne(), req.motif());
        return ApiResponse.ok(service.detail(x.getId()), "Extourne comptabilisée sous le n° " + x.getNumeroPiece());
    }

    @PostMapping("/{id}/dupliquer")
    public ApiResponse<PieceDetailResponse> dupliquer(@PathVariable Long id) {
        perm.exiger(R, "CREER");
        PieceComptable p = service.dupliquer(id);
        return ApiResponse.ok(service.detail(p.getId()), "Pièce dupliquée en brouillon");
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> supprimer(@PathVariable Long id) {
        perm.exiger(R, "SUPPRIMER");
        service.supprimerBrouillon(id);
        return ApiResponse.ok(null, "Brouillon supprimé");
    }

    @PostMapping("/modeles/{modeleId}/appliquer")
    public ApiResponse<SaisiePieceRequest> appliquerModele(@PathVariable Long modeleId, @RequestBody ModeleApplicationRequest req) {
        perm.exiger(R, "CREER");
        return ApiResponse.ok(modeles.appliquer(modeleId, req.montant(), req.datePiece(), req.libelle(), req.tiersId()));
    }

    @PostMapping("/recurrentes/executer")
    public ApiResponse<Integer> executerRecurrentes() {
        perm.exiger("ECRITURES_RECURRENTES", "CREER");
        return ApiResponse.ok(modeles.executerEcheances(LocalDate.now()), "Écritures récurrentes générées");
    }
}
