// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour déclarations sociales.
 */
public class DeclarationSocialeResponse {

    private Long id;
    private Long entiteId;
    private Long organismeId;
    private Long exerciceComptableId;
    private Long periodePaieId;
    private String codeDeclaration;
    private String numeroDeclaration;
    private String typeDeclaration;
    private LocalDate dateDeclaration;
    private LocalDate periodeDebut;
    private LocalDate periodeFin;
    private LocalDate dateEcheance;
    private Integer nombreEmployes;
    private BigDecimal masseSalariale;
    private BigDecimal totalBaseCotisation;
    private BigDecimal totalPartSalariale;
    private BigDecimal totalPartPatronale;
    private BigDecimal totalPenalites;
    private BigDecimal montantTotal;
    private BigDecimal montantPaye;
    private BigDecimal montantRestant;
    private Long deviseId;
    private String statut;
    private String referenceDepot;
    private LocalDateTime dateTransmission;
    private String fichierDeclaration;
    private String preuveDepot;
    private Long prepareePar;
    private Long valideePar;
    private LocalDateTime dateValidation;
    private String observations;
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

    public Long getOrganismeId() {
        return organismeId;
    }

    public void setOrganismeId(Long organismeId) {
        this.organismeId = organismeId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getPeriodePaieId() {
        return periodePaieId;
    }

    public void setPeriodePaieId(Long periodePaieId) {
        this.periodePaieId = periodePaieId;
    }

    public String getCodeDeclaration() {
        return codeDeclaration;
    }

    public void setCodeDeclaration(String codeDeclaration) {
        this.codeDeclaration = codeDeclaration;
    }

    public String getNumeroDeclaration() {
        return numeroDeclaration;
    }

    public void setNumeroDeclaration(String numeroDeclaration) {
        this.numeroDeclaration = numeroDeclaration;
    }

    public String getTypeDeclaration() {
        return typeDeclaration;
    }

    public void setTypeDeclaration(String typeDeclaration) {
        this.typeDeclaration = typeDeclaration;
    }

    public LocalDate getDateDeclaration() {
        return dateDeclaration;
    }

    public void setDateDeclaration(LocalDate dateDeclaration) {
        this.dateDeclaration = dateDeclaration;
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

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public Integer getNombreEmployes() {
        return nombreEmployes;
    }

    public void setNombreEmployes(Integer nombreEmployes) {
        this.nombreEmployes = nombreEmployes;
    }

    public BigDecimal getMasseSalariale() {
        return masseSalariale;
    }

    public void setMasseSalariale(BigDecimal masseSalariale) {
        this.masseSalariale = masseSalariale;
    }

    public BigDecimal getTotalBaseCotisation() {
        return totalBaseCotisation;
    }

    public void setTotalBaseCotisation(BigDecimal totalBaseCotisation) {
        this.totalBaseCotisation = totalBaseCotisation;
    }

    public BigDecimal getTotalPartSalariale() {
        return totalPartSalariale;
    }

    public void setTotalPartSalariale(BigDecimal totalPartSalariale) {
        this.totalPartSalariale = totalPartSalariale;
    }

    public BigDecimal getTotalPartPatronale() {
        return totalPartPatronale;
    }

    public void setTotalPartPatronale(BigDecimal totalPartPatronale) {
        this.totalPartPatronale = totalPartPatronale;
    }

    public BigDecimal getTotalPenalites() {
        return totalPenalites;
    }

    public void setTotalPenalites(BigDecimal totalPenalites) {
        this.totalPenalites = totalPenalites;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public BigDecimal getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(BigDecimal montantPaye) {
        this.montantPaye = montantPaye;
    }

    public BigDecimal getMontantRestant() {
        return montantRestant;
    }

    public void setMontantRestant(BigDecimal montantRestant) {
        this.montantRestant = montantRestant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getReferenceDepot() {
        return referenceDepot;
    }

    public void setReferenceDepot(String referenceDepot) {
        this.referenceDepot = referenceDepot;
    }

    public LocalDateTime getDateTransmission() {
        return dateTransmission;
    }

    public void setDateTransmission(LocalDateTime dateTransmission) {
        this.dateTransmission = dateTransmission;
    }

    public String getFichierDeclaration() {
        return fichierDeclaration;
    }

    public void setFichierDeclaration(String fichierDeclaration) {
        this.fichierDeclaration = fichierDeclaration;
    }

    public String getPreuveDepot() {
        return preuveDepot;
    }

    public void setPreuveDepot(String preuveDepot) {
        this.preuveDepot = preuveDepot;
    }

    public Long getPrepareePar() {
        return prepareePar;
    }

    public void setPrepareePar(Long prepareePar) {
        this.prepareePar = prepareePar;
    }

    public Long getValideePar() {
        return valideePar;
    }

    public void setValideePar(Long valideePar) {
        this.valideePar = valideePar;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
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
