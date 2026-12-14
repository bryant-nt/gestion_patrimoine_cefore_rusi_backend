// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour rubriques paie.
 */
public class RubriquePaieResponse {

    private Long id;
    private Long entiteId;
    private String code;
    private String libelle;
    private Long categorieRubriqueId;
    private Long modeCalculId;
    private String nature;
    private String formuleCalcul;
    private Boolean estImposable;

    private BigDecimal tauxImposable;
    private Boolean estCotisable;
    private Boolean entreDansBrut;
    private Boolean entreDansNet;
    private Boolean estRecurrente;
    private Integer ordreAffichage;
    private Long compteComptableId;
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

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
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

    public Long getCategorieRubriqueId() {
        return categorieRubriqueId;
    }

    public void setCategorieRubriqueId(Long categorieRubriqueId) {
        this.categorieRubriqueId = categorieRubriqueId;
    }

    public Long getModeCalculId() {
        return modeCalculId;
    }

    public void setModeCalculId(Long modeCalculId) {
        this.modeCalculId = modeCalculId;
    }

    public String getNature() {
        return nature;
    }

    public void setNature(String nature) {
        this.nature = nature;
    }

    public String getFormuleCalcul() {
        return formuleCalcul;
    }

    public void setFormuleCalcul(String formuleCalcul) {
        this.formuleCalcul = formuleCalcul;
    }

    public Boolean getEstImposable() {
        return estImposable;
    }

    public void setEstImposable(Boolean estImposable) {
        this.estImposable = estImposable;
    }

    public Boolean getEstCotisable() {
        return estCotisable;
    }

    public void setEstCotisable(Boolean estCotisable) {
        this.estCotisable = estCotisable;
    }

    public Boolean getEntreDansBrut() {
        return entreDansBrut;
    }

    public void setEntreDansBrut(Boolean entreDansBrut) {
        this.entreDansBrut = entreDansBrut;
    }

    public Boolean getEntreDansNet() {
        return entreDansNet;
    }

    public void setEntreDansNet(Boolean entreDansNet) {
        this.entreDansNet = entreDansNet;
    }

    public Boolean getEstRecurrente() {
        return estRecurrente;
    }

    public void setEstRecurrente(Boolean estRecurrente) {
        this.estRecurrente = estRecurrente;
    }

    public Integer getOrdreAffichage() {
        return ordreAffichage;
    }

    public void setOrdreAffichage(Integer ordreAffichage) {
        this.ordreAffichage = ordreAffichage;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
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

    public BigDecimal getTauxImposable() {
        return tauxImposable;
    }

    public void setTauxImposable(BigDecimal tauxImposable) {
        this.tauxImposable = tauxImposable;
    }
}
