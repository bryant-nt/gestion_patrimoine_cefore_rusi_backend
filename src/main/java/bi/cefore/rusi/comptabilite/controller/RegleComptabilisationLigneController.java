// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.RegleComptabilisationLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.RegleComptabilisationLigneResponse;
import bi.cefore.rusi.comptabilite.service.RegleComptabilisationLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de règles comptabilisation lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/regles-comptabilisation-lignes")
@Tag(name = "Comptabilité générale — Règles comptabilisation lignes")
public class RegleComptabilisationLigneController extends AbstractCrudController<RegleComptabilisationLigneRequest, RegleComptabilisationLigneResponse> {

    public RegleComptabilisationLigneController(RegleComptabilisationLigneService service) {
        super(service, "REGLES_COMPTABILISATION_LIGNES");
    }
}
