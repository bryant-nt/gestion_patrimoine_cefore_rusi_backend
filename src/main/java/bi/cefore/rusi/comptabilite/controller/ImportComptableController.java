package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.service.ImportComptableService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * Imports CSV : écritures (reprise Sage), plan comptable, soldes d'ouverture ; modèles de fichiers.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/import")
@Tag(name = "Comptabilité générale — Imports et reprise Sage")
public class ImportComptableController {

    private final ImportComptableService service;
    private final PermissionChecker perm;

    public ImportComptableController(ImportComptableService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @PostMapping(value = "/ecritures", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<Map<String, Object>> ecritures(@RequestParam("fichier") MultipartFile fichier,
                                                      @RequestParam(defaultValue = "false") boolean comptabiliser) throws IOException {
        perm.exiger("PIECES_COMPTABLES", "IMPORTER");
        verifier(fichier);
        return ApiResponse.ok(service.importerEcritures(fichier.getInputStream(), comptabiliser), "Import terminé");
    }

    @PostMapping(value = "/plan-comptable", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<Map<String, Object>> planComptable(@RequestParam("fichier") MultipartFile fichier) throws IOException {
        perm.exiger("COMPTES_COMPTABLES", "CREER");
        verifier(fichier);
        return ApiResponse.ok(service.importerPlanComptable(fichier.getInputStream()), "Plan comptable importé");
    }

    @PostMapping(value = "/soldes-ouverture", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<Map<String, Object>> soldes(@RequestParam("fichier") MultipartFile fichier, @RequestParam LocalDate date) throws IOException {
        perm.exiger("PIECES_COMPTABLES", "IMPORTER");
        verifier(fichier);
        return ApiResponse.ok(service.importerSoldesOuverture(fichier.getInputStream(), date), "Soldes d'ouverture importés en brouillon");
    }

    @GetMapping("/modeles/{type}")
    public ResponseEntity<byte[]> modele(@PathVariable String type) {
        perm.exigerAuthentification();
        String contenu;
        switch (type) {
            case "ecritures":
                contenu = "journal;date;piece;compte;tiers;libelle;debit;credit;echeance\nACH;15/01/2026;FA001;6055;;Fournitures de bureau;150000;0;\n"
                        + "ACH;15/01/2026;FA001;401;FRS001;Fournitures de bureau;0;150000;14/02/2026\n";
                break;
            case "plan-comptable":
                contenu = "numero;libelle;type;nature\n6056;Petit équipement;CHARGE;DEBITEUR\n";
                break;
            case "soldes-ouverture":
                contenu = "compte;tiers;debit;credit\n5211;;25000000;0\n101;;0;25000000\n";
                break;
            default:
                throw new BusinessException("MODELE", "Modèle inconnu : " + type);
        }
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"modele_" + type + ".csv\"")
                .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8")).body(("﻿" + contenu).getBytes(StandardCharsets.UTF_8));
    }

    private static void verifier(MultipartFile f) {
        if (f == null || f.isEmpty()) {
            throw new BusinessException("IMPORT", "Fichier vide.");
        }
    }
}
