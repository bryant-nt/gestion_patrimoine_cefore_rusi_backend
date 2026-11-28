// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour contrats fournisseurs.
 */
public class ContratFournisseurResponse {

    private Long id;
    private Long entiteId;
    private Long fournisseurId;
    private Long commandeAchatId;
    private String numeroContrat;
    private String objet;
    private String description;
    private LocalDate dateSignature;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private BigDecimal montantContrat;
    private Long deviseId;
    private String modalitesPaiement;
    private String conditionsExecution;
    private Boolean renouvelable;
    private Integer delaiPreavisJours;
    private String statut;
    private Long responsableSuiviId;
    private Long documentId;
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

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public Long getCommandeAchatId() {
        return commandeAchatId;
    }

    public void setCommandeAchatId(Long commandeAchatId) {
        this.commandeAchatId = commandeAchatId;
    }

    public String getNumeroContrat() {
        return numeroContrat;
    }

    public void setNumeroContrat(String numeroContrat) {
        this.numeroContrat = numeroContrat;
    }

    public String getObjet() {
        return objet;
    }

    public void setObjet(String objet) {
        this.objet = objet;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDateSignature() {
        return dateSignature;
    }

    public void setDateSignature(LocalDate dateSignature) {
        this.dateSignature = dateSignature;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public BigDecimal getMontantContrat() {
        return montantContrat;
    }

    public void setMontantContrat(BigDecimal montantContrat) {
        this.montantContrat = montantContrat;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getModalitesPaiement() {
        return modalitesPaiement;
    }

    public void setModalitesPaiement(String modalitesPaiement) {
        this.modalitesPaiement = modalitesPaiement;
    }

    public String getConditionsExecution() {
        return conditionsExecution;
    }

    public void setConditionsExecution(String conditionsExecution) {
        this.conditionsExecution = conditionsExecution;
    }

    public Boolean getRenouvelable() {
        return renouvelable;
    }

    public void setRenouvelable(Boolean renouvelable) {
        this.renouvelable = renouvelable;
    }

    public Integer getDelaiPreavisJours() {
        return delaiPreavisJours;
    }

    public void setDelaiPreavisJours(Integer delaiPreavisJours) {
        this.delaiPreavisJours = delaiPreavisJours;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getResponsableSuiviId() {
        return responsableSuiviId;
    }

    public void setResponsableSuiviId(Long responsableSuiviId) {
        this.responsableSuiviId = responsableSuiviId;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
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
