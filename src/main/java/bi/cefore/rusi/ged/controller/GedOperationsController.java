package bi.cefore.rusi.ged.controller;

import bi.cefore.rusi.ged.service.DocumentStorageService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import java.util.Map;
import org.springframework.http.ContentDisposition;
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
 * Gestion électronique des documents : dépôt, versions, téléchargement et pièces jointes des opérations.
 */
@RestController
@RequestMapping("/api/v1/ged/operations")
@Tag(name = "GED — Fichiers")
public class GedOperationsController {

    private final DocumentStorageService service;
    private final PermissionChecker perm;

    public GedOperationsController(DocumentStorageService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @PostMapping(value = "/documents", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<Map<String, Object>> deposer(@RequestParam("fichier") MultipartFile fichier, @RequestParam(required = false) Long categorieId,
                                                    @RequestParam(required = false) String titre, @RequestParam(required = false) String description,
                                                    @RequestParam(required = false) String table, @RequestParam(required = false) Long enregistrementId) {
        perm.exiger("DOCUMENTS", "CREER");
        return ApiResponse.ok(service.televerser(fichier, categorieId, titre, description, table, enregistrementId), "Document déposé");
    }

    @PostMapping(value = "/documents/{id}/versions", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<Map<String, Object>> version(@PathVariable Long id, @RequestParam("fichier") MultipartFile fichier,
                                                    @RequestParam(required = false) String motif) {
        perm.exiger("DOCUMENTS", "MODIFIER");
        return ApiResponse.ok(service.nouvelleVersion(id, fichier, motif), "Nouvelle version enregistrée");
    }

    @GetMapping("/documents/{id}/versions")
    public ApiResponse<List<Map<String, Object>>> versions(@PathVariable Long id) {
        perm.exiger("DOCUMENTS", "CONSULTER");
        return ApiResponse.ok(service.versions(id));
    }

    @GetMapping("/documents/{id}/telecharger")
    public ResponseEntity<byte[]> telecharger(@PathVariable Long id, @RequestParam(required = false) Integer version) throws IOException {
        perm.exiger("DOCUMENTS", "TELECHARGER");
        DocumentStorageService.Fichier f = service.fichier(id, version);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment().filename(f.nom(), StandardCharsets.UTF_8).build().toString())
                .contentType(MediaType.parseMediaType(f.typeMime()))
                .body(Files.readAllBytes(f.chemin()));
    }

    @PostMapping("/documents/{id}/lier")
    public ApiResponse<Void> lier(@PathVariable Long id, @RequestParam String table, @RequestParam Long enregistrementId,
                                  @RequestParam(required = false) String type) {
        perm.exiger("DOCUMENTS_LIAISONS", "CREER");
        service.lier(id, table, enregistrementId, type == null ? "JUSTIFICATIF" : type, null);
        return ApiResponse.ok(null, "Document lié");
    }

    @GetMapping("/lies")
    public ApiResponse<List<Map<String, Object>>> lies(@RequestParam String table, @RequestParam Long id) {
        perm.exiger("DOCUMENTS", "CONSULTER");
        return ApiResponse.ok(service.documentsLies(table, id));
    }
}
