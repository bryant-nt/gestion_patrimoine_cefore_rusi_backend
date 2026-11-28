// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour catégories immobilisations.
 */
public class CategorieImmobilisationResponse {

    private Long id;
    private String code;
    private String libelle;
    private Integer dureeAmortissementMois;
    private String methodeAmortissement;
    private Long compteImmobilisationId;
    private Long compteAmortissementId;
    private Long compteChargeId;
    private String statut;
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

    public Integer getDureeAmortissementMois() {
        return dureeAmortissementMois;
    }

    public void setDureeAmortissementMois(Integer dureeAmortissementMois) {
        this.dureeAmortissementMois = dureeAmortissementMois;
    }

    public String getMethodeAmortissement() {
        return methodeAmortissement;
    }

    public void setMethodeAmortissement(String methodeAmortissement) {
        this.methodeAmortissement = methodeAmortissement;
    }

    public Long getCompteImmobilisationId() {
        return compteImmobilisationId;
    }

    public void setCompteImmobilisationId(Long compteImmobilisationId) {
        this.compteImmobilisationId = compteImmobilisationId;
    }

    public Long getCompteAmortissementId() {
        return compteAmortissementId;
    }

    public void setCompteAmortissementId(Long compteAmortissementId) {
        this.compteAmortissementId = compteAmortissementId;
    }

    public Long getCompteChargeId() {
        return compteChargeId;
    }

    public void setCompteChargeId(Long compteChargeId) {
        this.compteChargeId = compteChargeId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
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
