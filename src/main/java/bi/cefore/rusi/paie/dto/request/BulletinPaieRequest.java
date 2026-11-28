// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour bulletins paie.
 */
public class BulletinPaieRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @NotNull(message = "Période paie est obligatoire")
    private Long periodePaieId;

    private Long lotPaieId;

    private Long contratId;

    @Size(max = 50)
    private String numeroBulletin;

    private LocalDateTime dateCalcul;

    private BigDecimal salaireBase;

    private BigDecimal totalPrimes;

    private BigDecimal totalIndemnites;

    private BigDecimal totalAvantages;

    private BigDecimal salaireBrut;

    private BigDecimal totalCotisationsSalariales;

    private BigDecimal totalImpots;

    private BigDecimal totalAutresRetenues;

    private BigDecimal totalRetenues;

    private BigDecimal salaireNet;

    private Long deviseId;

    private BigDecimal joursTravailles;

    private BigDecimal joursAbsence;

    @Pattern(regexp = "BROUILLON|CALCULE|A_VALIDER|VALIDE|PAYE|ANNULE", message = "Valeurs autorisées : BROUILLON, CALCULE, A_VALIDER, VALIDE, PAYE, ANNULE")
    private String statut;

    private Long validePar;

    private LocalDateTime dateValidation;

    @Size(max = 500)
    private String documentPdf;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getEmployeId() {
        return employeId;
    }

    public void setEmployeId(Long employeId) {
        this.employeId = employeId;
    }

    public Long getPeriodePaieId() {
        return periodePaieId;
    }

    public void setPeriodePaieId(Long periodePaieId) {
        this.periodePaieId = periodePaieId;
    }

    public Long getLotPaieId() {
        return lotPaieId;
    }

    public void setLotPaieId(Long lotPaieId) {
        this.lotPaieId = lotPaieId;
    }

    public Long getContratId() {
        return contratId;
    }

    public void setContratId(Long contratId) {
        this.contratId = contratId;
    }

    public String getNumeroBulletin() {
        return numeroBulletin;
    }

    public void setNumeroBulletin(String numeroBulletin) {
        this.numeroBulletin = numeroBulletin;
    }

    public LocalDateTime getDateCalcul() {
        return dateCalcul;
    }

    public void setDateCalcul(LocalDateTime dateCalcul) {
        this.dateCalcul = dateCalcul;
    }

    public BigDecimal getSalaireBase() {
        return salaireBase;
    }

    public void setSalaireBase(BigDecimal salaireBase) {
        this.salaireBase = salaireBase;
    }

    public BigDecimal getTotalPrimes() {
        return totalPrimes;
    }

    public void setTotalPrimes(BigDecimal totalPrimes) {
        this.totalPrimes = totalPrimes;
    }

    public BigDecimal getTotalIndemnites() {
        return totalIndemnites;
    }

    public void setTotalIndemnites(BigDecimal totalIndemnites) {
        this.totalIndemnites = totalIndemnites;
    }

    public BigDecimal getTotalAvantages() {
        return totalAvantages;
    }

    public void setTotalAvantages(BigDecimal totalAvantages) {
        this.totalAvantages = totalAvantages;
    }

    public BigDecimal getSalaireBrut() {
        return salaireBrut;
    }

    public void setSalaireBrut(BigDecimal salaireBrut) {
        this.salaireBrut = salaireBrut;
    }

    public BigDecimal getTotalCotisationsSalariales() {
        return totalCotisationsSalariales;
    }

    public void setTotalCotisationsSalariales(BigDecimal totalCotisationsSalariales) {
        this.totalCotisationsSalariales = totalCotisationsSalariales;
    }

    public BigDecimal getTotalImpots() {
        return totalImpots;
    }

    public void setTotalImpots(BigDecimal totalImpots) {
        this.totalImpots = totalImpots;
    }

    public BigDecimal getTotalAutresRetenues() {
        return totalAutresRetenues;
    }

    public void setTotalAutresRetenues(BigDecimal totalAutresRetenues) {
        this.totalAutresRetenues = totalAutresRetenues;
    }

    public BigDecimal getTotalRetenues() {
        return totalRetenues;
    }

    public void setTotalRetenues(BigDecimal totalRetenues) {
        this.totalRetenues = totalRetenues;
    }

    public BigDecimal getSalaireNet() {
        return salaireNet;
    }

    public void setSalaireNet(BigDecimal salaireNet) {
        this.salaireNet = salaireNet;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public BigDecimal getJoursTravailles() {
        return joursTravailles;
    }

    public void setJoursTravailles(BigDecimal joursTravailles) {
        this.joursTravailles = joursTravailles;
    }

    public BigDecimal getJoursAbsence() {
        return joursAbsence;
    }

    public void setJoursAbsence(BigDecimal joursAbsence) {
        this.joursAbsence = joursAbsence;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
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

    public String getDocumentPdf() {
        return documentPdf;
    }

    public void setDocumentPdf(String documentPdf) {
        this.documentPdf = documentPdf;
    }
}
