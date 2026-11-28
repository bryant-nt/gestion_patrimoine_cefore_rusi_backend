// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour versions prévisions financières.
 */
public class VersionPrevisionFinanciereRequest {

    private Long entiteId;

    @NotNull(message = "Projet prévision est obligatoire")
    private Long projetPrevisionId;

    @NotNull(message = "Numero version est obligatoire")
    private Integer numeroVersion;

    @NotBlank(message = "Code version est obligatoire")
    @Size(max = 50)
    private String codeVersion;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private String description;

    @Size(max = 30)
    private String typeScenario;

    private LocalDateTime dateElaboration;

    private LocalDateTime dateValidation;

    private String hypothesesJson;

    private Boolean estVersionReference;

    @Size(max = 30)
    private String statut;

    private Long creePar;

    private Long validePar;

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

    public Integer getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(Integer numeroVersion) {
        this.numeroVersion = numeroVersion;
    }

    public String getCodeVersion() {
        return codeVersion;
    }

    public void setCodeVersion(String codeVersion) {
        this.codeVersion = codeVersion;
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

    public String getTypeScenario() {
        return typeScenario;
    }

    public void setTypeScenario(String typeScenario) {
        this.typeScenario = typeScenario;
    }

    public LocalDateTime getDateElaboration() {
        return dateElaboration;
    }

    public void setDateElaboration(LocalDateTime dateElaboration) {
        this.dateElaboration = dateElaboration;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public String getHypothesesJson() {
        return hypothesesJson;
    }

    public void setHypothesesJson(String hypothesesJson) {
        this.hypothesesJson = hypothesesJson;
    }

    public Boolean getEstVersionReference() {
        return estVersionReference;
    }

    public void setEstVersionReference(Boolean estVersionReference) {
        this.estVersionReference = estVersionReference;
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

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }
}
