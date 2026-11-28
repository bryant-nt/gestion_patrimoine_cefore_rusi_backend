// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.DocumentPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.DocumentPersonnelResponse;
import bi.cefore.rusi.rh.service.DocumentPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de documents personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/documents-personnel")
@Tag(name = "Ressources humaines — Documents personnel")
public class DocumentPersonnelController extends AbstractCrudController<DocumentPersonnelRequest, DocumentPersonnelResponse> {

    public DocumentPersonnelController(DocumentPersonnelService service) {
        super(service, "DOCUMENTS_PERSONNEL");
    }
}
