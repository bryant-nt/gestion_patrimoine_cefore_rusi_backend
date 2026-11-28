// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour échéances déclaratives.
 */
public class EcheanceDeclarativeResponse {

    private Long id;
    private Long entiteId;
    private Long organismeId;
    private Long declarationFiscaleId;
    private Long declarationSocialeId;
    private String codeObligation;
    private String libelle;
    private String typeDeclaration;
    private String periodicite;
    private LocalDate periodeDebut;
    private LocalDate periodeFin;
    private LocalDate dateEcheance;
    private LocalDateTime dateRealisation;
    private String statut;
    private Boolean rappelActive;
    private Integer joursAvantRappel;
    private Long responsableId;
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

    public Long getDeclarationFiscaleId() {
        return declarationFiscaleId;
    }

    public void setDeclarationFiscaleId(Long declarationFiscaleId) {
        this.declarationFiscaleId = declarationFiscaleId;
    }

    public Long getDeclarationSocialeId() {
        return declarationSocialeId;
    }

    public void setDeclarationSocialeId(Long declarationSocialeId) {
        this.declarationSocialeId = declarationSocialeId;
    }

    public String getCodeObligation() {
        return codeObligation;
    }

    public void setCodeObligation(String codeObligation) {
        this.codeObligation = codeObligation;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeDeclaration() {
        return typeDeclaration;
    }

    public void setTypeDeclaration(String typeDeclaration) {
        this.typeDeclaration = typeDeclaration;
    }

    public String getPeriodicite() {
        return periodicite;
    }

    public void setPeriodicite(String periodicite) {
        this.periodicite = periodicite;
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

    public LocalDateTime getDateRealisation() {
        return dateRealisation;
    }

    public void setDateRealisation(LocalDateTime dateRealisation) {
        this.dateRealisation = dateRealisation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Boolean getRappelActive() {
        return rappelActive;
    }

    public void setRappelActive(Boolean rappelActive) {
        this.rappelActive = rappelActive;
    }

    public Integer getJoursAvantRappel() {
        return joursAvantRappel;
    }

    public void setJoursAvantRappel(Integer joursAvantRappel) {
        this.joursAvantRappel = joursAvantRappel;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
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
