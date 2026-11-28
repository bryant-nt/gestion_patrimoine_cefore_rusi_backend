// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.CorrespondanceCompteRubriqueRequest;
import bi.cefore.rusi.comptabilite.dto.response.CorrespondanceCompteRubriqueResponse;
import bi.cefore.rusi.comptabilite.service.CorrespondanceCompteRubriqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de correspondances comptes rubriques : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/correspondances-comptes-rubriques")
@Tag(name = "Comptabilité générale — Correspondances comptes rubriques")
public class CorrespondanceCompteRubriqueController extends AbstractCrudController<CorrespondanceCompteRubriqueRequest, CorrespondanceCompteRubriqueResponse> {

    public CorrespondanceCompteRubriqueController(CorrespondanceCompteRubriqueService service) {
        super(service, "CORRESPONDANCES_COMPTES_RUBRIQUES");
    }
}
