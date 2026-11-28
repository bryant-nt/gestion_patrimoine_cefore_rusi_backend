// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.AttributionResponsabiliteRequest;
import bi.cefore.rusi.organisation.dto.response.AttributionResponsabiliteResponse;
import bi.cefore.rusi.organisation.service.AttributionResponsabiliteService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de attributions responsabilités : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/attributions-responsabilites")
@Tag(name = "Organisation & sécurité — Attributions responsabilités")
public class AttributionResponsabiliteController extends AbstractCrudController<AttributionResponsabiliteRequest, AttributionResponsabiliteResponse> {

    public AttributionResponsabiliteController(AttributionResponsabiliteService service) {
        super(service, "ATTRIBUTIONS_RESPONSABILITES");
    }
}
