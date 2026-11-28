// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.controller;

import bi.cefore.rusi.ged.dto.request.DocumentLiaisonRequest;
import bi.cefore.rusi.ged.dto.response.DocumentLiaisonResponse;
import bi.cefore.rusi.ged.service.DocumentLiaisonService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de documents liaisons : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ged/documents-liaisons")
@Tag(name = "GED — Documents liaisons")
public class DocumentLiaisonController extends AbstractCrudController<DocumentLiaisonRequest, DocumentLiaisonResponse> {

    public DocumentLiaisonController(DocumentLiaisonService service) {
        super(service, "DOCUMENTS_LIAISONS");
    }
}
