// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Plans trésorerie prévisionnels lignes — table `plans_tresorerie_previsionnels_lignes`.
 */
@Entity
@Table(name = "plans_tresorerie_previsionnels_lignes")
public class PlanTresoreriePrevisionnelLigne extends BaseEntity {

    @Column(name = "plan_tresorerie_id", nullable = false)
    private Long planTresorerieId;

    @Column(name = "rubrique_tresorerie_id", nullable = false)
    private Long rubriqueTresorerieId;

    @Column(name = "date_prevue", nullable = false)
    private LocalDate datePrevue;

    @Column(name = "type_mouvement", nullable = false)
    private String typeMouvement;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "montant_prevu", nullable = false)
    private BigDecimal montantPrevu;

    @Column(name = "montant_realise", nullable = false)
    private BigDecimal montantRealise = BigDecimal.ZERO;

    @Column(name = "ecart", nullable = false)
    private BigDecimal ecart = BigDecimal.ZERO;

    @Column(name = "reference_operation")
    private String referenceOperation;

    @Column(name = "observation")
    private String observation;

    @Column(name = "ordre_affichage", nullable = false)
    private Integer ordreAffichage = Integer.valueOf(0);

    public Long getPlanTresorerieId() {
        return planTresorerieId;
    }

    public void setPlanTresorerieId(Long planTresorerieId) {
        this.planTresorerieId = planTresorerieId;
    }

    public Long getRubriqueTresorerieId() {
        return rubriqueTresorerieId;
    }

    public void setRubriqueTresorerieId(Long rubriqueTresorerieId) {
        this.rubriqueTresorerieId = rubriqueTresorerieId;
    }

    public LocalDate getDatePrevue() {
        return datePrevue;
    }

    public void setDatePrevue(LocalDate datePrevue) {
        this.datePrevue = datePrevue;
    }

    public String getTypeMouvement() {
        return typeMouvement;
    }

    public void setTypeMouvement(String typeMouvement) {
        this.typeMouvement = typeMouvement;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public BigDecimal getMontantPrevu() {
        return montantPrevu;
    }

    public void setMontantPrevu(BigDecimal montantPrevu) {
        this.montantPrevu = montantPrevu;
    }

    public BigDecimal getMontantRealise() {
        return montantRealise;
    }

    public void setMontantRealise(BigDecimal montantRealise) {
        this.montantRealise = montantRealise;
    }

    public BigDecimal getEcart() {
        return ecart;
    }

    public void setEcart(BigDecimal ecart) {
        this.ecart = ecart;
    }

    public String getReferenceOperation() {
        return referenceOperation;
    }

    public void setReferenceOperation(String referenceOperation) {
        this.referenceOperation = referenceOperation;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public Integer getOrdreAffichage() {
        return ordreAffichage;
    }

    public void setOrdreAffichage(Integer ordreAffichage) {
        this.ordreAffichage = ordreAffichage;
    }
}
