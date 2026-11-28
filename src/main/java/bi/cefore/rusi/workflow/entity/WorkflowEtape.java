// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Workflow étapes — table `workflow_etapes`.
 */
@Entity
@Table(name = "workflow_etapes")
public class WorkflowEtape extends BaseEntity {

    @Column(name = "workflow_id", nullable = false)
    private Long workflowId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "ordre", nullable = false)
    private Integer ordre;

    @Column(name = "type_etape", nullable = false)
    private String typeEtape;

    @Column(name = "mode_traitement")
    private String modeTraitement = "SEQUENTIEL";

    @Column(name = "delai_heures")
    private Integer delaiHeures;

    @Column(name = "est_obligatoire", nullable = false)
    private Boolean estObligatoire = Boolean.TRUE;

    @Column(name = "autorise_rejet", nullable = false)
    private Boolean autoriseRejet = Boolean.TRUE;

    @Column(name = "autorise_retour", nullable = false)
    private Boolean autoriseRetour = Boolean.TRUE;

    @Column(name = "est_active", nullable = false)
    private Boolean estActive = Boolean.TRUE;

    public Long getWorkflowId() {
        return workflowId;
    }

    public void setWorkflowId(Long workflowId) {
        this.workflowId = workflowId;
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

    public Integer getOrdre() {
        return ordre;
    }

    public void setOrdre(Integer ordre) {
        this.ordre = ordre;
    }

    public String getTypeEtape() {
        return typeEtape;
    }

    public void setTypeEtape(String typeEtape) {
        this.typeEtape = typeEtape;
    }

    public String getModeTraitement() {
        return modeTraitement;
    }

    public void setModeTraitement(String modeTraitement) {
        this.modeTraitement = modeTraitement;
    }

    public Integer getDelaiHeures() {
        return delaiHeures;
    }

    public void setDelaiHeures(Integer delaiHeures) {
        this.delaiHeures = delaiHeures;
    }

    public Boolean getEstObligatoire() {
        return estObligatoire;
    }

    public void setEstObligatoire(Boolean estObligatoire) {
        this.estObligatoire = estObligatoire;
    }

    public Boolean getAutoriseRejet() {
        return autoriseRejet;
    }

    public void setAutoriseRejet(Boolean autoriseRejet) {
        this.autoriseRejet = autoriseRejet;
    }

    public Boolean getAutoriseRetour() {
        return autoriseRetour;
    }

    public void setAutoriseRetour(Boolean autoriseRetour) {
        this.autoriseRetour = autoriseRetour;
    }

    public Boolean getEstActive() {
        return estActive;
    }

    public void setEstActive(Boolean estActive) {
        this.estActive = estActive;
    }
}
