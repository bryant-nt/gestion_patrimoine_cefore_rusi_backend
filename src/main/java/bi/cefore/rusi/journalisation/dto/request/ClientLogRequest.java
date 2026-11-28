package bi.cefore.rusi.journalisation.dto.request;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Journal transmis par le frontend Angular (erreurs d'exécution, erreurs d'API, événements d'usage).
 */
public class ClientLogRequest {

    @Pattern(regexp = "INFO|WARN|ERROR|FATAL")
    private String niveau;
    @Size(max = 100)
    private String evenement;
    @Size(max = 4000)
    private String message;
    @Size(max = 150)
    private String composant;
    @Size(max = 500)
    private String route;
    @Size(max = 8000)
    private String stackTrace;
    @Size(max = 100)
    private String correlationId;
    @Size(max = 30)
    private String version;
    @Size(max = 2000)
    private String contexte;

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public String getEvenement() {
        return evenement;
    }

    public void setEvenement(String evenement) {
        this.evenement = evenement;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getComposant() {
        return composant;
    }

    public void setComposant(String composant) {
        this.composant = composant;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public String getStackTrace() {
        return stackTrace;
    }

    public void setStackTrace(String stackTrace) {
        this.stackTrace = stackTrace;
    }

    public String getCorrelationId() {
        return correlationId;
    }

    public void setCorrelationId(String correlationId) {
        this.correlationId = correlationId;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getContexte() {
        return contexte;
    }

    public void setContexte(String contexte) {
        this.contexte = contexte;
    }
}
