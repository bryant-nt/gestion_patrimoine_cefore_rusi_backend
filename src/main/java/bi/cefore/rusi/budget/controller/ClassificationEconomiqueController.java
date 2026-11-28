// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.ClassificationEconomiqueRequest;
import bi.cefore.rusi.budget.dto.response.ClassificationEconomiqueResponse;
import bi.cefore.rusi.budget.service.ClassificationEconomiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de classifications économiques : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/classifications-economiques")
@Tag(name = "Budget & PTBA — Classifications économiques")
public class ClassificationEconomiqueController extends AbstractCrudController<ClassificationEconomiqueRequest, ClassificationEconomiqueResponse> {

    public ClassificationEconomiqueController(ClassificationEconomiqueService service) {
        super(service, "CLASSIFICATIONS_ECONOMIQUES");
    }
}
