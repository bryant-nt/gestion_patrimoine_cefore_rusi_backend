// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour études projets.
 */
public class EtudeProjetRequest {

    private Long entiteId;

    @NotNull(message = "Projet prévision est obligatoire")
    private Long projetPrevisionId;

    @NotBlank(message = "Reference etude est obligatoire")
    @Size(max = 100)
    private String referenceEtude;

    @NotBlank(message = "Titre est obligatoire")
    @Size(max = 200)
    private String titre;

    @NotBlank(message = "Type etude est obligatoire")
    @Size(max = 50)
    private String typeEtude;

    private String description;

    @Size(max = 200)
    private String organismeRealisation;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private BigDecimal coutEtude;

    private Long deviseId;

    private String conclusion;

    private String recommandations;

    private Long documentId;

    @Size(max = 30)
    private String statut;

    private Long creePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getProjetPrevisionId() {
        return projetPrevisionId;
    }

    public void setProjetPrevisionId(Long projetPrevisionId) {
        this.projetPrevisionId = projetPrevisionId;
    }

    public String getReferenceEtude() {
        return referenceEtude;
    }

    public void setReferenceEtude(String referenceEtude) {
        this.referenceEtude = referenceEtude;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getTypeEtude() {
        return typeEtude;
    }

    public void setTypeEtude(String typeEtude) {
        this.typeEtude = typeEtude;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOrganismeRealisation() {
        return organismeRealisation;
    }

    public void setOrganismeRealisation(String organismeRealisation) {
        this.organismeRealisation = organismeRealisation;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public BigDecimal getCoutEtude() {
        return coutEtude;
    }

    public void setCoutEtude(BigDecimal coutEtude) {
        this.coutEtude = coutEtude;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getConclusion() {
        return conclusion;
    }

    public void setConclusion(String conclusion) {
        this.conclusion = conclusion;
    }

    public String getRecommandations() {
        return recommandations;
    }

    public void setRecommandations(String recommandations) {
        this.recommandations = recommandations;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }
}
