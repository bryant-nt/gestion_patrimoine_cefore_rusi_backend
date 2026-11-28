package bi.cefore.rusi.shared.response;

/**
 * Détail d'une erreur de validation de champ.
 */
public class ValidationErrorResponse {

    private String champ;
    private String message;

    public ValidationErrorResponse() {
    }

    public ValidationErrorResponse(String champ, String message) {
        this.champ = champ;
        this.message = message;
    }

    public String getChamp() {
        return champ;
    }

    public void setChamp(String champ) {
        this.champ = champ;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
