// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour historique audit.
 */
public class HistoriqueAuditRequest {

    private Long entiteId;

    private Long utilisateurId;

    @Size(max = 150)
    private String sessionId;

    @NotBlank(message = "Module est obligatoire")
    @Size(max = 100)
    private String module;

    @NotBlank(message = "Table concernee est obligatoire")
    @Size(max = 100)
    private String tableConcernee;

    private Long enregistrementId;

    @NotBlank(message = "Action est obligatoire")
    @Pattern(regexp = "CREATION|CONSULTATION|MODIFICATION|SUPPRESSION|RESTAURATION|VALIDATION|REJET|APPROBATION|CONNEXION|DECONNEXION|EXPORT|IMPORT", message = "Valeurs autorisées : CREATION, CONSULTATION, MODIFICATION, SUPPRESSION, RESTAURATION, VALIDATION, REJET, APPROBATION, CONNEXION, DECONNEXION, EXPORT, IMPORT")
    private String action;

    private String ancienneValeur;

    private String nouvelleValeur;

    private String descriptionAction;

    @Size(max = 45)
    private String adresseIp;

    @Size(max = 500)
    private String userAgent;

    @Size(max = 100)
    private String identifiantCorrelation;

    private LocalDateTime dateAction;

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

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getTableConcernee() {
        return tableConcernee;
    }

    public void setTableConcernee(String tableConcernee) {
        this.tableConcernee = tableConcernee;
    }

    public Long getEnregistrementId() {
        return enregistrementId;
    }

    public void setEnregistrementId(Long enregistrementId) {
        this.enregistrementId = enregistrementId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getAncienneValeur() {
        return ancienneValeur;
    }

    public void setAncienneValeur(String ancienneValeur) {
        this.ancienneValeur = ancienneValeur;
    }

    public String getNouvelleValeur() {
        return nouvelleValeur;
    }

    public void setNouvelleValeur(String nouvelleValeur) {
        this.nouvelleValeur = nouvelleValeur;
    }

    public String getDescriptionAction() {
        return descriptionAction;
    }

    public void setDescriptionAction(String descriptionAction) {
        this.descriptionAction = descriptionAction;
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

    public String getIdentifiantCorrelation() {
        return identifiantCorrelation;
    }

    public void setIdentifiantCorrelation(String identifiantCorrelation) {
        this.identifiantCorrelation = identifiantCorrelation;
    }

    public LocalDateTime getDateAction() {
        return dateAction;
    }

    public void setDateAction(LocalDateTime dateAction) {
        this.dateAction = dateAction;
    }
}
