// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Types absences — table `types_absences`.
 */
@Entity
@Table(name = "types_absences")
public class TypeAbsence extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "justificatif_obligatoire", nullable = false)
    private Boolean justificatifObligatoire = Boolean.FALSE;

    @Column(name = "impacte_paie", nullable = false)
    private Boolean impactePaie = Boolean.FALSE;

    @Column(name = "est_remuneree", nullable = false)
    private Boolean estRemuneree = Boolean.FALSE;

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

    public Boolean getJustificatifObligatoire() {
        return justificatifObligatoire;
    }

    public void setJustificatifObligatoire(Boolean justificatifObligatoire) {
        this.justificatifObligatoire = justificatifObligatoire;
    }

    public Boolean getImpactePaie() {
        return impactePaie;
    }

    public void setImpactePaie(Boolean impactePaie) {
        this.impactePaie = impactePaie;
    }

    public Boolean getEstRemuneree() {
        return estRemuneree;
    }

    public void setEstRemuneree(Boolean estRemuneree) {
        this.estRemuneree = estRemuneree;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
