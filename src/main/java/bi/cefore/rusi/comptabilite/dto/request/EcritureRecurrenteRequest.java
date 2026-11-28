// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour écritures récurrentes.
 */
public class EcritureRecurrenteRequest {

    private Long entiteId;

    private Long modeleEcritureId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    @NotBlank(message = "Periodicite est obligatoire")
    @Size(max = 30)
    private String periodicite;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    private LocalDate prochaineExecution;

    private LocalDateTime derniereExecution;

    @Size(max = 30)
    private String statut;

    private Long creePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getModeleEcritureId() {
        return modeleEcritureId;
    }

    public void setModeleEcritureId(Long modeleEcritureId) {
        this.modeleEcritureId = modeleEcritureId;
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

    public String getPeriodicite() {
        return periodicite;
    }

    public void setPeriodicite(String periodicite) {
        this.periodicite = periodicite;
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

    public LocalDate getProchaineExecution() {
        return prochaineExecution;
    }

    public void setProchaineExecution(LocalDate prochaineExecution) {
        this.prochaineExecution = prochaineExecution;
    }

    public LocalDateTime getDerniereExecution() {
        return derniereExecution;
    }

    public void setDerniereExecution(LocalDateTime derniereExecution) {
        this.derniereExecution = derniereExecution;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }
}
