// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.ContratTravailRequest;
import bi.cefore.rusi.rh.dto.response.ContratTravailResponse;
import bi.cefore.rusi.rh.service.ContratTravailService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de contrats travail : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/contrats-travail")
@Tag(name = "Ressources humaines — Contrats travail")
public class ContratTravailController extends AbstractCrudController<ContratTravailRequest, ContratTravailResponse> {

    public ContratTravailController(ContratTravailService service) {
        super(service, "CONTRATS_TRAVAIL");
    }
}
