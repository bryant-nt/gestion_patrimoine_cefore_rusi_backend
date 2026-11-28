// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Déclarations sociales lignes — table `declarations_sociales_lignes`.
 */
@Entity
@Table(name = "declarations_sociales_lignes")
public class DeclarationSocialeLigne extends BaseEntity {

    @Column(name = "declaration_sociale_id", nullable = false)
    private Long declarationSocialeId;

    @Column(name = "code_rubrique", nullable = false)
    private String codeRubrique;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "nombre_employes", nullable = false)
    private Integer nombreEmployes = Integer.valueOf(0);

    @Column(name = "base_cotisation", nullable = false)
    private BigDecimal baseCotisation = BigDecimal.ZERO;

    @Column(name = "taux_salarial", nullable = false)
    private BigDecimal tauxSalarial = BigDecimal.ZERO;

    @Column(name = "montant_salarial", nullable = false)
    private BigDecimal montantSalarial = BigDecimal.ZERO;

    @Column(name = "taux_patronal", nullable = false)
    private BigDecimal tauxPatronal = BigDecimal.ZERO;

    @Column(name = "montant_patronal", nullable = false)
    private BigDecimal montantPatronal = BigDecimal.ZERO;

    @Column(name = "montant_total", nullable = false)
    private BigDecimal montantTotal = BigDecimal.ZERO;

    @Column(name = "ordre_affichage", nullable = false)
    private Integer ordreAffichage = Integer.valueOf(0);

    @Column(name = "observations")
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
