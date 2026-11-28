// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.PrimePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.PrimePersonnelResponse;
import bi.cefore.rusi.paie.service.PrimePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de primes personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/primes-personnel")
@Tag(name = "Paie — Primes personnel")
public class PrimePersonnelController extends AbstractCrudController<PrimePersonnelRequest, PrimePersonnelResponse> {

    public PrimePersonnelController(PrimePersonnelService service) {
        super(service, "PRIMES_PERSONNEL");
    }
}
