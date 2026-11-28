// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.journalisation.controller;

import bi.cefore.rusi.journalisation.dto.request.JournalApplicatifRequest;
import bi.cefore.rusi.journalisation.dto.response.JournalApplicatifResponse;
import bi.cefore.rusi.journalisation.service.JournalApplicatifService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de journaux applicatifs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/journalisation/journaux-applicatifs")
@Tag(name = "Journaux applicatifs — Journaux applicatifs")
public class JournalApplicatifController extends AbstractCrudController<JournalApplicatifRequest, JournalApplicatifResponse> {

    public JournalApplicatifController(JournalApplicatifService service) {
        super(service, "JOURNAUX_APPLICATIFS");
    }
}
