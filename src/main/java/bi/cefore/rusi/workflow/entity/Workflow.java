// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Workflows — table `workflows`.
 */
@Entity
@Table(name = "workflows")
public class Workflow extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "module_concerne", nullable = false)
    private String moduleConcerne;

    @Column(name = "type_objet", nullable = false)
    private String typeObjet;

    @Column(name = "est_automatique", nullable = false)
    private Boolean estAutomatique = Boolean.FALSE;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

    @Column(name = "cree_par")
    private Long creePar;

    @Column(name = "numero_version", nullable = false)
    private Integer numeroVersion = Integer.valueOf(1);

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

    public String getModuleConcerne() {
        return moduleConcerne;
    }

    public void setModuleConcerne(String moduleConcerne) {
        this.moduleConcerne = moduleConcerne;
    }

    public String getTypeObjet() {
        return typeObjet;
    }

    public void setTypeObjet(String typeObjet) {
        this.typeObjet = typeObjet;
    }

    public Boolean getEstAutomatique() {
        return estAutomatique;
    }

    public void setEstAutomatique(Boolean estAutomatique) {
        this.estAutomatique = estAutomatique;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }

    public Integer getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(Integer numeroVersion) {
        this.numeroVersion = numeroVersion;
    }
}
