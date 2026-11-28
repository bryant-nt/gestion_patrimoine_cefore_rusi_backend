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
 * Plans financement — table `plans_financement`.
 */
@Entity
@Table(name = "plans_financement")
public class PlanFinancement extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "projet_prevision_id", nullable = false)
    private Long projetPrevisionId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "montant_total_projet", nullable = false)
    private BigDecimal montantTotalProjet;

    @Column(name = "montant_total_financement", nullable = false)
    private BigDecimal montantTotalFinancement = BigDecimal.ZERO;

    @Column(name = "montant_ecart", nullable = false)
    private BigDecimal montantEcart = BigDecimal.ZERO;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "date_elaboration", nullable = false)
    private LocalDate dateElaboration;

    @Column(name = "statut")
    private String statut = "BROUILLON";

    @Column(name = "cree_par")
    private Long creePar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    @Column(name = "numero_version", nullable = false)
    private Integer numeroVersion = Integer.valueOf(1);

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
