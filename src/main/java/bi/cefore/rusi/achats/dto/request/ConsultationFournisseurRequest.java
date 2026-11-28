// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour consultations fournisseurs.
 */
public class ConsultationFournisseurRequest {

    private Long entiteId;

    @NotNull(message = "Demande achat est obligatoire")
    private Long demandeAchatId;

    @Size(max = 50)
    private String numeroConsultation;

    @NotBlank(message = "Objet est obligatoire")
    @Size(max = 255)
    private String objet;

    private String description;

    @NotNull(message = "Date lancement est obligatoire")
    private LocalDate dateLancement;

    private LocalDateTime dateLimiteReponse;

    @NotBlank(message = "Mode consultation est obligatoire")
    @Size(max = 40)
    private String modeConsultation;

    private String criteresEvaluation;

    @Size(max = 30)
    private String statut;

    @NotNull(message = "Responsable est obligatoire")
    private Long responsableId;

    private LocalDateTime dateCloture;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getDemandeAchatId() {
        return demandeAchatId;
    }

    public void setDemandeAchatId(Long demandeAchatId) {
        this.demandeAchatId = demandeAchatId;
    }

    public String getNumeroConsultation() {
        return numeroConsultation;
    }

    public void setNumeroConsultation(String numeroConsultation) {
        this.numeroConsultation = numeroConsultation;
    }

    public String getObjet() {
        return objet;
    }

    public void setObjet(String objet) {
        this.objet = objet;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDateLancement() {
        return dateLancement;
    }

    public void setDateLancement(LocalDate dateLancement) {
        this.dateLancement = dateLancement;
    }

    public LocalDateTime getDateLimiteReponse() {
        return dateLimiteReponse;
    }

    public void setDateLimiteReponse(LocalDateTime dateLimiteReponse) {
        this.dateLimiteReponse = dateLimiteReponse;
    }

    public String getModeConsultation() {
        return modeConsultation;
    }

    public void setModeConsultation(String modeConsultation) {
        this.modeConsultation = modeConsultation;
    }

    public String getCriteresEvaluation() {
        return criteresEvaluation;
    }

    public void setCriteresEvaluation(String criteresEvaluation) {
        this.criteresEvaluation = criteresEvaluation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public LocalDateTime getDateCloture() {
        return dateCloture;
    }

    public void setDateCloture(LocalDateTime dateCloture) {
        this.dateCloture = dateCloture;
    }
}
