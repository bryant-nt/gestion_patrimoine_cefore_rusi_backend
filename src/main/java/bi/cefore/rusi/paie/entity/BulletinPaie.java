// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Bulletins paie — table `bulletins_paie`.
 */
@Entity
@Table(name = "bulletins_paie")
public class BulletinPaie extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "periode_paie_id", nullable = false)
    private Long periodePaieId;

    @Column(name = "lot_paie_id")
    private Long lotPaieId;

    @Column(name = "contrat_id")
    private Long contratId;

    @Column(name = "numero_bulletin", nullable = false)
    private String numeroBulletin;

    @Column(name = "date_calcul", nullable = false)
    private LocalDateTime dateCalcul;

    @Column(name = "salaire_base", nullable = false)
    private BigDecimal salaireBase = BigDecimal.ZERO;

    @Column(name = "total_primes", nullable = false)
    private BigDecimal totalPrimes = BigDecimal.ZERO;

    @Column(name = "total_indemnites", nullable = false)
    private BigDecimal totalIndemnites = BigDecimal.ZERO;

    @Column(name = "total_avantages", nullable = false)
    private BigDecimal totalAvantages = BigDecimal.ZERO;

    @Column(name = "salaire_brut", nullable = false)
    private BigDecimal salaireBrut = BigDecimal.ZERO;

    @Column(name = "total_cotisations_salariales", nullable = false)
    private BigDecimal totalCotisationsSalariales = BigDecimal.ZERO;

    @Column(name = "total_impots", nullable = false)
    private BigDecimal totalImpots = BigDecimal.ZERO;

    @Column(name = "total_autres_retenues", nullable = false)
    private BigDecimal totalAutresRetenues = BigDecimal.ZERO;

    @Column(name = "total_retenues", nullable = false)
    private BigDecimal totalRetenues = BigDecimal.ZERO;

    @Column(name = "salaire_net", nullable = false)
    private BigDecimal salaireNet = BigDecimal.ZERO;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "jours_travailles", nullable = false)
    private BigDecimal joursTravailles = BigDecimal.ZERO;

    @Column(name = "jours_absence", nullable = false)
    private BigDecimal joursAbsence = BigDecimal.ZERO;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    @Column(name = "document_pdf")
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
