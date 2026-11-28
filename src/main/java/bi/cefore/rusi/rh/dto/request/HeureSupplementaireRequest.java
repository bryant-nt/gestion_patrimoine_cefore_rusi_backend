// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Données reçues du frontend pour heures supplémentaires.
 */
public class HeureSupplementaireRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @NotNull(message = "Date travail est obligatoire")
    private LocalDate dateTravail;

    @NotNull(message = "Heure debut est obligatoire")
    private LocalTime heureDebut;

    @NotNull(message = "Heure fin est obligatoire")
    private LocalTime heureFin;

    @NotNull(message = "Nombre heures est obligatoire")
    private BigDecimal nombreHeures;

    private BigDecimal tauxMajoration;

    @NotBlank(message = "Motif est obligatoire")
    private String motif;

    @Size(max = 100)
    private String referenceAutorisation;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantEstime;

    private Long deviseId;

    @Pattern(regexp = "EN_ATTENTE|APPROUVEE|REJETEE|PAYEE|RECUPEREE", message = "Valeurs autorisées : EN_ATTENTE, APPROUVEE, REJETEE, PAYEE, RECUPEREE")
    private String statut;

    private Long autorisePar;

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
