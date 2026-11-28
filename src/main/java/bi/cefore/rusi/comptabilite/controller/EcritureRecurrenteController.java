// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.EcritureRecurrenteRequest;
import bi.cefore.rusi.comptabilite.dto.response.EcritureRecurrenteResponse;
import bi.cefore.rusi.comptabilite.service.EcritureRecurrenteService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de écritures récurrentes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/ecritures-recurrentes")
@Tag(name = "Comptabilité générale — Écritures récurrentes")
public class EcritureRecurrenteController extends AbstractCrudController<EcritureRecurrenteRequest, EcritureRecurrenteResponse> {

    public EcritureRecurrenteController(EcritureRecurrenteService service) {
        super(service, "ECRITURES_RECURRENTES");
    }
}
