// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.ReportANouveauRequest;
import bi.cefore.rusi.exercice.dto.response.ReportANouveauResponse;
import bi.cefore.rusi.exercice.service.ReportANouveauService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de reports à nouveau : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/exercice/reports-a-nouveau")
@Tag(name = "Exercices & périodes — Reports à nouveau")
public class ReportANouveauController extends AbstractCrudController<ReportANouveauRequest, ReportANouveauResponse> {

    public ReportANouveauController(ReportANouveauService service) {
        super(service, "REPORTS_A_NOUVEAU");
    }
}
