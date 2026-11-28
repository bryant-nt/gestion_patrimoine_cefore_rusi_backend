// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Classifications économiques — table `classifications_economiques`.
 */
@Entity
@Table(name = "classifications_economiques")
public class ClassificationEconomique extends BaseEntity {

    @Column(name = "classification_parent_id")
    private Long classificationParentId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "niveau", nullable = false)
    private Integer niveau;

    @Column(name = "type_classification")
    private String typeClassification;

    @Column(name = "description")
    private String description;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "statut")
    private String statut = "ACTIF";

    public Long getClassificationParentId() {
        return classificationParentId;
    }

    public void setClassificationParentId(Long classificationParentId) {
        this.classificationParentId = classificationParentId;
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

    public Integer getNiveau() {
        return niveau;
    }

    public void setNiveau(Integer niveau) {
        this.niveau = niveau;
    }

    public String getTypeClassification() {
        return typeClassification;
    }

    public void setTypeClassification(String typeClassification) {
        this.typeClassification = typeClassification;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
