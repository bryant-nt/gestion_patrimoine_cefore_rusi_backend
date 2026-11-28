package bi.cefore.rusi.shared.exception;

/**
 * Accès refusé par les règles de permission ou de périmètre (HTTP 403).
 */
public class AccessDeniedBusinessException extends RuntimeException {

    public AccessDeniedBusinessException(String message) {
        super(message);
    }
}
