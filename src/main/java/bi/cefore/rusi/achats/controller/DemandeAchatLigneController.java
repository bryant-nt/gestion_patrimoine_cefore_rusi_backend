// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.DemandeAchatLigneRequest;
import bi.cefore.rusi.achats.dto.response.DemandeAchatLigneResponse;
import bi.cefore.rusi.achats.service.DemandeAchatLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de demandes achat lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/demandes-achat-lignes")
@Tag(name = "Achats & fournisseurs — Demandes achat lignes")
public class DemandeAchatLigneController extends AbstractCrudController<DemandeAchatLigneRequest, DemandeAchatLigneResponse> {

    public DemandeAchatLigneController(DemandeAchatLigneService service) {
        super(service, "DEMANDES_ACHAT_LIGNES");
    }
}
