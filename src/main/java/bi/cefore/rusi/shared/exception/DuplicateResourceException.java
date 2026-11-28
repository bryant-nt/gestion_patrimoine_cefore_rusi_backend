package bi.cefore.rusi.shared.exception;

/**
 * Doublon détecté (HTTP 409).
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
