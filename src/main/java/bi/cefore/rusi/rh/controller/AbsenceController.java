// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.AbsenceRequest;
import bi.cefore.rusi.rh.dto.response.AbsenceResponse;
import bi.cefore.rusi.rh.service.AbsenceService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de absences : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/absences")
@Tag(name = "Ressources humaines — Absences")
public class AbsenceController extends AbstractCrudController<AbsenceRequest, AbsenceResponse> {

    public AbsenceController(AbsenceService service) {
        super(service, "ABSENCES");
    }
}
