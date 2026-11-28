// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour règles calcul paie.
 */
public class RegleCalculPaieRequest {

    private Long entiteId;

    @NotNull(message = "Rubrique est obligatoire")
    private Long rubriqueId;

    @NotBlank(message = "Code règle est obligatoire")
    @Size(max = 50)
    private String codeRegle;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    @NotBlank(message = "Formule est obligatoire")
    private String formule;

    private String conditionsApplication;

    private Integer priorite;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @Pattern(regexp = "ACTIVE|INACTIVE|BROUILLON", message = "Valeurs autorisées : ACTIVE, INACTIVE, BROUILLON")
    private String statut;

    private Long creePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getRubriqueId() {
        return rubriqueId;
    }

    public void setRubriqueId(Long rubriqueId) {
        this.rubriqueId = rubriqueId;
    }

    public String getCodeRegle() {
        return codeRegle;
    }

    public void setCodeRegle(String codeRegle) {
        this.codeRegle = codeRegle;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getFormule() {
        return formule;
    }

    public void setFormule(String formule) {
        this.formule = formule;
    }

    public String getConditionsApplication() {
        return conditionsApplication;
    }

    public void setConditionsApplication(String conditionsApplication) {
        this.conditionsApplication = conditionsApplication;
    }

    public Integer getPriorite() {
        return priorite;
    }

    public void setPriorite(Integer priorite) {
        this.priorite = priorite;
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
