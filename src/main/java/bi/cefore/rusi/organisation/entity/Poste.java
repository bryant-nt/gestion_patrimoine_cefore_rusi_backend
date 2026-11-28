// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Postes — table `postes`.
 */
@Entity
@Table(name = "postes")
public class Poste extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "niveau_hierarchique")
    private Integer niveauHierarchique;

    @Column(name = "est_responsable", nullable = false)
    private Boolean estResponsable = Boolean.FALSE;

    @Column(name = "statut")
    private String statut = "ACTIF";

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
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

    public Integer getNiveauHierarchique() {
        return niveauHierarchique;
    }

    public void setNiveauHierarchique(Integer niveauHierarchique) {
        this.niveauHierarchique = niveauHierarchique;
    }

    public Boolean getEstResponsable() {
        return estResponsable;
    }

    public void setEstResponsable(Boolean estResponsable) {
        this.estResponsable = estResponsable;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
