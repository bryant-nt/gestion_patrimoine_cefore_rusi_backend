// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour formations personnel.
 */
public class FormationPersonnelResponse {

    private Long id;
    private Long entiteId;
    private Long employeId;
    private String intituleFormation;
    private String domaine;
    private String organismeFormateur;
    private String formateur;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private BigDecimal dureeHeures;
    private String lieu;
    private BigDecimal coutFormation;
    private Long deviseId;
    private String resultat;
    private Boolean certificatObtenu;
    private String referenceCertificat;
    private String documentCertificat;
    private String statut;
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

    public String getIntituleFormation() {
        return intituleFormation;
    }

    public void setIntituleFormation(String intituleFormation) {
        this.intituleFormation = intituleFormation;
    }

    public String getDomaine() {
        return domaine;
    }

    public void setDomaine(String domaine) {
        this.domaine = domaine;
    }

    public String getOrganismeFormateur() {
        return organismeFormateur;
    }

    public void setOrganismeFormateur(String organismeFormateur) {
        this.organismeFormateur = organismeFormateur;
    }

    public String getFormateur() {
        return formateur;
    }

    public void setFormateur(String formateur) {
        this.formateur = formateur;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public BigDecimal getDureeHeures() {
        return dureeHeures;
    }

    public void setDureeHeures(BigDecimal dureeHeures) {
        this.dureeHeures = dureeHeures;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public BigDecimal getCoutFormation() {
        return coutFormation;
    }

    public void setCoutFormation(BigDecimal coutFormation) {
        this.coutFormation = coutFormation;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getResultat() {
        return resultat;
    }

    public void setResultat(String resultat) {
        this.resultat = resultat;
    }

    public Boolean getCertificatObtenu() {
        return certificatObtenu;
    }

    public void setCertificatObtenu(Boolean certificatObtenu) {
        this.certificatObtenu = certificatObtenu;
    }

    public String getReferenceCertificat() {
        return referenceCertificat;
    }

    public void setReferenceCertificat(String referenceCertificat) {
        this.referenceCertificat = referenceCertificat;
    }

    public String getDocumentCertificat() {
        return documentCertificat;
    }

    public void setDocumentCertificat(String documentCertificat) {
        this.documentCertificat = documentCertificat;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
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
