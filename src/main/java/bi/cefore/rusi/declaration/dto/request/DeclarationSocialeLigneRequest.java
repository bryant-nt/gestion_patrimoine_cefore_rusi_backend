// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour déclarations sociales lignes.
 */
public class DeclarationSocialeLigneRequest {

    @NotNull(message = "Declaration sociale est obligatoire")
    private Long declarationSocialeId;

    @NotBlank(message = "Code rubrique est obligatoire")
    @Size(max = 50)
    private String codeRubrique;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private Integer nombreEmployes;

    private BigDecimal baseCotisation;

    private BigDecimal tauxSalarial;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantSalarial;

    private BigDecimal tauxPatronal;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPatronal;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTotal;

    private Integer ordreAffichage;

    private String observations;

    public Long getDeclarationSocialeId() {
        return declarationSocialeId;
    }

    public void setDeclarationSocialeId(Long declarationSocialeId) {
        this.declarationSocialeId = declarationSocialeId;
    }

    public String getCodeRubrique() {
        return codeRubrique;
    }

    public void setCodeRubrique(String codeRubrique) {
        this.codeRubrique = codeRubrique;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Integer getNombreEmployes() {
        return nombreEmployes;
    }

    public void setNombreEmployes(Integer nombreEmployes) {
        this.nombreEmployes = nombreEmployes;
    }

    public BigDecimal getBaseCotisation() {
        return baseCotisation;
    }

    public void setBaseCotisation(BigDecimal baseCotisation) {
        this.baseCotisation = baseCotisation;
    }

    public BigDecimal getTauxSalarial() {
        return tauxSalarial;
    }

    public void setTauxSalarial(BigDecimal tauxSalarial) {
        this.tauxSalarial = tauxSalarial;
    }

    public BigDecimal getMontantSalarial() {
        return montantSalarial;
    }

    public void setMontantSalarial(BigDecimal montantSalarial) {
        this.montantSalarial = montantSalarial;
    }

    public BigDecimal getTauxPatronal() {
        return tauxPatronal;
    }

    public void setTauxPatronal(BigDecimal tauxPatronal) {
        this.tauxPatronal = tauxPatronal;
    }

    public BigDecimal getMontantPatronal() {
        return montantPatronal;
    }

    public void setMontantPatronal(BigDecimal montantPatronal) {
        this.montantPatronal = montantPatronal;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public Integer getOrdreAffichage() {
        return ordreAffichage;
    }

    public void setOrdreAffichage(Integer ordreAffichage) {
        this.ordreAffichage = ordreAffichage;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}
