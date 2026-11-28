// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Règles alertes — table `regles_alertes`.
 */
@Entity
@Table(name = "regles_alertes")
public class RegleAlerte extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "nom", nullable = false)
    private String nom;

    @Column(name = "description")
    private String description;

    @Column(name = "module", nullable = false)
    private String module;

    @Column(name = "type_declencheur", nullable = false)
    private String typeDeclencheur;

    @Column(name = "evenement_declencheur")
    private String evenementDeclencheur;

    @Column(name = "condition_declenchement", columnDefinition = "json")
    private String conditionDeclenchement;

    @Column(name = "seuil_valeur")
    private BigDecimal seuilValeur;

    @Column(name = "unite_seuil")
    private String uniteSeuil;

    @Column(name = "frequence_verification")
    private String frequenceVerification;

    @Column(name = "niveau_gravite", nullable = false)
    private String niveauGravite;

    @Column(name = "message_modele", nullable = false)
    private String messageModele;

    @Column(name = "canal_notification", columnDefinition = "json")
    private String canalNotification;

    @Column(name = "date_debut")
    private LocalDateTime dateDebut;

    @Column(name = "date_fin")
    private LocalDateTime dateFin;

    @Column(name = "est_active", nullable = false)
    private Boolean estActive = Boolean.TRUE;

    @Column(name = "cree_par")
    private Long creePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getTypeDeclencheur() {
        return typeDeclencheur;
    }

    public void setTypeDeclencheur(String typeDeclencheur) {
        this.typeDeclencheur = typeDeclencheur;
    }

    public String getEvenementDeclencheur() {
        return evenementDeclencheur;
    }

    public void setEvenementDeclencheur(String evenementDeclencheur) {
        this.evenementDeclencheur = evenementDeclencheur;
    }

    public String getConditionDeclenchement() {
        return conditionDeclenchement;
    }

    public void setConditionDeclenchement(String conditionDeclenchement) {
        this.conditionDeclenchement = conditionDeclenchement;
    }

    public BigDecimal getSeuilValeur() {
        return seuilValeur;
    }

    public void setSeuilValeur(BigDecimal seuilValeur) {
        this.seuilValeur = seuilValeur;
    }

    public String getUniteSeuil() {
        return uniteSeuil;
    }

    public void setUniteSeuil(String uniteSeuil) {
        this.uniteSeuil = uniteSeuil;
    }

    public String getFrequenceVerification() {
        return frequenceVerification;
    }

    public void setFrequenceVerification(String frequenceVerification) {
        this.frequenceVerification = frequenceVerification;
    }

    public String getNiveauGravite() {
        return niveauGravite;
    }

    public void setNiveauGravite(String niveauGravite) {
        this.niveauGravite = niveauGravite;
    }

    public String getMessageModele() {
        return messageModele;
    }

    public void setMessageModele(String messageModele) {
        this.messageModele = messageModele;
    }

    public String getCanalNotification() {
        return canalNotification;
    }

    public void setCanalNotification(String canalNotification) {
        this.canalNotification = canalNotification;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }

    public Boolean getEstActive() {
        return estActive;
    }

    public void setEstActive(Boolean estActive) {
        this.estActive = estActive;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }
}
