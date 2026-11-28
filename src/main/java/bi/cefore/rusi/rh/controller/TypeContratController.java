// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.TypeContratRequest;
import bi.cefore.rusi.rh.dto.response.TypeContratResponse;
import bi.cefore.rusi.rh.service.TypeContratService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de types contrats : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/types-contrats")
@Tag(name = "Ressources humaines — Types contrats")
public class TypeContratController extends AbstractCrudController<TypeContratRequest, TypeContratResponse> {

    public TypeContratController(TypeContratService service) {
        super(service, "TYPES_CONTRATS");
    }
}
