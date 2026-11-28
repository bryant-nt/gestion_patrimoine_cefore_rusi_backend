// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.PaiementSalaireRequest;
import bi.cefore.rusi.paie.dto.response.PaiementSalaireResponse;
import bi.cefore.rusi.paie.service.PaiementSalaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de paiements salaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/paiements-salaires")
@Tag(name = "Paie — Paiements salaires")
public class PaiementSalaireController extends AbstractCrudController<PaiementSalaireRequest, PaiementSalaireResponse> {

    public PaiementSalaireController(PaiementSalaireService service) {
        super(service, "PAIEMENTS_SALAIRES");
    }
}
