// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Workflow affectations — table `workflow_affectations`.
 */
@Entity
@Table(name = "workflow_affectations")
public class WorkflowAffectation extends BaseEntity {

    @Column(name = "workflow_etape_id", nullable = false)
    private Long workflowEtapeId;

    @Column(name = "utilisateur_id")
    private Long utilisateurId;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "role_id")
    private Long roleId;

    @Column(name = "type_affectation", nullable = false)
    private String typeAffectation;

    @Column(name = "est_responsable", nullable = false)
    private Boolean estResponsable = Boolean.FALSE;

    @Column(name = "est_obligatoire", nullable = false)
    private Boolean estObligatoire = Boolean.TRUE;

    @Column(name = "peut_deleguer", nullable = false)
    private Boolean peutDeleguer = Boolean.FALSE;

    @Column(name = "delai_heures")
    private Integer delaiHeures;

    public Long getWorkflowEtapeId() {
        return workflowEtapeId;
    }

    public void setWorkflowEtapeId(Long workflowEtapeId) {
        this.workflowEtapeId = workflowEtapeId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public String getTypeAffectation() {
        return typeAffectation;
    }

    public void setTypeAffectation(String typeAffectation) {
        this.typeAffectation = typeAffectation;
    }

    public Boolean getEstResponsable() {
        return estResponsable;
    }

    public void setEstResponsable(Boolean estResponsable) {
        this.estResponsable = estResponsable;
    }

    public Boolean getEstObligatoire() {
        return estObligatoire;
    }

    public void setEstObligatoire(Boolean estObligatoire) {
        this.estObligatoire = estObligatoire;
    }

    public Boolean getPeutDeleguer() {
        return peutDeleguer;
    }

    public void setPeutDeleguer(Boolean peutDeleguer) {
        this.peutDeleguer = peutDeleguer;
    }

    public Integer getDelaiHeures() {
        return delaiHeures;
    }

    public void setDelaiHeures(Integer delaiHeures) {
        this.delaiHeures = delaiHeures;
    }
}
