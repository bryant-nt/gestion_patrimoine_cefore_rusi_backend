package bi.cefore.rusi.shared.exception;

/**
 * Opération impossible dans l'état courant de l'objet (HTTP 409).
 */
public class InvalidOperationException extends RuntimeException {

    public InvalidOperationException(String message) {
        super(message);
    }
}
