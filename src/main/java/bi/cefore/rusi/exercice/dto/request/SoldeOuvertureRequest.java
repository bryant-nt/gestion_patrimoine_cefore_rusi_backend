// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour soldes ouverture.
 */
public class SoldeOuvertureRequest {

    private Long entiteId;

    private Long exerciceComptableId;

    private Long compteComptableId;

    private Long deviseId;

    private Long tiersId;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal debit;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal credit;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantDeviseOrigine;

    @Size(max = 100)
    private String referenceOrigine;

    private Long pieceComptableId;

    private LocalDateTime dateGeneration;

    private Long generePar;

    @Size(max = 30)
    private String statut;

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
