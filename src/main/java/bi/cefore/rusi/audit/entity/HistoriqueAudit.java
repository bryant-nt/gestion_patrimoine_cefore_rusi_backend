// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Historique audit — table `historique_audit`.
 */
@Entity
@Table(name = "historique_audit")
public class HistoriqueAudit extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "utilisateur_id")
    private Long utilisateurId;

    @Column(name = "session_id")
    private String sessionId;

    @Column(name = "module", nullable = false)
    private String module;

    @Column(name = "table_concernee", nullable = false)
    private String tableConcernee;

    @Column(name = "enregistrement_id")
    private Long enregistrementId;

    @Column(name = "action", nullable = false)
    private String action;

    @Column(name = "ancienne_valeur", columnDefinition = "json")
    private String ancienneValeur;

    @Column(name = "nouvelle_valeur", columnDefinition = "json")
    private String nouvelleValeur;

    @Column(name = "description_action")
    private String descriptionAction;

    @Column(name = "adresse_ip")
    private String adresseIp;

    @Column(name = "user_agent")
    private String userAgent;

    @Column(name = "identifiant_correlation")
    private String identifiantCorrelation;

    @Column(name = "date_action", nullable = false)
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
