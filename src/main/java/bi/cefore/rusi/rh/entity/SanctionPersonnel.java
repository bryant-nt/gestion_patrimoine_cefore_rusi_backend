// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Sanctions personnel — table `sanctions_personnel`.
 */
@Entity
@Table(name = "sanctions_personnel")
public class SanctionPersonnel extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "reference_sanction", nullable = false)
    private String referenceSanction;

    @Column(name = "type_sanction", nullable = false)
    private String typeSanction;

    @Column(name = "date_faits")
    private LocalDate dateFaits;

    @Column(name = "date_sanction", nullable = false)
    private LocalDate dateSanction;

    @Column(name = "motif", nullable = false)
    private String motif;

    @Column(name = "duree_jours")
    private Integer dureeJours;

    @Column(name = "date_debut_effet")
    private LocalDate dateDebutEffet;

    @Column(name = "date_fin_effet")
    private LocalDate dateFinEffet;

    @Column(name = "autorite_decision")
    private String autoriteDecision;

    @Column(name = "document_decision")
    private String documentDecision;

    @Column(name = "statut", nullable = false)
    private String statut = "PROPOSEE";

    @Column(name = "enregistre_par")
    private Long enregistrePar;

    @Column(name = "approuve_par")
    private Long approuvePar;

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

    public String getReferenceSanction() {
        return referenceSanction;
    }

    public void setReferenceSanction(String referenceSanction) {
        this.referenceSanction = referenceSanction;
    }

    public String getTypeSanction() {
        return typeSanction;
    }

    public void setTypeSanction(String typeSanction) {
        this.typeSanction = typeSanction;
    }

    public LocalDate getDateFaits() {
        return dateFaits;
    }

    public void setDateFaits(LocalDate dateFaits) {
        this.dateFaits = dateFaits;
    }

    public LocalDate getDateSanction() {
        return dateSanction;
    }

    public void setDateSanction(LocalDate dateSanction) {
        this.dateSanction = dateSanction;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Integer getDureeJours() {
        return dureeJours;
    }

    public void setDureeJours(Integer dureeJours) {
        this.dureeJours = dureeJours;
    }

    public LocalDate getDateDebutEffet() {
        return dateDebutEffet;
    }

    public void setDateDebutEffet(LocalDate dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
    }

    public LocalDate getDateFinEffet() {
        return dateFinEffet;
    }

    public void setDateFinEffet(LocalDate dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }

    public String getAutoriteDecision() {
        return autoriteDecision;
    }

    public void setAutoriteDecision(String autoriteDecision) {
        this.autoriteDecision = autoriteDecision;
    }

    public String getDocumentDecision() {
        return documentDecision;
    }

    public void setDocumentDecision(String documentDecision) {
        this.documentDecision = documentDecision;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getEnregistrePar() {
        return enregistrePar;
    }

    public void setEnregistrePar(Long enregistrePar) {
        this.enregistrePar = enregistrePar;
    }

    public Long getApprouvePar() {
        return approuvePar;
    }

    public void setApprouvePar(Long approuvePar) {
        this.approuvePar = approuvePar;
    }
}
