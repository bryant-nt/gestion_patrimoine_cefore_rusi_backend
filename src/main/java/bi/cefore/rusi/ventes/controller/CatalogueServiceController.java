// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.CatalogueServiceRequest;
import bi.cefore.rusi.ventes.dto.response.CatalogueServiceResponse;
import bi.cefore.rusi.ventes.service.CatalogueServiceService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de catalogues services : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/catalogues-services")
@Tag(name = "Ventes & recettes — Catalogues services")
public class CatalogueServiceController extends AbstractCrudController<CatalogueServiceRequest, CatalogueServiceResponse> {

    public CatalogueServiceController(CatalogueServiceService service) {
        super(service, "CATALOGUES_SERVICES");
    }
}
