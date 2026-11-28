// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Types contrats — table `types_contrats`.
 */
@Entity
@Table(name = "types_contrats")
public class TypeContrat extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "duree_determinable", nullable = false)
    private Boolean dureeDeterminable = Boolean.FALSE;

    @Column(name = "duree_max_mois")
    private Integer dureeMaxMois;

    @Column(name = "renouvelable", nullable = false)
    private Boolean renouvelable = Boolean.FALSE;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getDureeDeterminable() {
        return dureeDeterminable;
    }

    public void setDureeDeterminable(Boolean dureeDeterminable) {
        this.dureeDeterminable = dureeDeterminable;
    }

    public Integer getDureeMaxMois() {
        return dureeMaxMois;
    }

    public void setDureeMaxMois(Integer dureeMaxMois) {
        this.dureeMaxMois = dureeMaxMois;
    }

    public Boolean getRenouvelable() {
        return renouvelable;
    }

    public void setRenouvelable(Boolean renouvelable) {
        this.renouvelable = renouvelable;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
