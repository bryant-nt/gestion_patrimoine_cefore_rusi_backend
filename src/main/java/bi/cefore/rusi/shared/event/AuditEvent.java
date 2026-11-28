package bi.cefore.rusi.shared.event;

/**
 * Événement métier publié pour l'audit asynchrone ou les notifications.
 */
public class AuditEvent {

    private final String module;
    private final String table;
    private final Long enregistrementId;
    private final String action;
    private final String description;

    public AuditEvent(String module, String table, Long enregistrementId, String action, String description) {
        this.module = module;
        this.table = table;
        this.enregistrementId = enregistrementId;
        this.action = action;
        this.description = description;
    }

    public String getModule() {
        return module;
    }

    public String getTable() {
        return table;
    }

    public Long getEnregistrementId() {
        return enregistrementId;
    }

    public String getAction() {
        return action;
    }

    public String getDescription() {
        return description;
    }
}
