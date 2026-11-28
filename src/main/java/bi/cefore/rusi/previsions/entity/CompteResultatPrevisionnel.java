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
 * Comptes résultat prévisionnels — table `comptes_resultat_previsionnels`.
 */
@Entity
@Table(name = "comptes_resultat_previsionnels")
public class CompteResultatPrevisionnel extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "projet_prevision_id")
    private Long projetPrevisionId;

    @Column(name = "version_prevision_id")
    private Long versionPrevisionId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDate dateFin;

    @Column(name = "total_produits", nullable = false)
    private BigDecimal totalProduits = BigDecimal.ZERO;

    @Column(name = "total_charges", nullable = false)
    private BigDecimal totalCharges = BigDecimal.ZERO;

    @Column(name = "resultat_previsionnel", nullable = false)
    private BigDecimal resultatPrevisionnel = BigDecimal.ZERO;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "statut")
    private String statut = "BROUILLON";

    @Column(name = "cree_par")
    private Long creePar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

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

    public Long getVersionPrevisionId() {
        return versionPrevisionId;
    }

    public void setVersionPrevisionId(Long versionPrevisionId) {
        this.versionPrevisionId = versionPrevisionId;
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

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public BigDecimal getTotalProduits() {
        return totalProduits;
    }

    public void setTotalProduits(BigDecimal totalProduits) {
        this.totalProduits = totalProduits;
    }

    public BigDecimal getTotalCharges() {
        return totalCharges;
    }

    public void setTotalCharges(BigDecimal totalCharges) {
        this.totalCharges = totalCharges;
    }

    public BigDecimal getResultatPrevisionnel() {
        return resultatPrevisionnel;
    }

    public void setResultatPrevisionnel(BigDecimal resultatPrevisionnel) {
        this.resultatPrevisionnel = resultatPrevisionnel;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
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
}
