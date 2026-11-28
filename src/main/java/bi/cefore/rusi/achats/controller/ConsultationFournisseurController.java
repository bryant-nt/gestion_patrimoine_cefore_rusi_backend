// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.ConsultationFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.ConsultationFournisseurResponse;
import bi.cefore.rusi.achats.service.ConsultationFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de consultations fournisseurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/consultations-fournisseurs")
@Tag(name = "Achats & fournisseurs — Consultations fournisseurs")
public class ConsultationFournisseurController extends AbstractCrudController<ConsultationFournisseurRequest, ConsultationFournisseurResponse> {

    public ConsultationFournisseurController(ConsultationFournisseurService service) {
        super(service, "CONSULTATIONS_FOURNISSEURS");
    }
}
