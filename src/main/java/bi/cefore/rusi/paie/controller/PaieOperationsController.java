package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.service.BulletinPdfService;
import bi.cefore.rusi.paie.service.MoteurPaieService;
import bi.cefore.rusi.reporting.service.PdfReportService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Traitement de la paie : calcul, simulation, validation, comptabilisation, paiement et bulletins PDF.
 */
@RestController
@RequestMapping("/api/v1/paie/operations")
@Tag(name = "Paie — Traitements")
public class PaieOperationsController {

    private final MoteurPaieService moteur;
    private final BulletinPdfService bulletins;
    private final PdfReportService pdf;
    private final PermissionChecker perm;

    public PaieOperationsController(MoteurPaieService moteur, BulletinPdfService bulletins, PdfReportService pdf, PermissionChecker perm) {
        this.moteur = moteur;
        this.bulletins = bulletins;
        this.pdf = pdf;
        this.perm = perm;
    }

    /** Paramètres de paiement des salaires. */
    public record PaiementLotRequest(Long compteBancaireId, Long caisseId, LocalDate datePaiement) {
    }

    @PostMapping("/lots/{id}/calculer")
    public ApiResponse<Map<String, Object>> calculer(@PathVariable Long id) {
        perm.exiger("LOTS_PAIE", "CALCULER");
        return ApiResponse.ok(moteur.calculerLot(id), "Calcul de la paie terminé");
    }

    @GetMapping("/lots/{id}/recapitulatif")
    public ApiResponse<Map<String, Object>> recapitulatif(@PathVariable Long id) {
        perm.exiger("LOTS_PAIE", "CONSULTER");
        return ApiResponse.ok(moteur.recapitulatif(id));
    }

    @PostMapping("/lots/{id}/valider")
    public ApiResponse<Void> valider(@PathVariable Long id) {
        perm.exiger("LOTS_PAIE", "VALIDER");
        moteur.validerLot(id);
        return ApiResponse.ok(null, "Paie validée");
    }

    @PostMapping("/lots/{id}/comptabiliser")
    public ApiResponse<Map<String, Object>> comptabiliser(@PathVariable Long id) {
        perm.exiger("LOTS_PAIE", "COMPTABILISER");
        return ApiResponse.ok(moteur.comptabiliserLot(id), "Paie comptabilisée");
    }

    @PostMapping("/lots/{id}/payer")
    public ApiResponse<Map<String, Object>> payer(@PathVariable Long id, @RequestBody PaiementLotRequest req) {
        perm.exiger("LOTS_PAIE", "PAYER");
        return ApiResponse.ok(moteur.payerLot(id, req.compteBancaireId(), req.caisseId(), req.datePaiement()), "Salaires payés");
    }

    @GetMapping("/bulletins/{id}/pdf")
    public ResponseEntity<byte[]> bulletin(@PathVariable Long id) {
        perm.exiger("BULLETINS_PAIE", "IMPRIMER");
        return pdf.reponse(bulletins.generer(id), "bulletin_" + id);
    }
}
