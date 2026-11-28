// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Rubriques résultat — table `rubriques_resultat`.
 */
@Entity
@Table(name = "rubriques_resultat")
public class RubriqueResultat extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_rubrique", nullable = false)
    private String typeRubrique;

    @Column(name = "description")
    private String description;

    @Column(name = "rubrique_parent_id")
    private Long rubriqueParentId;

    @Column(name = "ordre_affichage", nullable = false)
    private Integer ordreAffichage = Integer.valueOf(0);

    @Column(name = "est_calculable", nullable = false)
    private Boolean estCalculable = Boolean.TRUE;

    @Column(name = "est_active", nullable = false)
    private Boolean estActive = Boolean.TRUE;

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

    public String getTypeRubrique() {
        return typeRubrique;
    }

    public void setTypeRubrique(String typeRubrique) {
        this.typeRubrique = typeRubrique;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getRubriqueParentId() {
        return rubriqueParentId;
    }

    public void setRubriqueParentId(Long rubriqueParentId) {
        this.rubriqueParentId = rubriqueParentId;
    }

    public Integer getOrdreAffichage() {
        return ordreAffichage;
    }

    public void setOrdreAffichage(Integer ordreAffichage) {
        this.ordreAffichage = ordreAffichage;
    }

    public Boolean getEstCalculable() {
        return estCalculable;
    }

    public void setEstCalculable(Boolean estCalculable) {
        this.estCalculable = estCalculable;
    }

    public Boolean getEstActive() {
        return estActive;
    }

    public void setEstActive(Boolean estActive) {
        this.estActive = estActive;
    }
}
