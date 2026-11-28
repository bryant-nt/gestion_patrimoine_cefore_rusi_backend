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
 * Investissements — table `investissements`.
 */
@Entity
@Table(name = "investissements")
public class Investissement extends BaseEntity {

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

    @Column(name = "categorie_cout_id")
    private Long categorieCoutId;

    @Column(name = "quantite", nullable = false)
    private BigDecimal quantite = new BigDecimal("1");

    @Column(name = "cout_unitaire", nullable = false)
    private BigDecimal coutUnitaire;

    @Column(name = "cout_total", nullable = false)
    private BigDecimal coutTotal;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "date_acquisition_prevue")
    private LocalDate dateAcquisitionPrevue;

    @Column(name = "duree_utilisation")
    private Integer dureeUtilisation;

    @Column(name = "valeur_residuelle", nullable = false)
    private BigDecimal valeurResiduelle = BigDecimal.ZERO;

    @Column(name = "responsable_id")
    private Long responsableId;

    @Column(name = "statut")
    private String statut = "PREVU";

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

    public Long getCategorieCoutId() {
        return categorieCoutId;
    }

    public void setCategorieCoutId(Long categorieCoutId) {
        this.categorieCoutId = categorieCoutId;
    }

    public BigDecimal getQuantite() {
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getCoutUnitaire() {
        return coutUnitaire;
    }

    public void setCoutUnitaire(BigDecimal coutUnitaire) {
        this.coutUnitaire = coutUnitaire;
    }

    public BigDecimal getCoutTotal() {
        return coutTotal;
    }

    public void setCoutTotal(BigDecimal coutTotal) {
        this.coutTotal = coutTotal;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDateAcquisitionPrevue() {
        return dateAcquisitionPrevue;
    }

    public void setDateAcquisitionPrevue(LocalDate dateAcquisitionPrevue) {
        this.dateAcquisitionPrevue = dateAcquisitionPrevue;
    }

    public Integer getDureeUtilisation() {
        return dureeUtilisation;
    }

    public void setDureeUtilisation(Integer dureeUtilisation) {
        this.dureeUtilisation = dureeUtilisation;
    }

    public BigDecimal getValeurResiduelle() {
        return valeurResiduelle;
    }

    public void setValeurResiduelle(BigDecimal valeurResiduelle) {
        this.valeurResiduelle = valeurResiduelle;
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
