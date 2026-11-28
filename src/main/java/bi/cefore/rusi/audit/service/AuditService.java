package bi.cefore.rusi.audit.service;

import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.shared.util.JsonUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.slf4j.MDC;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Piste d'audit métier (qui a fait quoi, quand, avant/après). Pour les données RH, paie et bancaires,
 * seuls les noms des champs modifiés sont conservés, avec des valeurs masquées (cahier §15.2).
 */
@Service
public class AuditService {

    private static final TypeReference<LinkedHashMap<String, Object>> MAP = new TypeReference<LinkedHashMap<String, Object>>() {
    };

    private final JdbcTemplate jdbc;
    private final RequestContext ctx;

    public AuditService(JdbcTemplate jdbc, RequestContext ctx) {
        this.jdbc = jdbc;
        this.ctx = ctx;
    }

    public void journaliser(ResourceDescriptor d, Long id, Long entiteId, String action, Object avant, Object apres) {
        String a;
        String n;
        if (d.isSensible()) {
            Map<String, Object> av = avant == null ? Map.of() : JsonUtils.mapper().convertValue(avant, MAP);
            Map<String, Object> ap = apres == null ? Map.of() : JsonUtils.mapper().convertValue(apres, MAP);
            Map<String, Object> changes = new LinkedHashMap<>();
            for (String k : ap.isEmpty() ? av.keySet() : ap.keySet()) {
                if (!Objects.equals(av.get(k), ap.get(k))) {
                    changes.put(k, "***");
                }
            }
            a = null;
            n = JsonUtils.versJson(Map.of("champsModifies", changes.keySet()));
        } else {
            a = JsonUtils.versJson(avant);
            n = JsonUtils.versJson(apres);
        }
        enregistrer(d.getModule(), d.getTable(), id, entiteId, action, a, n, null);
    }

    public void action(String module, String table, Long id, Long entiteId, String action, String description) {
        enregistrer(module, table, id, entiteId, action, null, null, description);
    }

    private void enregistrer(String module, String table, Long id, Long entiteId, String action, String avant, String apres, String desc) {
        Long user = SecurityUtils.utilisateurIdCourant();
        jdbc.update("INSERT INTO historique_audit (entite_id, utilisateur_id, session_id, module, table_concernee, enregistrement_id, action, "
                        + "ancienne_valeur, nouvelle_valeur, description_action, adresse_ip, user_agent, identifiant_correlation, date_action, created_at, created_by) "
                        + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",
                entiteId, user, SecurityUtils.utilisateurCourant() == null ? null : String.valueOf(SecurityUtils.utilisateurCourant().getSessionId()),
                module, table, id, action, avant, apres, desc, ctx.adresseIp(), ctx.userAgent(), MDC.get("correlationId"),
                Timestamp.valueOf(LocalDateTime.now()), Timestamp.valueOf(LocalDateTime.now()), user);
    }
}
