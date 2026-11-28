// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour reports à nouveau.
 */
public class ReportANouveauRequest {

    private Long entiteId;

    private Long exerciceOrigineId;

    private Long exerciceDestinationId;

    private Long compteComptableId;

    private Long tiersId;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal debit;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal credit;

    private Long deviseId;

    private LocalDateTime dateReport;

    private Long pieceComptableId;

    private Long generePar;

    @Size(max = 30)
    private String statut;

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
