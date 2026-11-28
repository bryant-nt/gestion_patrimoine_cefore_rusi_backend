// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Formations personnel — table `formations_personnel`.
 */
@Entity
@Table(name = "formations_personnel")
public class FormationPersonnel extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "intitule_formation", nullable = false)
    private String intituleFormation;

    @Column(name = "domaine")
    private String domaine;

    @Column(name = "organisme_formateur")
    private String organismeFormateur;

    @Column(name = "formateur")
    private String formateur;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "duree_heures")
    private BigDecimal dureeHeures;

    @Column(name = "lieu")
    private String lieu;

    @Column(name = "cout_formation")
    private BigDecimal coutFormation;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "resultat")
    private String resultat;

    @Column(name = "certificat_obtenu", nullable = false)
    private Boolean certificatObtenu = Boolean.FALSE;

    @Column(name = "reference_certificat")
    private String referenceCertificat;

    @Column(name = "document_certificat")
    private String documentCertificat;

    @Column(name = "statut", nullable = false)
    private String statut = "PLANIFIEE";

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
