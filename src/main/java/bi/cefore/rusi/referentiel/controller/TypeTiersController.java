package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.TypeTiersRequest;
import bi.cefore.rusi.referentiel.dto.response.TypeTiersResponse;
import bi.cefore.rusi.referentiel.service.TypeTiersService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de types de tiers : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/types-tiers")
@Tag(name = "Référentiels — Types de tiers")
public class TypeTiersController extends AbstractCrudController<TypeTiersRequest, TypeTiersResponse> {

    public TypeTiersController(TypeTiersService service) {
        super(service, "TYPES_TIERS");
    }
}

