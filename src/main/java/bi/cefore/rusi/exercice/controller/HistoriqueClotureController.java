// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.HistoriqueClotureRequest;
import bi.cefore.rusi.exercice.dto.response.HistoriqueClotureResponse;
import bi.cefore.rusi.exercice.service.HistoriqueClotureService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de historique clôtures : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/exercice/historique-clotures")
@Tag(name = "Exercices & périodes — Historique clôtures")
public class HistoriqueClotureController extends AbstractCrudController<HistoriqueClotureRequest, HistoriqueClotureResponse> {

    public HistoriqueClotureController(HistoriqueClotureService service) {
        super(service, "HISTORIQUE_CLOTURES");
    }
}
