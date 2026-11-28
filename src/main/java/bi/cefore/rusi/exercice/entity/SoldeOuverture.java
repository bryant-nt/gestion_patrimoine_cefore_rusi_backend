// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Soldes ouverture — table `soldes_ouverture`.
 */
@Entity
@Table(name = "soldes_ouverture")
public class SoldeOuverture extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_comptable_id")
    private Long exerciceComptableId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "tiers_id")
    private Long tiersId;

    @Column(name = "debit", nullable = false)
    private BigDecimal debit = BigDecimal.ZERO;

    @Column(name = "credit", nullable = false)
    private BigDecimal credit = BigDecimal.ZERO;

    @Column(name = "montant_devise_origine")
    private BigDecimal montantDeviseOrigine;

    @Column(name = "reference_origine")
    private String referenceOrigine;

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "date_generation")
    private LocalDateTime dateGeneration;

    @Column(name = "genere_par")
    private Long generePar;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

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

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public BigDecimal getDebit() {
        return debit;
    }

    public void setDebit(BigDecimal debit) {
        this.debit = debit;
    }

    public BigDecimal getCredit() {
        return credit;
    }

    public void setCredit(BigDecimal credit) {
        this.credit = credit;
    }

    public BigDecimal getMontantDeviseOrigine() {
        return montantDeviseOrigine;
    }

    public void setMontantDeviseOrigine(BigDecimal montantDeviseOrigine) {
        this.montantDeviseOrigine = montantDeviseOrigine;
    }

    public String getReferenceOrigine() {
        return referenceOrigine;
    }

    public void setReferenceOrigine(String referenceOrigine) {
        this.referenceOrigine = referenceOrigine;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public LocalDateTime getDateGeneration() {
        return dateGeneration;
    }

    public void setDateGeneration(LocalDateTime dateGeneration) {
        this.dateGeneration = dateGeneration;
    }

    public Long getGenerePar() {
        return generePar;
    }

    public void setGenerePar(Long generePar) {
        this.generePar = generePar;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
