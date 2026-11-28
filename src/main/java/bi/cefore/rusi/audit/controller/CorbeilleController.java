package bi.cefore.rusi.audit.controller;

import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.crud.CrudService;
import bi.cefore.rusi.shared.crud.CrudServiceRegistry;
import bi.cefore.rusi.shared.exception.ResourceNotFoundException;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Restauration d'un élément de la corbeille, quelle que soit sa table d'origine.
 */
@RestController
@RequestMapping("/api/v1/audit/corbeille")
@Tag(name = "Audit & corbeille — Restauration")
public class CorbeilleController {

    private final JdbcTemplate jdbc;
    private final CrudServiceRegistry registry;
    private final PermissionChecker perm;

    public CorbeilleController(JdbcTemplate jdbc, CrudServiceRegistry registry, PermissionChecker perm) {
        this.jdbc = jdbc;
        this.registry = registry;
        this.perm = perm;
    }

    @PostMapping("/{id}/restaurer")
    public ApiResponse<Object> restaurer(@PathVariable Long id) {
        perm.exiger("ELEMENTS_CORBEILLE", "RESTAURER");
        Map<String, Object> e = jdbc.queryForList("SELECT table_origine, enregistrement_id FROM elements_corbeille WHERE id = ?", id)
                .stream().findFirst().orElseThrow(() -> new ResourceNotFoundException("elements_corbeille", id));
        String table = String.valueOf(e.get("table_origine"));
        Long rid = ((Number) e.get("enregistrement_id")).longValue();
        CrudService<?, ?> s = registry.parTable(table).orElseThrow(() -> new ResourceNotFoundException("Table inconnue : " + table));
        return ApiResponse.ok(s.restore(rid), "Élément restauré");
    }
}
