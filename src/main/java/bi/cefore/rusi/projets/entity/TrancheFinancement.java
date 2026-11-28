// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Tranches financement — table `tranches_financement`.
 */
@Entity
@Table(name = "tranches_financement")
public class TrancheFinancement extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "convention_financement_id", nullable = false)
    private Long conventionFinancementId;

    @Column(name = "numero_tranche", nullable = false)
    private Integer numeroTranche;

    @Column(name = "reference_tranche")
    private String referenceTranche;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "montant_prevu", nullable = false)
    private BigDecimal montantPrevu;

    @Column(name = "montant_recu", nullable = false)
    private BigDecimal montantRecu = BigDecimal.ZERO;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "date_prevue")
    private LocalDate datePrevue;

    @Column(name = "date_reception")
    private LocalDate dateReception;

    @Column(name = "compte_bancaire_id")
    private Long compteBancaireId;

    @Column(name = "operation_bancaire_id")
    private Long operationBancaireId;

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "statut")
    private String statut = "PREVUE";

    @Column(name = "observation")
    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getConventionFinancementId() {
        return conventionFinancementId;
    }

    public void setConventionFinancementId(Long conventionFinancementId) {
        this.conventionFinancementId = conventionFinancementId;
    }

    public Integer getNumeroTranche() {
        return numeroTranche;
    }

    public void setNumeroTranche(Integer numeroTranche) {
        this.numeroTranche = numeroTranche;
    }

    public String getReferenceTranche() {
        return referenceTranche;
    }

    public void setReferenceTranche(String referenceTranche) {
        this.referenceTranche = referenceTranche;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public BigDecimal getMontantPrevu() {
        return montantPrevu;
    }

    public void setMontantPrevu(BigDecimal montantPrevu) {
        this.montantPrevu = montantPrevu;
    }

    public BigDecimal getMontantRecu() {
        return montantRecu;
    }

    public void setMontantRecu(BigDecimal montantRecu) {
        this.montantRecu = montantRecu;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDatePrevue() {
        return datePrevue;
    }

    public void setDatePrevue(LocalDate datePrevue) {
        this.datePrevue = datePrevue;
    }

    public LocalDate getDateReception() {
        return dateReception;
    }

    public void setDateReception(LocalDate dateReception) {
        this.dateReception = dateReception;
    }

    public Long getCompteBancaireId() {
        return compteBancaireId;
    }

    public void setCompteBancaireId(Long compteBancaireId) {
        this.compteBancaireId = compteBancaireId;
    }

    public Long getOperationBancaireId() {
        return operationBancaireId;
    }

    public void setOperationBancaireId(Long operationBancaireId) {
        this.operationBancaireId = operationBancaireId;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
