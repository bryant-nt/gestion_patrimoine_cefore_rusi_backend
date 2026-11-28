// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.CalendrierTravailRequest;
import bi.cefore.rusi.rh.dto.response.CalendrierTravailResponse;
import bi.cefore.rusi.rh.service.CalendrierTravailService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de calendriers travail : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/calendriers-travail")
@Tag(name = "Ressources humaines — Calendriers travail")
public class CalendrierTravailController extends AbstractCrudController<CalendrierTravailRequest, CalendrierTravailResponse> {

    public CalendrierTravailController(CalendrierTravailService service) {
        super(service, "CALENDRIERS_TRAVAIL");
    }
}
