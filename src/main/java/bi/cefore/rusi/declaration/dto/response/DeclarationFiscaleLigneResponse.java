// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour déclarations fiscales lignes.
 */
public class DeclarationFiscaleLigneResponse {

    private Long id;
    private Long declarationFiscaleId;
    private String codeRubrique;
    private String libelle;
    private BigDecimal baseImposable;
    private BigDecimal tauxApplication;
    private BigDecimal montantBrut;
    private BigDecimal montantDeduction;
    private BigDecimal montantNet;
    private String referenceComptable;
    private Long compteComptableId;
    private Integer ordreAffichage;
    private String observations;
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
