// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour offres fournisseurs.
 */
public class OffreFournisseurRequest {

    @NotNull(message = "Consultation est obligatoire")
    private Long consultationId;

    @NotNull(message = "Fournisseur est obligatoire")
    private Long fournisseurId;

    @Size(max = 80)
    private String numeroOffre;

    @NotNull(message = "Date offre est obligatoire")
    private LocalDate dateOffre;

    private LocalDateTime dateReception;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantHt;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTaxes;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTtc;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private Integer delaiLivraison;

    private Integer dureeValidite;

    private String conditionsPaiement;

    private String descriptionTechnique;

    private BigDecimal noteTechnique;

    private BigDecimal noteFinanciere;

    private BigDecimal noteFinale;

    private Integer rangClassement;

    @Size(max = 30)
    private String statut;

    private String motifRejet;

    private Long documentId;

    public Long getConsultationId() {
        return consultationId;
    }

    public void setConsultationId(Long consultationId) {
        this.consultationId = consultationId;
    }

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public String getNumeroOffre() {
        return numeroOffre;
    }

    public void setNumeroOffre(String numeroOffre) {
        this.numeroOffre = numeroOffre;
    }

    public LocalDate getDateOffre() {
        return dateOffre;
    }

    public void setDateOffre(LocalDate dateOffre) {
        this.dateOffre = dateOffre;
    }

    public LocalDateTime getDateReception() {
        return dateReception;
    }

    public void setDateReception(LocalDateTime dateReception) {
        this.dateReception = dateReception;
    }

    public BigDecimal getMontantHt() {
        return montantHt;
    }

    public void setMontantHt(BigDecimal montantHt) {
        this.montantHt = montantHt;
    }

    public BigDecimal getMontantTaxes() {
        return montantTaxes;
    }

    public void setMontantTaxes(BigDecimal montantTaxes) {
        this.montantTaxes = montantTaxes;
    }

    public BigDecimal getMontantTtc() {
        return montantTtc;
    }

    public void setMontantTtc(BigDecimal montantTtc) {
        this.montantTtc = montantTtc;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Integer getDelaiLivraison() {
        return delaiLivraison;
    }

    public void setDelaiLivraison(Integer delaiLivraison) {
        this.delaiLivraison = delaiLivraison;
    }

    public Integer getDureeValidite() {
        return dureeValidite;
    }

    public void setDureeValidite(Integer dureeValidite) {
        this.dureeValidite = dureeValidite;
    }

    public String getConditionsPaiement() {
        return conditionsPaiement;
    }

    public void setConditionsPaiement(String conditionsPaiement) {
        this.conditionsPaiement = conditionsPaiement;
    }

    public String getDescriptionTechnique() {
        return descriptionTechnique;
    }

    public void setDescriptionTechnique(String descriptionTechnique) {
        this.descriptionTechnique = descriptionTechnique;
    }

    public BigDecimal getNoteTechnique() {
        return noteTechnique;
    }

    public void setNoteTechnique(BigDecimal noteTechnique) {
        this.noteTechnique = noteTechnique;
    }

    public BigDecimal getNoteFinanciere() {
        return noteFinanciere;
    }

    public void setNoteFinanciere(BigDecimal noteFinanciere) {
        this.noteFinanciere = noteFinanciere;
    }

    public BigDecimal getNoteFinale() {
        return noteFinale;
    }

    public void setNoteFinale(BigDecimal noteFinale) {
        this.noteFinale = noteFinale;
    }

    public Integer getRangClassement() {
        return rangClassement;
    }

    public void setRangClassement(Integer rangClassement) {
        this.rangClassement = rangClassement;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getMotifRejet() {
        return motifRejet;
    }

    public void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }
}
