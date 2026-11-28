// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Contrats fournisseurs — table `contrats_fournisseurs`.
 */
@Entity
@Table(name = "contrats_fournisseurs")
public class ContratFournisseur extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "fournisseur_id", nullable = false)
    private Long fournisseurId;

    @Column(name = "commande_achat_id")
    private Long commandeAchatId;

    @Column(name = "numero_contrat", nullable = false)
    private String numeroContrat;

    @Column(name = "objet", nullable = false)
    private String objet;

    @Column(name = "description")
    private String description;

    @Column(name = "date_signature")
    private LocalDate dateSignature;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "montant_contrat", nullable = false)
    private BigDecimal montantContrat;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "modalites_paiement")
    private String modalitesPaiement;

    @Column(name = "conditions_execution")
    private String conditionsExecution;

    @Column(name = "renouvelable", nullable = false)
    private Boolean renouvelable = Boolean.FALSE;

    @Column(name = "delai_preavis_jours")
    private Integer delaiPreavisJours;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "responsable_suivi_id")
    private Long responsableSuiviId;

    @Column(name = "document_id")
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
