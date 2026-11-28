package bi.cefore.rusi.shared.event;

/**
 * Demande d'envoi d'une notification à un utilisateur (traitée après validation de la transaction).
 */
public class NotificationEvent {

    private final Long utilisateurId;
    private final Long entiteId;
    private final String type;
    private final String titre;
    private final String message;
    private final String lien;

    public NotificationEvent(Long utilisateurId, Long entiteId, String type, String titre, String message, String lien) {
        this.utilisateurId = utilisateurId;
        this.entiteId = entiteId;
        this.type = type;
        this.titre = titre;
        this.message = message;
        this.lien = lien;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public Long getEntiteId() {
        return entiteId;
    }

    public String getType() {
        return type;
    }

    public String getTitre() {
        return titre;
    }

    public String getMessage() {
        return message;
    }

    public String getLien() {
        return lien;
    }
}
