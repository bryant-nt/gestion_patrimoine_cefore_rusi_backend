// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.controller;

import bi.cefore.rusi.audit.dto.request.ElementCorbeilleRequest;
import bi.cefore.rusi.audit.dto.response.ElementCorbeilleResponse;
import bi.cefore.rusi.audit.service.ElementCorbeilleService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de éléments corbeille : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/audit/elements-corbeille")
@Tag(name = "Audit & corbeille — Éléments corbeille")
public class ElementCorbeilleController extends AbstractCrudController<ElementCorbeilleRequest, ElementCorbeilleResponse> {

    public ElementCorbeilleController(ElementCorbeilleService service) {
        super(service, "ELEMENTS_CORBEILLE");
    }
}
