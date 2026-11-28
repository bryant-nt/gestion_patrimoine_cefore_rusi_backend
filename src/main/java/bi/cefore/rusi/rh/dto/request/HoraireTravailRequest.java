// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Données reçues du frontend pour horaires travail.
 */
public class HoraireTravailRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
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
