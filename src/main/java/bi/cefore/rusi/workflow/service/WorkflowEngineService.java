package bi.cefore.rusi.workflow.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.security.authentication.CustomUserDetails;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.event.EventPublisher;
import bi.cefore.rusi.shared.exception.AccessDeniedBusinessException;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import bi.cefore.rusi.workflow.handler.WorkflowObjetHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Moteur de workflow : circuits paramétrables par type d'objet, étapes ciblant un rôle, un service ou un utilisateur,
 * délégations actives, actions (approuver, rejeter, retourner), historisation et notifications. Aucun circuit n'est
 * codé pour une personne nominativement (cahier §9).
 */
@Service
public class WorkflowEngineService {

    private final JdbcTemplate jdbc;
    private final AuditService audit;
    private final EventPublisher events;
    private final RequestContext ctx;
    private final Map<String, WorkflowObjetHandler> handlers = new HashMap<>();

    public WorkflowEngineService(JdbcTemplate jdbc, AuditService audit, EventPublisher events, RequestContext ctx, List<WorkflowObjetHandler> hs) {
        this.jdbc = jdbc;
        this.audit = audit;
        this.events = events;
        this.ctx = ctx;
        for (WorkflowObjetHandler h : hs) {
            handlers.put(h.table(), h);
        }
    }

