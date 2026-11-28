// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.journalisation.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour journaux applicatifs.
 */
public class JournalApplicatifResponse {

    private Long id;
    private Long entiteId;
    private Long utilisateurId;
    private String niveau;
    private String composant;
    private String module;
    private String evenement;
    private String message;
    private String exceptionClasse;
    private String exceptionMessage;
    private String stackTrace;
    private String adresseIp;
    private String identifiantCorrelation;
    private String donneesContexte;
    private LocalDateTime dateEvenement;
    private String source;
    private String methodeHttp;
    private String urlChemin;
    private Integer statutHttp;
    private Long dureeMs;
    private String userAgent;
    private Long sessionUtilisateurId;
    private String versionApplication;
    private String environnement;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Long version;
    private LocalDateTime deletedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }
}
