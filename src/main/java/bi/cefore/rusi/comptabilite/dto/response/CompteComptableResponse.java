// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour comptes comptables.
 */
public class CompteComptableResponse {

    private Long id;
    private Long planComptableId;
    private Long compteParentId;
    private String numeroCompte;
    private String libelle;
    private String classe;
    private String typeCompte;
    private String natureSolde;
    private Boolean accepteEcriture;
    private Boolean exigeTiers;
    private Boolean exigeAnalytique;
    private Boolean estCollectif;
    private Boolean estActif;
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

    public Long getPlanComptableId() {
        return planComptableId;
    }

    public void setPlanComptableId(Long planComptableId) {
        this.planComptableId = planComptableId;
    }

    public Long getCompteParentId() {
        return compteParentId;
    }

    public void setCompteParentId(Long compteParentId) {
        this.compteParentId = compteParentId;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }

    public void setNumeroCompte(String numeroCompte) {
        this.numeroCompte = numeroCompte;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public String getTypeCompte() {
        return typeCompte;
    }

    public void setTypeCompte(String typeCompte) {
        this.typeCompte = typeCompte;
    }

    public String getNatureSolde() {
        return natureSolde;
    }

    public void setNatureSolde(String natureSolde) {
        this.natureSolde = natureSolde;
    }

    public Boolean getAccepteEcriture() {
        return accepteEcriture;
    }

    public void setAccepteEcriture(Boolean accepteEcriture) {
        this.accepteEcriture = accepteEcriture;
    }

    public Boolean getExigeTiers() {
        return exigeTiers;
    }

    public void setExigeTiers(Boolean exigeTiers) {
        this.exigeTiers = exigeTiers;
    }

    public Boolean getExigeAnalytique() {
        return exigeAnalytique;
    }

    public void setExigeAnalytique(Boolean exigeAnalytique) {
        this.exigeAnalytique = exigeAnalytique;
    }

    public Boolean getEstCollectif() {
        return estCollectif;
    }

    public void setEstCollectif(Boolean estCollectif) {
        this.estCollectif = estCollectif;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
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
