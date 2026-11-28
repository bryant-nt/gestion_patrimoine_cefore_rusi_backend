// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Mouvements stock — table `mouvements_stock`.
 */
@Entity
@Table(name = "mouvements_stock")
public class MouvementStock extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "exercice_budgetaire_id", nullable = false)
    private Long exerciceBudgetaireId;

    @Column(name = "numero_mouvement", nullable = false)
    private String numeroMouvement;

    @Column(name = "type_mouvement", nullable = false)
    private String typeMouvement;

    @Column(name = "date_mouvement", nullable = false)
    private LocalDateTime dateMouvement;

    @Column(name = "entrepot_source_id")
    private Long entrepotSourceId;

    @Column(name = "entrepot_destination_id")
    private Long entrepotDestinationId;

    @Column(name = "reference_document")
    private String referenceDocument;

    @Column(name = "fournisseur_id")
    private Long fournisseurId;

    @Column(name = "tiers_id")
    private Long tiersId;

    @Column(name = "demandeur_id")
    private Long demandeurId;

    @Column(name = "motif")
    private String motif;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "prepare_par", nullable = false)
    private Long preparePar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    @Column(name = "execute_par")
    private Long executePar;

    @Column(name = "date_execution")
    private LocalDateTime dateExecution;

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "observation")
    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getExerciceBudgetaireId() {
        return exerciceBudgetaireId;
    }

    public void setExerciceBudgetaireId(Long exerciceBudgetaireId) {
        this.exerciceBudgetaireId = exerciceBudgetaireId;
    }

    public String getNumeroMouvement() {
        return numeroMouvement;
    }

    public void setNumeroMouvement(String numeroMouvement) {
        this.numeroMouvement = numeroMouvement;
    }

    public String getTypeMouvement() {
        return typeMouvement;
    }

    public void setTypeMouvement(String typeMouvement) {
        this.typeMouvement = typeMouvement;
    }

    public LocalDateTime getDateMouvement() {
        return dateMouvement;
    }

    public void setDateMouvement(LocalDateTime dateMouvement) {
        this.dateMouvement = dateMouvement;
    }

    public Long getEntrepotSourceId() {
        return entrepotSourceId;
    }

    public void setEntrepotSourceId(Long entrepotSourceId) {
        this.entrepotSourceId = entrepotSourceId;
    }

    public Long getEntrepotDestinationId() {
        return entrepotDestinationId;
    }

    public void setEntrepotDestinationId(Long entrepotDestinationId) {
        this.entrepotDestinationId = entrepotDestinationId;
    }

    public String getReferenceDocument() {
        return referenceDocument;
    }

    public void setReferenceDocument(String referenceDocument) {
        this.referenceDocument = referenceDocument;
    }

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public Long getDemandeurId() {
        return demandeurId;
    }

    public void setDemandeurId(Long demandeurId) {
        this.demandeurId = demandeurId;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getPreparePar() {
        return preparePar;
    }

    public void setPreparePar(Long preparePar) {
        this.preparePar = preparePar;
    }

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public Long getExecutePar() {
        return executePar;
    }

    public void setExecutePar(Long executePar) {
        this.executePar = executePar;
    }

    public LocalDateTime getDateExecution() {
        return dateExecution;
    }

    public void setDateExecution(LocalDateTime dateExecution) {
        this.dateExecution = dateExecution;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
