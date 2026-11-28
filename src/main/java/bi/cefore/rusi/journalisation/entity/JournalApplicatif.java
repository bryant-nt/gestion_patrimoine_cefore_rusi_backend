// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.journalisation.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Journaux applicatifs — table `journaux_applicatifs`.
 */
@Entity
@Table(name = "journaux_applicatifs")
public class JournalApplicatif extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "utilisateur_id")
    private Long utilisateurId;

    @Column(name = "niveau", nullable = false)
    private String niveau;

    @Column(name = "composant", nullable = false)
    private String composant;

    @Column(name = "module")
    private String module;

    @Column(name = "evenement", nullable = false)
    private String evenement;

    @Column(name = "message", nullable = false)
    private String message;

    @Column(name = "exception_classe")
    private String exceptionClasse;

    @Column(name = "exception_message")
    private String exceptionMessage;

    @Column(name = "stack_trace")
    private String stackTrace;

    @Column(name = "adresse_ip")
    private String adresseIp;

    @Column(name = "identifiant_correlation")
    private String identifiantCorrelation;

    @Column(name = "donnees_contexte", columnDefinition = "json")
    private String donneesContexte;

    @Column(name = "date_evenement", nullable = false)
    private LocalDateTime dateEvenement;

    @Column(name = "source", nullable = false)
    private String source = "BACKEND";

    @Column(name = "methode_http")
    private String methodeHttp;

    @Column(name = "url_chemin")
    private String urlChemin;

    @Column(name = "statut_http")
    private Integer statutHttp;

    @Column(name = "duree_ms")
    private Long dureeMs;

    @Column(name = "user_agent")
    private String userAgent;

    @Column(name = "session_utilisateur_id")
    private Long sessionUtilisateurId;

    @Column(name = "version_application")
    private String versionApplication;

    @Column(name = "environnement")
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
