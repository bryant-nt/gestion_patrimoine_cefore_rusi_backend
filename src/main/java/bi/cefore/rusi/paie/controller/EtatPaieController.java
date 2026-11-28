// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.EtatPaieRequest;
import bi.cefore.rusi.paie.dto.response.EtatPaieResponse;
import bi.cefore.rusi.paie.service.EtatPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de états paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/etats-paie")
@Tag(name = "Paie — États paie")
public class EtatPaieController extends AbstractCrudController<EtatPaieRequest, EtatPaieResponse> {

    public EtatPaieController(EtatPaieService service) {
        super(service, "ETATS_PAIE");
    }
}
