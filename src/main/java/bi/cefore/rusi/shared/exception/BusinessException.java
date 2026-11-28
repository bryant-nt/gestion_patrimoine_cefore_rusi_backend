package bi.cefore.rusi.shared.exception;

/**
 * Violation d'une règle de gestion (HTTP 422).
 */
public class BusinessException extends RuntimeException {

    private final String code;

    public BusinessException(String message) {
        this("REGLE_METIER", message);
    }

    public BusinessException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
