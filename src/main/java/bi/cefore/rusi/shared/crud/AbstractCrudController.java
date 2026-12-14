package bi.cefore.rusi.shared.crud;

import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.export.ExportService;
import bi.cefore.rusi.shared.response.ApiResponse;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.response.PageResponse;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Contrôleur REST générique : chaque action vérifie la permission granulaire
 * {RESSOURCE}_{ACTION} (CONSULTER, CREER, MODIFIER, SUPPRIMER, EXPORTER) côté serveur.
 */
public abstract class AbstractCrudController<Q, R> {

    private final CrudService<Q, R> service;
    private final String resource;
    private PermissionChecker permissions;
    private ExportService exportService;

    protected AbstractCrudController(CrudService<Q, R> service, String resource) {
        this.service = service;
        this.resource = resource;
    }

    @Autowired
    public void setPermissions(PermissionChecker permissions) {
        this.permissions = permissions;
    }

    @Autowired
    public void setExportService(ExportService exportService) {
        this.exportService = exportService;
    }

    protected CrudService<Q, R> service() {
        return service;
    }

    protected PermissionChecker permissions() {
        return permissions;
    }

    protected String resource() {
        return resource;
    }

    @GetMapping
    public ApiResponse<PageResponse<R>> lister(@RequestParam Map<String, String> params) {
        permissions.exiger(resource, "CONSULTER");
        if ("true".equalsIgnoreCase(params.get("corbeille"))) {
            permissions.exiger(resource, "SUPPRIMER");
        }
        return ApiResponse.ok(service.search(params));
    }

    @GetMapping("/options")
    public ApiResponse<List<OptionResponse>> options(@RequestParam(required = false) String q,
                                                     @RequestParam(required = false) List<Long> ids,
                                                     @RequestParam Map<String, String> params) {
        permissions.exigerAuthentification();
        return ApiResponse.ok(service.options(q, ids, params));
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exporter(@RequestParam(defaultValue = "xlsx") String format,
                                           @RequestParam Map<String, String> params) {
        permissions.exiger(resource, "EXPORTER");
        List<R> rows = service.exportList(params);
        String colonnes = params.get("colonnes");
        if (colonnes != null && !colonnes.isBlank()) {
            // colonnes affichées à l'écran, avec leur libellé : export lisible (sans identifiants techniques)
            return exportService.reponseMiseEnForme(rows, format, service.descriptor().getTable(), params.get("titre"), colonnes);
        }
        return exportService.reponse(rows, format, service.descriptor().getTable());
    }

    @GetMapping("/{id}")
    public ApiResponse<R> detail(@PathVariable Long id) {
        permissions.exiger(resource, "CONSULTER");
        return ApiResponse.ok(service.get(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<R> creer(@Valid @RequestBody Q request) {
        permissions.exiger(resource, "CREER");
        return ApiResponse.ok(service.create(request), "Enregistrement créé avec succès");
    }

    @PutMapping("/{id}")
    public ApiResponse<R> modifier(@PathVariable Long id, @Valid @RequestBody Q request) {
        permissions.exiger(resource, "MODIFIER");
        return ApiResponse.ok(service.update(id, request), "Modifications enregistrées");
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> supprimer(@PathVariable Long id, @RequestParam(required = false) String motif) {
        permissions.exiger(resource, "SUPPRIMER");
        service.delete(id, motif);
        return ApiResponse.ok(null, "Enregistrement placé dans la corbeille");
    }

    @PostMapping("/{id}/restaurer")
    public ApiResponse<R> restaurer(@PathVariable Long id) {
        permissions.exiger(resource, "SUPPRIMER");
        return ApiResponse.ok(service.restore(id), "Enregistrement restauré");
    }
}
