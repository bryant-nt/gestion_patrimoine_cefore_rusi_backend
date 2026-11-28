// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.controller;

import bi.cefore.rusi.notification.dto.request.RegleAlerteRequest;
import bi.cefore.rusi.notification.dto.response.RegleAlerteResponse;
import bi.cefore.rusi.notification.service.RegleAlerteService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de règles alertes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/notification/regles-alertes")
@Tag(name = "Alertes & notifications — Règles alertes")
public class RegleAlerteController extends AbstractCrudController<RegleAlerteRequest, RegleAlerteResponse> {

    public RegleAlerteController(RegleAlerteService service) {
        super(service, "REGLES_ALERTES");
    }
}
