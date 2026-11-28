// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour règles alertes.
 */
public class RegleAlerteResponse {

    private Long id;
    private Long entiteId;
    private String code;
    private String nom;
    private String description;
    private String module;
    private String typeDeclencheur;
    private String evenementDeclencheur;
    private String conditionDeclenchement;
    private BigDecimal seuilValeur;
    private String uniteSeuil;
    private String frequenceVerification;
    private String niveauGravite;
    private String messageModele;
    private String canalNotification;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private Boolean estActive;
    private Long creePar;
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
