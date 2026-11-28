// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.PieceComptableLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.PieceComptableLigneResponse;
import bi.cefore.rusi.comptabilite.service.PieceComptableLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de pièces comptables lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/pieces-comptables-lignes")
@Tag(name = "Comptabilité générale — Pièces comptables lignes")
public class PieceComptableLigneController extends AbstractCrudController<PieceComptableLigneRequest, PieceComptableLigneResponse> {

    public PieceComptableLigneController(PieceComptableLigneService service) {
        super(service, "PIECES_COMPTABLES_LIGNES");
    }
}
