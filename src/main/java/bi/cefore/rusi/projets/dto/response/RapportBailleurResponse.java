// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour rapports bailleurs.
 */
public class RapportBailleurResponse {

    private Long id;
    private Long entiteId;
    private Long conventionFinancementId;
    private Long projetId;
    private String numeroRapport;
    private String libelle;
    private String typeRapport;
    private LocalDate periodeDebut;
    private LocalDate periodeFin;
    private LocalDate datePrevueTransmission;
    private LocalDateTime dateTransmission;
    private BigDecimal montantFinancementRecu;
    private BigDecimal montantDepenses;
    private BigDecimal montantDepensesEligibles;
    private BigDecimal tauxExecutionFinanciere;
    private String syntheseActivites;
    private String resultatsObtenus;
    private String difficultesRencontrees;
    private String recommandations;
    private Long documentId;
    private String statut;
    private Long preparePar;
    private Long validePar;
    private LocalDateTime dateValidation;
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

    public Long getConventionFinancementId() {
        return conventionFinancementId;
    }

    public void setConventionFinancementId(Long conventionFinancementId) {
        this.conventionFinancementId = conventionFinancementId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public String getNumeroRapport() {
        return numeroRapport;
    }

    public void setNumeroRapport(String numeroRapport) {
        this.numeroRapport = numeroRapport;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeRapport() {
        return typeRapport;
    }

    public void setTypeRapport(String typeRapport) {
        this.typeRapport = typeRapport;
    }

    public LocalDate getPeriodeDebut() {
        return periodeDebut;
    }

    public void setPeriodeDebut(LocalDate periodeDebut) {
        this.periodeDebut = periodeDebut;
    }

    public LocalDate getPeriodeFin() {
        return periodeFin;
    }

    public void setPeriodeFin(LocalDate periodeFin) {
        this.periodeFin = periodeFin;
    }

    public LocalDate getDatePrevueTransmission() {
        return datePrevueTransmission;
    }

    public void setDatePrevueTransmission(LocalDate datePrevueTransmission) {
        this.datePrevueTransmission = datePrevueTransmission;
    }

    public LocalDateTime getDateTransmission() {
        return dateTransmission;
    }

    public void setDateTransmission(LocalDateTime dateTransmission) {
        this.dateTransmission = dateTransmission;
    }

    public BigDecimal getMontantFinancementRecu() {
        return montantFinancementRecu;
    }

    public void setMontantFinancementRecu(BigDecimal montantFinancementRecu) {
        this.montantFinancementRecu = montantFinancementRecu;
    }

    public BigDecimal getMontantDepenses() {
        return montantDepenses;
    }

    public void setMontantDepenses(BigDecimal montantDepenses) {
        this.montantDepenses = montantDepenses;
    }

    public BigDecimal getMontantDepensesEligibles() {
        return montantDepensesEligibles;
    }

    public void setMontantDepensesEligibles(BigDecimal montantDepensesEligibles) {
        this.montantDepensesEligibles = montantDepensesEligibles;
    }

    public BigDecimal getTauxExecutionFinanciere() {
        return tauxExecutionFinanciere;
    }

    public void setTauxExecutionFinanciere(BigDecimal tauxExecutionFinanciere) {
        this.tauxExecutionFinanciere = tauxExecutionFinanciere;
    }

    public String getSyntheseActivites() {
        return syntheseActivites;
    }

    public void setSyntheseActivites(String syntheseActivites) {
        this.syntheseActivites = syntheseActivites;
    }

    public String getResultatsObtenus() {
        return resultatsObtenus;
    }

    public void setResultatsObtenus(String resultatsObtenus) {
        this.resultatsObtenus = resultatsObtenus;
    }

    public String getDifficultesRencontrees() {
        return difficultesRencontrees;
    }

    public void setDifficultesRencontrees(String difficultesRencontrees) {
        this.difficultesRencontrees = difficultesRencontrees;
    }

    public String getRecommandations() {
        return recommandations;
    }

    public void setRecommandations(String recommandations) {
        this.recommandations = recommandations;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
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
