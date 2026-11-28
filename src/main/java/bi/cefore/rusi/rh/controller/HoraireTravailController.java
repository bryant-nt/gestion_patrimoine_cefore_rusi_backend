// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.HoraireTravailRequest;
import bi.cefore.rusi.rh.dto.response.HoraireTravailResponse;
import bi.cefore.rusi.rh.service.HoraireTravailService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de horaires travail : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/horaires-travail")
@Tag(name = "Ressources humaines — Horaires travail")
public class HoraireTravailController extends AbstractCrudController<HoraireTravailRequest, HoraireTravailResponse> {

    public HoraireTravailController(HoraireTravailService service) {
        super(service, "HORAIRES_TRAVAIL");
    }
}
