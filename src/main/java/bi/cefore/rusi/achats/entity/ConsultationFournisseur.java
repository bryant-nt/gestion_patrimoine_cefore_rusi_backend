// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Consultations fournisseurs — table `consultations_fournisseurs`.
 */
@Entity
@Table(name = "consultations_fournisseurs")
public class ConsultationFournisseur extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "demande_achat_id", nullable = false)
    private Long demandeAchatId;

    @Column(name = "numero_consultation", nullable = false)
    private String numeroConsultation;

    @Column(name = "objet", nullable = false)
    private String objet;

    @Column(name = "description")
    private String description;

    @Column(name = "date_lancement", nullable = false)
    private LocalDate dateLancement;

    @Column(name = "date_limite_reponse", nullable = false)
    private LocalDateTime dateLimiteReponse;

    @Column(name = "mode_consultation", nullable = false)
    private String modeConsultation;

    @Column(name = "criteres_evaluation", columnDefinition = "json")
    private String criteresEvaluation;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "responsable_id", nullable = false)
    private Long responsableId;

    @Column(name = "date_cloture")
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
