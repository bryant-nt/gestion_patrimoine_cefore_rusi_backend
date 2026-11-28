// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.RegleComptabilisationRequest;
import bi.cefore.rusi.comptabilite.dto.response.RegleComptabilisationResponse;
import bi.cefore.rusi.comptabilite.service.RegleComptabilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de règles comptabilisation : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/regles-comptabilisation")
@Tag(name = "Comptabilité générale — Règles comptabilisation")
public class RegleComptabilisationController extends AbstractCrudController<RegleComptabilisationRequest, RegleComptabilisationResponse> {

    public RegleComptabilisationController(RegleComptabilisationService service) {
        super(service, "REGLES_COMPTABILISATION");
    }
}