    @Transactional
    public Map<String, Object> demarrer(String table, Long enregistrementId, String commentaire) {
        Long entite = ctx.entiteId();
        List<Map<String, Object>> wfs = jdbc.queryForList("SELECT * FROM workflows WHERE type_objet = ? AND entite_id = ? AND est_actif = TRUE AND deleted_at IS NULL "
                + "ORDER BY numero_version DESC LIMIT 1", table, entite);
        if (wfs.isEmpty()) {
            throw new BusinessException("WORKFLOW", "Aucun circuit de validation actif pour « " + table + " ».");
        }
        Long encours = jdbc.queryForObject("SELECT COUNT(*) FROM workflow_instances WHERE table_source = ? AND enregistrement_id = ? AND statut = 'EN_COURS' "
                + "AND deleted_at IS NULL", Long.class, table, enregistrementId);
        if (encours != null && encours > 0) {
            throw new BusinessException("WORKFLOW", "Un circuit est déjà en cours pour cet objet.");
        }
        Map<String, Object> wf = wfs.get(0);
        List<Map<String, Object>> etapes = etapes(((Number) wf.get("id")).longValue());
        if (etapes.isEmpty()) {
            throw new BusinessException("WORKFLOW", "Le circuit ne comporte aucune étape.");
        }
        Map<String, Object> premiere = etapes.size() > 1 && "SAISIE".equals(etapes.get(0).get("type_etape")) ? etapes.get(1) : etapes.get(0);
        String ref = "WF-" + table.toUpperCase() + "-" + enregistrementId + "-" + System.currentTimeMillis() % 100000;
        jdbc.update("INSERT INTO workflow_instances (entite_id, workflow_id, module_source, table_source, enregistrement_id, reference_instance, etape_courante_id, "
                        + "date_demarrage, demarre_par, statut, commentaire, created_at) VALUES (?,?,?,?,?,?,?,NOW(),?,'EN_COURS',?,NOW())", entite, wf.get("id"),
                wf.get("module_concerne"), table, enregistrementId, ref, premiere.get("id"), SecurityUtils.utilisateurIdCourant(), commentaire);
        Long instanceId = jdbc.queryForObject("SELECT id FROM workflow_instances WHERE reference_instance = ?", Long.class, ref);
        action(instanceId, ((Number) etapes.get(0).get("id")).longValue(), "SOUMISSION", "SOUMIS", commentaire);
        notifierEtape(instanceId, premiere, entite, table, enregistrementId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("instanceId", instanceId);
        r.put("etape", premiere.get("libelle"));
        return r;
    }

    @Transactional
    public Map<String, Object> traiter(Long instanceId, String decision, String commentaire) {
        Map<String, Object> inst = jdbc.queryForMap("SELECT * FROM workflow_instances WHERE id = ?", instanceId);
        if (!"EN_COURS".equals(inst.get("statut"))) {
            throw new BusinessException("WORKFLOW", "Ce circuit n'est plus en cours.");
        }
        Long etapeId = ((Number) inst.get("etape_courante_id")).longValue();
        if (!peutTraiter(etapeId, ((Number) inst.get("entite_id")).longValue())) {
            throw new AccessDeniedBusinessException("Vous n'êtes pas habilité à traiter cette étape.");
        }
        Map<String, Object> etape = jdbc.queryForMap("SELECT * FROM workflow_etapes WHERE id = ?", etapeId);
        String table = String.valueOf(inst.get("table_source"));
        Long objet = ((Number) inst.get("enregistrement_id")).longValue();
        Long entite = ((Number) inst.get("entite_id")).longValue();
        String d = decision == null ? "" : decision.toUpperCase();
        Map<String, Object> r = new LinkedHashMap<>();
        switch (d) {
            case "APPROUVER": {
                action(instanceId, etapeId, "APPROBATION", "APPROUVE", commentaire);
                List<Map<String, Object>> etapes = etapes(((Number) inst.get("workflow_id")).longValue());
                Map<String, Object> suivante = null;
                for (Map<String, Object> e : etapes) {
                    if (((Number) e.get("ordre")).intValue() > ((Number) etape.get("ordre")).intValue()) {
                        suivante = e;
                        break;
                    }
                }
                if (suivante != null) {
                    jdbc.update("UPDATE workflow_instances SET etape_courante_id = ?, updated_at = NOW() WHERE id = ?", suivante.get("id"), instanceId);
                    notifierEtape(instanceId, suivante, entite, table, objet);
                    r.put("statut", "EN_COURS");
                    r.put("etape", suivante.get("libelle"));
                } else {
                    jdbc.update("UPDATE workflow_instances SET statut = 'APPROUVE', date_fin = NOW(), updated_at = NOW() WHERE id = ?", instanceId);
                    WorkflowObjetHandler h = handlers.get(table);
                    if (h != null) {
                        h.approuver(objet);
                    }
                    notifierInitiateur(inst, "Demande approuvée", "Votre demande (" + inst.get("reference_instance") + ") a été approuvée.");
                    r.put("statut", "APPROUVE");
                }
                break;
            }
            case "REJETER": {
                if (commentaire == null || commentaire.isBlank()) {
                    throw new BusinessException("MOTIF_OBLIGATOIRE", "Le motif du rejet est obligatoire.");
                }
                action(instanceId, etapeId, "REJET", "REJETE", commentaire);
                jdbc.update("UPDATE workflow_instances SET statut = 'REJETE', date_fin = NOW(), updated_at = NOW() WHERE id = ?", instanceId);
                WorkflowObjetHandler h = handlers.get(table);
                if (h != null) {
                    h.rejeter(objet, commentaire);
                }
                notifierInitiateur(inst, "Demande rejetée", "Votre demande (" + inst.get("reference_instance") + ") a été rejetée : " + commentaire);
                r.put("statut", "REJETE");
                break;
            }
            case "RETOURNER": {
                action(instanceId, etapeId, "RETOUR", "RETOURNE", commentaire);
                jdbc.update("UPDATE workflow_instances SET statut = 'RETOURNE', date_fin = NOW(), updated_at = NOW() WHERE id = ?", instanceId);
                notifierInitiateur(inst, "Demande retournée pour correction", "Votre demande (" + inst.get("reference_instance") + ") vous est retournée : "
                        + (commentaire == null ? "" : commentaire));
                r.put("statut", "RETOURNE");
                break;
            }
            default:
                throw new BusinessException("WORKFLOW", "Décision inconnue (APPROUVER, REJETER ou RETOURNER).");
        }
        audit.action("workflow", "workflow_instances", instanceId, entite, "REJETER".equals(d) ? "REJET" : "APPROBATION", d + " — " + etape.get("libelle"));
        return r;
    }

    /** Tâches en attente de l'utilisateur (rôle, affectation nominative ou délégation active). */
    public List<Map<String, Object>> mesTaches() {
        CustomUserDetails u = SecurityUtils.utilisateurCourant();
        if (u == null) {
            return List.of();
        }
        List<Map<String, Object>> out = new ArrayList<>();
        for (Map<String, Object> i : jdbc.queryForList("SELECT i.*, w.libelle AS workflow, e.libelle AS etape, e.delai_heures, "
                + "CONCAT(COALESCE(u.prenom,''), ' ', COALESCE(u.nom,'')) AS initiateur FROM workflow_instances i JOIN workflows w ON w.id = i.workflow_id "
                + "JOIN workflow_etapes e ON e.id = i.etape_courante_id LEFT JOIN utilisateurs u ON u.id = i.demarre_par WHERE i.statut = 'EN_COURS' "
                + "AND i.deleted_at IS NULL ORDER BY i.date_demarrage")) {
            if (peutTraiter(((Number) i.get("etape_courante_id")).longValue(), ((Number) i.get("entite_id")).longValue())) {
                out.add(i);
            }
        }
        return out;
    }

    public Map<String, Object> historique(String table, Long id) {
        Map<String, Object> r = new LinkedHashMap<>();
        List<Map<String, Object>> inst = jdbc.queryForList("SELECT i.*, w.libelle AS workflow, e.libelle AS etape FROM workflow_instances i JOIN workflows w ON w.id = i.workflow_id "
                + "LEFT JOIN workflow_etapes e ON e.id = i.etape_courante_id WHERE i.table_source = ? AND i.enregistrement_id = ? ORDER BY i.id DESC", table, id);
        r.put("instances", inst);
        if (!inst.isEmpty()) {
            r.put("actions", jdbc.queryForList("SELECT a.*, e.libelle AS etape, CONCAT(COALESCE(u.prenom,''), ' ', COALESCE(u.nom,'')) AS acteur FROM workflow_actions a "
                    + "JOIN workflow_etapes e ON e.id = a.workflow_etape_id LEFT JOIN utilisateurs u ON u.id = a.utilisateur_id WHERE a.workflow_instance_id = ? ORDER BY a.date_action",
                    inst.get(0).get("id")));
        }
        return r;
    }

    // ---------------------------------------------------------------- habilitations

    private boolean peutTraiter(Long etapeId, Long entite) {
        CustomUserDetails u = SecurityUtils.utilisateurCourant();
        if (u == null) {
            return false;
        }
        if (u.estSuperAdmin()) {
            return true;
        }
        List<Long> acteurs = new ArrayList<>();
        acteurs.add(u.getId());
        acteurs.addAll(jdbc.queryForList("SELECT delegant_id FROM delegations WHERE delegataire_id = ? AND statut = 'ACTIVE' AND date_debut <= NOW() "
                + "AND date_fin >= NOW() AND deleted_at IS NULL", Long.class, u.getId()));
        StringJoiner in = new StringJoiner(",");
        for (Long a : acteurs) {
            in.add(String.valueOf(a.longValue()));
        }
        Long n = jdbc.queryForObject("SELECT COUNT(*) FROM workflow_affectations wa WHERE wa.workflow_etape_id = ? AND wa.deleted_at IS NULL AND ("
                + "wa.utilisateur_id IN (" + in + ") OR wa.role_id IN (SELECT ur.role_id FROM utilisateur_roles ur WHERE ur.utilisateur_id IN (" + in + ") "
                + "AND ur.deleted_at IS NULL AND (ur.entite_id IS NULL OR ur.entite_id = ?) AND (ur.date_fin IS NULL OR ur.date_fin > NOW())) "
                + "OR wa.service_id IN (SELECT ap.service_id FROM affectations_personnel ap JOIN employes e ON e.id = ap.employe_id WHERE e.utilisateur_id IN (" + in + ") "
                + "AND (ap.date_fin IS NULL OR ap.date_fin >= CURDATE()) AND ap.deleted_at IS NULL))", Long.class, etapeId, entite);
        return n != null && n > 0;
    }

    private List<Map<String, Object>> etapes(Long workflowId) {
        return jdbc.queryForList("SELECT * FROM workflow_etapes WHERE workflow_id = ? AND deleted_at IS NULL AND est_active = TRUE ORDER BY ordre", workflowId);
    }

    private void action(Long instanceId, Long etapeId, String type, String decision, String commentaire) {
        jdbc.update("INSERT INTO workflow_actions (workflow_instance_id, workflow_etape_id, utilisateur_id, type_action, decision, commentaire, date_action, adresse_ip, created_at) "
                + "VALUES (?,?,?,?,?,?,NOW(),?,NOW())", instanceId, etapeId, SecurityUtils.utilisateurIdCourant() == null ? 1L : SecurityUtils.utilisateurIdCourant(), type,
                decision, commentaire, ctx.adresseIp());
    }

    private void notifierEtape(Long instanceId, Map<String, Object> etape, Long entite, String table, Long objet) {
        Set<Long> destinataires = new java.util.HashSet<>(jdbc.queryForList("SELECT DISTINCT ur.utilisateur_id FROM workflow_affectations wa "
                + "JOIN utilisateur_roles ur ON ur.role_id = wa.role_id AND ur.deleted_at IS NULL WHERE wa.workflow_etape_id = ? AND wa.deleted_at IS NULL "
                + "UNION SELECT wa.utilisateur_id FROM workflow_affectations wa WHERE wa.workflow_etape_id = ? AND wa.utilisateur_id IS NOT NULL", Long.class,
                etape.get("id"), etape.get("id")));
        for (Long u : destinataires) {
            events.notifier(u, entite, "ACTION_REQUISE", "Validation requise : " + etape.get("libelle"),
                    "Un élément (" + table + " #" + objet + ") attend votre décision.", "/workflow/taches");
        }
    }

    private void notifierInitiateur(Map<String, Object> inst, String titre, String message) {
        if (inst.get("demarre_par") != null) {
            events.notifier(((Number) inst.get("demarre_par")).longValue(), ((Number) inst.get("entite_id")).longValue(), "INFO", titre, message, "/workflow/taches");
        }
    }
}
