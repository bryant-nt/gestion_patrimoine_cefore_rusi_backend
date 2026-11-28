// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.journalisation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour journaux applicatifs.
 */
public class JournalApplicatifRequest {

    private Long entiteId;

    private Long utilisateurId;

    @NotBlank(message = "Niveau est obligatoire")
    @Pattern(regexp = "TRACE|DEBUG|INFO|WARN|ERROR|FATAL", message = "Valeurs autorisées : TRACE, DEBUG, INFO, WARN, ERROR, FATAL")
    private String niveau;

    @NotBlank(message = "Composant est obligatoire")
    @Size(max = 150)
    private String composant;

    @Size(max = 100)
    private String module;

    @NotBlank(message = "Evenement est obligatoire")
    @Size(max = 200)
    private String evenement;

    @NotBlank(message = "Message est obligatoire")
    private String message;

    @Size(max = 255)
    private String exceptionClasse;

    private String exceptionMessage;

    private String stackTrace;

    @Size(max = 45)
    private String adresseIp;

    @Size(max = 100)
    private String identifiantCorrelation;

    private String donneesContexte;

    private LocalDateTime dateEvenement;

    @Pattern(regexp = "BACKEND|FRONTEND", message = "Valeurs autorisées : BACKEND, FRONTEND")
    private String source;

    @Size(max = 10)
    private String methodeHttp;

    @Size(max = 500)
    private String urlChemin;

    private Integer statutHttp;

    private Long dureeMs;

    @Size(max = 500)
    private String userAgent;

    private Long sessionUtilisateurId;

    @Size(max = 30)
    private String versionApplication;

    @Size(max = 30)
    private String environnement;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public String getComposant() {
        return composant;
    }

    public void setComposant(String composant) {
        this.composant = composant;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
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

    public String getExceptionClasse() {
        return exceptionClasse;
    }

    public void setExceptionClasse(String exceptionClasse) {
        this.exceptionClasse = exceptionClasse;
    }

    public String getExceptionMessage() {
        return exceptionMessage;
    }

    public void setExceptionMessage(String exceptionMessage) {
        this.exceptionMessage = exceptionMessage;
    }

    public String getStackTrace() {
        return stackTrace;
    }

    public void setStackTrace(String stackTrace) {
        this.stackTrace = stackTrace;
    }

    public String getAdresseIp() {
        return adresseIp;
    }

    public void setAdresseIp(String adresseIp) {
        this.adresseIp = adresseIp;
    }

    public String getIdentifiantCorrelation() {
        return identifiantCorrelation;
    }

    public void setIdentifiantCorrelation(String identifiantCorrelation) {
        this.identifiantCorrelation = identifiantCorrelation;
    }

    public String getDonneesContexte() {
        return donneesContexte;
    }

    public void setDonneesContexte(String donneesContexte) {
        this.donneesContexte = donneesContexte;
    }

    public LocalDateTime getDateEvenement() {
        return dateEvenement;
    }

    public void setDateEvenement(LocalDateTime dateEvenement) {
        this.dateEvenement = dateEvenement;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getMethodeHttp() {
        return methodeHttp;
    }

    public void setMethodeHttp(String methodeHttp) {
        this.methodeHttp = methodeHttp;
    }

    public String getUrlChemin() {
        return urlChemin;
    }

    public void setUrlChemin(String urlChemin) {
        this.urlChemin = urlChemin;
    }

    public Integer getStatutHttp() {
        return statutHttp;
    }

    public void setStatutHttp(Integer statutHttp) {
        this.statutHttp = statutHttp;
    }

    public Long getDureeMs() {
        return dureeMs;
    }

    public void setDureeMs(Long dureeMs) {
        this.dureeMs = dureeMs;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public Long getSessionUtilisateurId() {
        return sessionUtilisateurId;
    }

    public void setSessionUtilisateurId(Long sessionUtilisateurId) {
        this.sessionUtilisateurId = sessionUtilisateurId;
    }

    public String getVersionApplication() {
        return versionApplication;
    }

    public void setVersionApplication(String versionApplication) {
        this.versionApplication = versionApplication;
    }

    public String getEnvironnement() {
        return environnement;
    }

    public void setEnvironnement(String environnement) {
        this.environnement = environnement;
    }
}
