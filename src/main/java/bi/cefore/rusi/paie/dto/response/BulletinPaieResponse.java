// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour bulletins paie.
 */
public class BulletinPaieResponse {

    private Long id;
    private Long entiteId;
    private Long employeId;
    private Long periodePaieId;
    private Long lotPaieId;
    private Long contratId;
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
    private String statut;
    private Long validePar;
    private LocalDateTime dateValidation;
    private String documentPdf;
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
