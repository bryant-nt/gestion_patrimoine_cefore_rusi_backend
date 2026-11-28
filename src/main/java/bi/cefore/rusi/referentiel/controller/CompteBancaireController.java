// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.CompteBancaireRequest;
import bi.cefore.rusi.referentiel.dto.response.CompteBancaireResponse;
import bi.cefore.rusi.referentiel.service.CompteBancaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de comptes bancaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/comptes-bancaires")
@Tag(name = "Référentiels — Comptes bancaires")
public class CompteBancaireController extends AbstractCrudController<CompteBancaireRequest, CompteBancaireResponse> {

    public CompteBancaireController(CompteBancaireService service) {
        super(service, "COMPTES_BANCAIRES");
    }
}
