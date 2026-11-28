// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour sessions utilisateurs.
 */
public class SessionUtilisateurRequest {

    @NotNull(message = "Utilisateur est obligatoire")
    private Long utilisateurId;

    @NotBlank(message = "Identifiant session est obligatoire")
    @Size(max = 255)
    private String identifiantSession;

    @Size(max = 45)
    private String adresseIp;

    private String userAgent;

    private LocalDateTime dateConnexion;

    private LocalDateTime dateExpiration;

    private LocalDateTime dateDeconnexion;

    @Pattern(regexp = "ACTIVE|EXPIREE|REVOQUEE", message = "Valeurs autorisées : ACTIVE, EXPIREE, REVOQUEE")
    private String statut;

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getIdentifiantSession() {
        return identifiantSession;
    }

    public void setIdentifiantSession(String identifiantSession) {
        this.identifiantSession = identifiantSession;
    }

    public String getAdresseIp() {
        return adresseIp;
    }

    public void setAdresseIp(String adresseIp) {
        this.adresseIp = adresseIp;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public LocalDateTime getDateConnexion() {
        return dateConnexion;
    }

    public void setDateConnexion(LocalDateTime dateConnexion) {
        this.dateConnexion = dateConnexion;
    }

    public LocalDateTime getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDateTime dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public LocalDateTime getDateDeconnexion() {
        return dateDeconnexion;
    }

    public void setDateDeconnexion(LocalDateTime dateDeconnexion) {
        this.dateDeconnexion = dateDeconnexion;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
