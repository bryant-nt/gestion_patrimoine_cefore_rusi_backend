// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour workflow affectations.
 */
public class WorkflowAffectationRequest {

    @NotNull(message = "Workflow etape est obligatoire")
    private Long workflowEtapeId;

    private Long utilisateurId;

    private Long serviceId;

    private Long roleId;

    @NotBlank(message = "Type affectation est obligatoire")
    @Size(max = 30)
    private String typeAffectation;

    private Boolean estResponsable;

    private Boolean estObligatoire;

    private Boolean peutDeleguer;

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
