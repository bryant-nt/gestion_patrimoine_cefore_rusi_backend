// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.InventaireCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.InventaireCaisseResponse;
import bi.cefore.rusi.tresorerie.service.InventaireCaisseService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de inventaires caisses : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/inventaires-caisses")
@Tag(name = "Trésorerie — Inventaires caisses")
public class InventaireCaisseController extends AbstractCrudController<InventaireCaisseRequest, InventaireCaisseResponse> {

    public InventaireCaisseController(InventaireCaisseService service) {
        super(service, "INVENTAIRES_CAISSES");
    }
}
