// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour contrats fournisseurs.
 */
public class ContratFournisseurRequest {

    private Long entiteId;

    @NotNull(message = "Fournisseur est obligatoire")
    private Long fournisseurId;

    private Long commandeAchatId;

    @Size(max = 80)
    private String numeroContrat;

    @NotBlank(message = "Objet est obligatoire")
    @Size(max = 255)
    private String objet;

    private String description;

    private LocalDate dateSignature;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @NotNull(message = "Montant contrat est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantContrat;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private String modalitesPaiement;

    private String conditionsExecution;

    private Boolean renouvelable;

    private Integer delaiPreavisJours;

    @Size(max = 30)
    private String statut;

    private Long responsableSuiviId;

    private Long documentId;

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
}
