// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.BulletinPaieRequest;
import bi.cefore.rusi.paie.dto.response.BulletinPaieResponse;
import bi.cefore.rusi.paie.service.BulletinPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de bulletins paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/bulletins-paie")
@Tag(name = "Paie — Bulletins paie")
public class BulletinPaieController extends AbstractCrudController<BulletinPaieRequest, BulletinPaieResponse> {

    public BulletinPaieController(BulletinPaieService service) {
        super(service, "BULLETINS_PAIE");
    }
}
