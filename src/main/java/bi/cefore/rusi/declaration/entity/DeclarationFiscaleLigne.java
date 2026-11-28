// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Déclarations fiscales lignes — table `declarations_fiscales_lignes`.
 */
@Entity
@Table(name = "declarations_fiscales_lignes")
public class DeclarationFiscaleLigne extends BaseEntity {

    @Column(name = "declaration_fiscale_id", nullable = false)
    private Long declarationFiscaleId;

    @Column(name = "code_rubrique", nullable = false)
    private String codeRubrique;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "base_imposable", nullable = false)
    private BigDecimal baseImposable = BigDecimal.ZERO;

    @Column(name = "taux_application")
    private BigDecimal tauxApplication;

    @Column(name = "montant_brut", nullable = false)
    private BigDecimal montantBrut = BigDecimal.ZERO;

    @Column(name = "montant_deduction", nullable = false)
    private BigDecimal montantDeduction = BigDecimal.ZERO;

    @Column(name = "montant_net", nullable = false)
    private BigDecimal montantNet = BigDecimal.ZERO;

    @Column(name = "reference_comptable")
    private String referenceComptable;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "ordre_affichage", nullable = false)
    private Integer ordreAffichage = Integer.valueOf(0);

    @Column(name = "observations")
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
