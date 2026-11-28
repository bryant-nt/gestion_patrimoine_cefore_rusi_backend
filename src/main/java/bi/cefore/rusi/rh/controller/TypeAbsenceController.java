// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.TypeAbsenceRequest;
import bi.cefore.rusi.rh.dto.response.TypeAbsenceResponse;
import bi.cefore.rusi.rh.service.TypeAbsenceService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de types absences : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/types-absences")
@Tag(name = "Ressources humaines — Types absences")
public class TypeAbsenceController extends AbstractCrudController<TypeAbsenceRequest, TypeAbsenceResponse> {

    public TypeAbsenceController(TypeAbsenceService service) {
        super(service, "TYPES_ABSENCES");
    }
}
