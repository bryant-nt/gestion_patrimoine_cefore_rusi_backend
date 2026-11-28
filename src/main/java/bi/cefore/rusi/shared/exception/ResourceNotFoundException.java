package bi.cefore.rusi.shared.exception;

/**
 * Ressource introuvable (HTTP 404).
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String ressource, Object id) {
        super("Enregistrement introuvable (" + ressource + " #" + id + ")");
    }
}
