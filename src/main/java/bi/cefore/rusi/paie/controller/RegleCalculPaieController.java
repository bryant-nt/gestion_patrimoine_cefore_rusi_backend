// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.RegleCalculPaieRequest;
import bi.cefore.rusi.paie.dto.response.RegleCalculPaieResponse;
import bi.cefore.rusi.paie.service.RegleCalculPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de règles calcul paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/regles-calcul-paie")
@Tag(name = "Paie — Règles calcul paie")
public class RegleCalculPaieController extends AbstractCrudController<RegleCalculPaieRequest, RegleCalculPaieResponse> {

    public RegleCalculPaieController(RegleCalculPaieService service) {
        super(service, "REGLES_CALCUL_PAIE");
    }
}
