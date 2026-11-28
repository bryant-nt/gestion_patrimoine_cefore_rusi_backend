// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Heures supplémentaires — table `heures_supplementaires`.
 */
@Entity
@Table(name = "heures_supplementaires")
public class HeureSupplementaire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "date_travail", nullable = false)
    private LocalDate dateTravail;

    @Column(name = "heure_debut", nullable = false)
    private LocalTime heureDebut;

    @Column(name = "heure_fin", nullable = false)
    private LocalTime heureFin;

    @Column(name = "nombre_heures", nullable = false)
    private BigDecimal nombreHeures;

    @Column(name = "taux_majoration")
    private BigDecimal tauxMajoration;

    @Column(name = "motif", nullable = false)
    private String motif;

    @Column(name = "reference_autorisation")
    private String referenceAutorisation;

    @Column(name = "montant_estime")
    private BigDecimal montantEstime;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "statut", nullable = false)
    private String statut = "EN_ATTENTE";

    @Column(name = "autorise_par")
    private Long autorisePar;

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

    public LocalDate getDateTravail() {
        return dateTravail;
    }

    public void setDateTravail(LocalDate dateTravail) {
        this.dateTravail = dateTravail;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }

    public BigDecimal getNombreHeures() {
        return nombreHeures;
    }

    public void setNombreHeures(BigDecimal nombreHeures) {
        this.nombreHeures = nombreHeures;
    }

    public BigDecimal getTauxMajoration() {
        return tauxMajoration;
    }

    public void setTauxMajoration(BigDecimal tauxMajoration) {
        this.tauxMajoration = tauxMajoration;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getReferenceAutorisation() {
        return referenceAutorisation;
    }

    public void setReferenceAutorisation(String referenceAutorisation) {
        this.referenceAutorisation = referenceAutorisation;
    }

    public BigDecimal getMontantEstime() {
        return montantEstime;
    }

    public void setMontantEstime(BigDecimal montantEstime) {
        this.montantEstime = montantEstime;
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

    public Long getAutorisePar() {
        return autorisePar;
    }

    public void setAutorisePar(Long autorisePar) {
        this.autorisePar = autorisePar;
    }

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }
}
