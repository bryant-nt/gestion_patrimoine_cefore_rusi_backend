// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.controller;

import bi.cefore.rusi.patrimoine.dto.request.DocumentImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.DocumentImmobilisationResponse;
import bi.cefore.rusi.patrimoine.service.DocumentImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de documents immobilisations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/patrimoine/documents-immobilisations")
@Tag(name = "Immobilisations — Documents immobilisations")
public class DocumentImmobilisationController extends AbstractCrudController<DocumentImmobilisationRequest, DocumentImmobilisationResponse> {

    public DocumentImmobilisationController(DocumentImmobilisationService service) {
        super(service, "DOCUMENTS_IMMOBILISATIONS");
    }
}
