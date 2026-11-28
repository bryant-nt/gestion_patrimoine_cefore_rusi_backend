// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour déclarations fiscales lignes.
 */
public class DeclarationFiscaleLigneRequest {

    @NotNull(message = "Declaration fiscale est obligatoire")
    private Long declarationFiscaleId;

    @NotBlank(message = "Code rubrique est obligatoire")
    @Size(max = 50)
    private String codeRubrique;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private BigDecimal baseImposable;

    private BigDecimal tauxApplication;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantBrut;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantDeduction;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantNet;

    @Size(max = 100)
    private String referenceComptable;

    private Long compteComptableId;

    private Integer ordreAffichage;

    private String observations;

    public Long getDeclarationFiscaleId() {
        return declarationFiscaleId;
    }

    public void setDeclarationFiscaleId(Long declarationFiscaleId) {
        this.declarationFiscaleId = declarationFiscaleId;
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

    public BigDecimal getBaseImposable() {
        return baseImposable;
    }

    public void setBaseImposable(BigDecimal baseImposable) {
        this.baseImposable = baseImposable;
    }

    public BigDecimal getTauxApplication() {
        return tauxApplication;
    }

    public void setTauxApplication(BigDecimal tauxApplication) {
        this.tauxApplication = tauxApplication;
    }

    public BigDecimal getMontantBrut() {
        return montantBrut;
    }

    public void setMontantBrut(BigDecimal montantBrut) {
        this.montantBrut = montantBrut;
    }

    public BigDecimal getMontantDeduction() {
        return montantDeduction;
    }

    public void setMontantDeduction(BigDecimal montantDeduction) {
        this.montantDeduction = montantDeduction;
    }

    public BigDecimal getMontantNet() {
        return montantNet;
    }

    public void setMontantNet(BigDecimal montantNet) {
        this.montantNet = montantNet;
    }

    public String getReferenceComptable() {
        return referenceComptable;
    }

    public void setReferenceComptable(String referenceComptable) {
        this.referenceComptable = referenceComptable;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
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
