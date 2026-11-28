// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.JournalComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.JournalComptableResponse;
import bi.cefore.rusi.comptabilite.service.JournalComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de journaux comptables : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/journaux-comptables")
@Tag(name = "Comptabilité générale — Journaux comptables")
public class JournalComptableController extends AbstractCrudController<JournalComptableRequest, JournalComptableResponse> {

    public JournalComptableController(JournalComptableService service) {
        super(service, "JOURNAUX_COMPTABLES");
    }
}
