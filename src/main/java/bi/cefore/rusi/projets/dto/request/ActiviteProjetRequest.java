// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour activités projet.
 */
public class ActiviteProjetRequest {

    private Long entiteId;

    @NotNull(message = "Projet est obligatoire")
    private Long projetId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private String description;

    private String resultatAttendu;

    @Size(max = 200)
    private String indicateur;

    private BigDecimal cible;

    private BigDecimal realisation;

    private Long uniteMesureId;

    private LocalDate dateDebutPrevue;

    private LocalDate dateFinPrevue;

    private LocalDate dateDebutReelle;

    private LocalDate dateFinReelle;

    private BigDecimal budgetPrevu;

    private BigDecimal budgetExecute;

    private Long responsableId;

    @Size(max = 30)
    private String statut;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getResultatAttendu() {
        return resultatAttendu;
    }

    public void setResultatAttendu(String resultatAttendu) {
        this.resultatAttendu = resultatAttendu;
    }

    public String getIndicateur() {
        return indicateur;
    }

    public void setIndicateur(String indicateur) {
        this.indicateur = indicateur;
    }

    public BigDecimal getCible() {
        return cible;
    }

    public void setCible(BigDecimal cible) {
        this.cible = cible;
    }

    public BigDecimal getRealisation() {
        return realisation;
    }

    public void setRealisation(BigDecimal realisation) {
        this.realisation = realisation;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public LocalDate getDateDebutPrevue() {
        return dateDebutPrevue;
    }

    public void setDateDebutPrevue(LocalDate dateDebutPrevue) {
        this.dateDebutPrevue = dateDebutPrevue;
    }

    public LocalDate getDateFinPrevue() {
        return dateFinPrevue;
    }

    public void setDateFinPrevue(LocalDate dateFinPrevue) {
        this.dateFinPrevue = dateFinPrevue;
    }

    public LocalDate getDateDebutReelle() {
        return dateDebutReelle;
    }

    public void setDateDebutReelle(LocalDate dateDebutReelle) {
        this.dateDebutReelle = dateDebutReelle;
    }

    public LocalDate getDateFinReelle() {
        return dateFinReelle;
    }

    public void setDateFinReelle(LocalDate dateFinReelle) {
        this.dateFinReelle = dateFinReelle;
    }

    public BigDecimal getBudgetPrevu() {
        return budgetPrevu;
    }

    public void setBudgetPrevu(BigDecimal budgetPrevu) {
        this.budgetPrevu = budgetPrevu;
    }

    public BigDecimal getBudgetExecute() {
        return budgetExecute;
    }

    public void setBudgetExecute(BigDecimal budgetExecute) {
        this.budgetExecute = budgetExecute;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
