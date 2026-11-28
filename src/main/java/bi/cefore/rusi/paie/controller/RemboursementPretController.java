// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.RemboursementPretRequest;
import bi.cefore.rusi.paie.dto.response.RemboursementPretResponse;
import bi.cefore.rusi.paie.service.RemboursementPretService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de remboursements prêts : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/remboursements-prets")
@Tag(name = "Paie — Remboursements prêts")
public class RemboursementPretController extends AbstractCrudController<RemboursementPretRequest, RemboursementPretResponse> {

    public RemboursementPretController(RemboursementPretService service) {
        super(service, "REMBOURSEMENTS_PRETS");
    }
}
