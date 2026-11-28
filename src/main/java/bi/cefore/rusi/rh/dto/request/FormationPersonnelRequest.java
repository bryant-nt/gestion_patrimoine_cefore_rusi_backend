// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour formations personnel.
 */
public class FormationPersonnelRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @NotBlank(message = "Intitule formation est obligatoire")
    @Size(max = 200)
    private String intituleFormation;

    @Size(max = 150)
    private String domaine;

    @Size(max = 200)
    private String organismeFormateur;

    @Size(max = 150)
    private String formateur;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    private BigDecimal dureeHeures;

    @Size(max = 200)
    private String lieu;

    private BigDecimal coutFormation;

    private Long deviseId;

    @Size(max = 150)
    private String resultat;

    private Boolean certificatObtenu;

    @Size(max = 150)
    private String referenceCertificat;

    @Size(max = 500)
    private String documentCertificat;

    @Pattern(regexp = "PLANIFIEE|EN_COURS|TERMINEE|ANNULEE", message = "Valeurs autorisées : PLANIFIEE, EN_COURS, TERMINEE, ANNULEE")
    private String statut;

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
}
