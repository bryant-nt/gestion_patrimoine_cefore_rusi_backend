// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.controller;

import bi.cefore.rusi.declaration.dto.request.OrganismeDeclaratifRequest;
import bi.cefore.rusi.declaration.dto.response.OrganismeDeclaratifResponse;
import bi.cefore.rusi.declaration.service.OrganismeDeclaratifService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de organismes declaratifs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/declaration/organismes-declaratifs")
@Tag(name = "Déclarations — Organismes declaratifs")
public class OrganismeDeclaratifController extends AbstractCrudController<OrganismeDeclaratifRequest, OrganismeDeclaratifResponse> {

    public OrganismeDeclaratifController(OrganismeDeclaratifService service) {
        super(service, "ORGANISMES_DECLARATIFS");
    }
}
