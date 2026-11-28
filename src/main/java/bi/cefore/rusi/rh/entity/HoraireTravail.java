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
 * Horaires travail — table `horaires_travail`.
 */
@Entity
@Table(name = "horaires_travail")
public class HoraireTravail extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "heure_debut_matin")
    private LocalTime heureDebutMatin;

    @Column(name = "heure_fin_matin")
    private LocalTime heureFinMatin;

    @Column(name = "heure_debut_apres_midi")
    private LocalTime heureDebutApresMidi;

    @Column(name = "heure_fin_apres_midi")
    private LocalTime heureFinApresMidi;

    @Column(name = "duree_journaliere")
    private BigDecimal dureeJournaliere;

    @Column(name = "est_flexible", nullable = false)
    private Boolean estFlexible = Boolean.FALSE;

    @Column(name = "date_debut_validite")
    private LocalDate dateDebutValidite;

    @Column(name = "date_fin_validite")
    private LocalDate dateFinValidite;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public LocalTime getHeureDebutMatin() {
        return heureDebutMatin;
    }

    public void setHeureDebutMatin(LocalTime heureDebutMatin) {
        this.heureDebutMatin = heureDebutMatin;
    }

    public LocalTime getHeureFinMatin() {
        return heureFinMatin;
    }

    public void setHeureFinMatin(LocalTime heureFinMatin) {
        this.heureFinMatin = heureFinMatin;
    }

    public LocalTime getHeureDebutApresMidi() {
        return heureDebutApresMidi;
    }

    public void setHeureDebutApresMidi(LocalTime heureDebutApresMidi) {
        this.heureDebutApresMidi = heureDebutApresMidi;
    }

    public LocalTime getHeureFinApresMidi() {
        return heureFinApresMidi;
    }

    public void setHeureFinApresMidi(LocalTime heureFinApresMidi) {
        this.heureFinApresMidi = heureFinApresMidi;
    }

    public BigDecimal getDureeJournaliere() {
        return dureeJournaliere;
    }

    public void setDureeJournaliere(BigDecimal dureeJournaliere) {
        this.dureeJournaliere = dureeJournaliere;
    }

    public Boolean getEstFlexible() {
        return estFlexible;
    }

    public void setEstFlexible(Boolean estFlexible) {
        this.estFlexible = estFlexible;
    }

    public LocalDate getDateDebutValidite() {
        return dateDebutValidite;
    }

    public void setDateDebutValidite(LocalDate dateDebutValidite) {
        this.dateDebutValidite = dateDebutValidite;
    }

    public LocalDate getDateFinValidite() {
        return dateFinValidite;
    }

    public void setDateFinValidite(LocalDate dateFinValidite) {
        this.dateFinValidite = dateFinValidite;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
