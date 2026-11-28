// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour conventions financement.
 */
public class ConventionFinancementRequest {

    private Long entiteId;

    private Long projetId;

    @NotNull(message = "Bailleur est obligatoire")
    private Long bailleurId;

    @Size(max = 100)
    private String numeroConvention;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private String description;

    @NotBlank(message = "Type financement est obligatoire")
    @Size(max = 50)
    private String typeFinancement;

    private LocalDate dateSignature;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    @NotNull(message = "Montant convention est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantConvention;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private BigDecimal contrepartieNationale;

    private String conditionsFinancement;

    @Size(max = 50)
    private String periodiciteRapport;

    private Long documentId;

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

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public Long getBailleurId() {
        return bailleurId;
    }

    public void setBailleurId(Long bailleurId) {
        this.bailleurId = bailleurId;
    }

    public String getNumeroConvention() {
        return numeroConvention;
    }

    public void setNumeroConvention(String numeroConvention) {
        this.numeroConvention = numeroConvention;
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

    public String getTypeFinancement() {
        return typeFinancement;
    }

    public void setTypeFinancement(String typeFinancement) {
        this.typeFinancement = typeFinancement;
    }

    public LocalDate getDateSignature() {
        return dateSignature;
    }

    public void setDateSignature(LocalDate dateSignature) {
        this.dateSignature = dateSignature;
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

    public BigDecimal getMontantConvention() {
        return montantConvention;
    }

    public void setMontantConvention(BigDecimal montantConvention) {
        this.montantConvention = montantConvention;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public BigDecimal getContrepartieNationale() {
        return contrepartieNationale;
    }

    public void setContrepartieNationale(BigDecimal contrepartieNationale) {
        this.contrepartieNationale = contrepartieNationale;
    }

    public String getConditionsFinancement() {
        return conditionsFinancement;
    }

    public void setConditionsFinancement(String conditionsFinancement) {
        this.conditionsFinancement = conditionsFinancement;
    }

    public String getPeriodiciteRapport() {
        return periodiciteRapport;
    }

    public void setPeriodiciteRapport(String periodiciteRapport) {
        this.periodiciteRapport = periodiciteRapport;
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

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }
}
