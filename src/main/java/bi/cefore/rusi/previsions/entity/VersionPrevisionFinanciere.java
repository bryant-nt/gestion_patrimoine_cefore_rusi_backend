// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Versions prévisions financières — table `versions_previsions_financieres`.
 */
@Entity
@Table(name = "versions_previsions_financieres")
public class VersionPrevisionFinanciere extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "projet_prevision_id", nullable = false)
    private Long projetPrevisionId;

    @Column(name = "numero_version", nullable = false)
    private Integer numeroVersion;

    @Column(name = "code_version", nullable = false)
    private String codeVersion;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "type_scenario")
    private String typeScenario = "CENTRAL";

    @Column(name = "date_elaboration", nullable = false)
    private LocalDateTime dateElaboration;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    @Column(name = "hypotheses_json", columnDefinition = "json")
    private String hypothesesJson;

    @Column(name = "est_version_reference", nullable = false)
    private Boolean estVersionReference = Boolean.FALSE;

    @Column(name = "statut")
    private String statut = "BROUILLON";

    @Column(name = "cree_par")
    private Long creePar;

    @Column(name = "valide_par")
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
