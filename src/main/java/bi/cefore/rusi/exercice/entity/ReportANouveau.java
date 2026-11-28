// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Reports à nouveau — table `reports_a_nouveau`.
 */
@Entity
@Table(name = "reports_a_nouveau")
public class ReportANouveau extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "exercice_origine_id")
    private Long exerciceOrigineId;

    @Column(name = "exercice_destination_id")
    private Long exerciceDestinationId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "tiers_id")
    private Long tiersId;

    @Column(name = "debit", nullable = false)
    private BigDecimal debit = BigDecimal.ZERO;

    @Column(name = "credit", nullable = false)
    private BigDecimal credit = BigDecimal.ZERO;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "date_report", nullable = false)
    private LocalDateTime dateReport;

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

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

    public Long getExerciceOrigineId() {
        return exerciceOrigineId;
    }

    public void setExerciceOrigineId(Long exerciceOrigineId) {
        this.exerciceOrigineId = exerciceOrigineId;
    }

    public Long getExerciceDestinationId() {
        return exerciceDestinationId;
    }

    public void setExerciceDestinationId(Long exerciceDestinationId) {
        this.exerciceDestinationId = exerciceDestinationId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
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

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDateTime getDateReport() {
        return dateReport;
    }

    public void setDateReport(LocalDateTime dateReport) {
        this.dateReport = dateReport;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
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
