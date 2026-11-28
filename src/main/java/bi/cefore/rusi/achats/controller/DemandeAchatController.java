// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.DemandeAchatRequest;
import bi.cefore.rusi.achats.dto.response.DemandeAchatResponse;
import bi.cefore.rusi.achats.service.DemandeAchatService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de demandes achat : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/demandes-achat")
@Tag(name = "Achats & fournisseurs — Demandes achat")
public class DemandeAchatController extends AbstractCrudController<DemandeAchatRequest, DemandeAchatResponse> {

    public DemandeAchatController(DemandeAchatService service) {
        super(service, "DEMANDES_ACHAT");
    }
}
