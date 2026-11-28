// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.controller;

import bi.cefore.rusi.ged.dto.request.CategorieDocumentRequest;
import bi.cefore.rusi.ged.dto.response.CategorieDocumentResponse;
import bi.cefore.rusi.ged.service.CategorieDocumentService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de catégories documents : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ged/categories-documents")
@Tag(name = "GED — Catégories documents")
public class CategorieDocumentController extends AbstractCrudController<CategorieDocumentRequest, CategorieDocumentResponse> {

    public CategorieDocumentController(CategorieDocumentService service) {
        super(service, "CATEGORIES_DOCUMENTS");
    }
}
