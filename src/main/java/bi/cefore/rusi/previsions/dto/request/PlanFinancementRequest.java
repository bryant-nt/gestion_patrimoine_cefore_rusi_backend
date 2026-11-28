// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour plans financement.
 */
public class PlanFinancementRequest {

    private Long entiteId;

    @NotNull(message = "Projet prévision est obligatoire")
    private Long projetPrevisionId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private String description;

    @NotNull(message = "Montant total projet est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTotalProjet;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTotalFinancement;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantEcart;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    @NotNull(message = "Date elaboration est obligatoire")
    private LocalDate dateElaboration;

    @Size(max = 30)
    private String statut;

    private Long creePar;

    private Long validePar;

    private LocalDateTime dateValidation;

    private Integer numeroVersion;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getProjetPrevisionId() {
        return projetPrevisionId;
    }

    public void setProjetPrevisionId(Long projetPrevisionId) {
        this.projetPrevisionId = projetPrevisionId;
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

    public BigDecimal getMontantTotalProjet() {
        return montantTotalProjet;
    }

    public void setMontantTotalProjet(BigDecimal montantTotalProjet) {
        this.montantTotalProjet = montantTotalProjet;
    }

    public BigDecimal getMontantTotalFinancement() {
        return montantTotalFinancement;
    }

    public void setMontantTotalFinancement(BigDecimal montantTotalFinancement) {
        this.montantTotalFinancement = montantTotalFinancement;
    }

    public BigDecimal getMontantEcart() {
        return montantEcart;
    }

    public void setMontantEcart(BigDecimal montantEcart) {
        this.montantEcart = montantEcart;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDateElaboration() {
        return dateElaboration;
    }

    public void setDateElaboration(LocalDate dateElaboration) {
        this.dateElaboration = dateElaboration;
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

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public Integer getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(Integer numeroVersion) {
        this.numeroVersion = numeroVersion;
    }
}
