// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.ContratFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.ContratFournisseurResponse;
import bi.cefore.rusi.achats.service.ContratFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de contrats fournisseurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/contrats-fournisseurs")
@Tag(name = "Achats & fournisseurs — Contrats fournisseurs")
public class ContratFournisseurController extends AbstractCrudController<ContratFournisseurRequest, ContratFournisseurResponse> {

    public ContratFournisseurController(ContratFournisseurService service) {
        super(service, "CONTRATS_FOURNISSEURS");
    }
}
