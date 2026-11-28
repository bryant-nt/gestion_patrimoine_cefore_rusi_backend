// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Données renvoyées au frontend pour horaires travail.
 */
public class HoraireTravailResponse {

    private Long id;
    private Long entiteId;
    private String code;
    private String libelle;
    private LocalTime heureDebutMatin;
    private LocalTime heureFinMatin;
    private LocalTime heureDebutApresMidi;
    private LocalTime heureFinApresMidi;
    private BigDecimal dureeJournaliere;
    private Boolean estFlexible;
    private LocalDate dateDebutValidite;
    private LocalDate dateFinValidite;
    private Boolean estActif;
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
