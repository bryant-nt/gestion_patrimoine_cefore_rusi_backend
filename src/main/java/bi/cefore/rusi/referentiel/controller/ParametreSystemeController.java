// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.ParametreSystemeRequest;
import bi.cefore.rusi.referentiel.dto.response.ParametreSystemeResponse;
import bi.cefore.rusi.referentiel.service.ParametreSystemeService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de paramètres système : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/parametres-systeme")
@Tag(name = "Référentiels — Paramètres système")
public class ParametreSystemeController extends AbstractCrudController<ParametreSystemeRequest, ParametreSystemeResponse> {

    public ParametreSystemeController(ParametreSystemeService service) {
        super(service, "PARAMETRES_SYSTEME");
    }
}
