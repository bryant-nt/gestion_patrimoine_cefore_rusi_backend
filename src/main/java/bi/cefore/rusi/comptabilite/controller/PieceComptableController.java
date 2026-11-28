// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.PieceComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.PieceComptableResponse;
import bi.cefore.rusi.comptabilite.service.PieceComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de pièces comptables : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/pieces-comptables")
@Tag(name = "Comptabilité générale — Pièces comptables")
public class PieceComptableController extends AbstractCrudController<PieceComptableRequest, PieceComptableResponse> {

    public PieceComptableController(PieceComptableService service) {
        super(service, "PIECES_COMPTABLES");
    }
}
