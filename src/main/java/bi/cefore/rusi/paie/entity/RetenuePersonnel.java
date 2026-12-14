// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Retenues personnel — table `retenues_personnel`.
 */
@Entity
@Table(name = "retenues_personnel")
public class RetenuePersonnel extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "rubrique_id", nullable = false)
    private Long rubriqueId;

    @Column(name = "periode_paie_id")
    private Long periodePaieId;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "taux_base")
    private BigDecimal tauxBase;

    @Column(name = "est_recurrente")
    private Boolean estRecurrente = Boolean.FALSE;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "date_application", nullable = false)
    private LocalDate dateApplication;

    @Column(name = "motif")
    private String motif;

    @Column(name = "reference_document")
    private String referenceDocument;

    @Column(name = "statut", nullable = false)
    private String statut = "EN_ATTENTE";

    @Column(name = "valide_par")
    private Long validePar;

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

    public Long getRubriqueId() {
        return rubriqueId;
    }

    public void setRubriqueId(Long rubriqueId) {
        this.rubriqueId = rubriqueId;
    }

    public Long getPeriodePaieId() {
        return periodePaieId;
    }

    public void setPeriodePaieId(Long periodePaieId) {
        this.periodePaieId = periodePaieId;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDateApplication() {
        return dateApplication;
    }

    public void setDateApplication(LocalDate dateApplication) {
        this.dateApplication = dateApplication;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getReferenceDocument() {
        return referenceDocument;
    }

    public void setReferenceDocument(String referenceDocument) {
        this.referenceDocument = referenceDocument;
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

    public BigDecimal getTauxBase() {
        return tauxBase;
    }

    public void setTauxBase(BigDecimal tauxBase) {
        this.tauxBase = tauxBase;
    }

    public Boolean getEstRecurrente() {
        return estRecurrente;
    }

    public void setEstRecurrente(Boolean estRecurrente) {
        this.estRecurrente = estRecurrente;
    }
}
