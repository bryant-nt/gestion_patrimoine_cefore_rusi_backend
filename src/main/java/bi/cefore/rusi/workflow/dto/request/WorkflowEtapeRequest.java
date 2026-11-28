// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour workflow étapes.
 */
public class WorkflowEtapeRequest {

    @NotNull(message = "Workflow est obligatoire")
    private Long workflowId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    private String description;

    @NotNull(message = "Ordre est obligatoire")
    private Integer ordre;

    @NotBlank(message = "Type etape est obligatoire")
    @Size(max = 40)
    private String typeEtape;

    @Size(max = 30)
    private String modeTraitement;

    private Integer delaiHeures;

    private Boolean estObligatoire;

    private Boolean autoriseRejet;

    private Boolean autoriseRetour;

    private Boolean estActive;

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
