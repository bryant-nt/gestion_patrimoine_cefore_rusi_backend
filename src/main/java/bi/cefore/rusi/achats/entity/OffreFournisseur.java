// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Offres fournisseurs — table `offres_fournisseurs`.
 */
@Entity
@Table(name = "offres_fournisseurs")
public class OffreFournisseur extends BaseEntity {

    @Column(name = "consultation_id", nullable = false)
    private Long consultationId;

    @Column(name = "fournisseur_id", nullable = false)
    private Long fournisseurId;

    @Column(name = "numero_offre")
    private String numeroOffre;

    @Column(name = "date_offre", nullable = false)
    private LocalDate dateOffre;

    @Column(name = "date_reception", nullable = false)
    private LocalDateTime dateReception;

    @Column(name = "montant_ht", nullable = false)
    private BigDecimal montantHt = BigDecimal.ZERO;

    @Column(name = "montant_taxes", nullable = false)
    private BigDecimal montantTaxes = BigDecimal.ZERO;

    @Column(name = "montant_ttc", nullable = false)
    private BigDecimal montantTtc = BigDecimal.ZERO;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "delai_livraison")
    private Integer delaiLivraison;

    @Column(name = "duree_validite")
    private Integer dureeValidite;

    @Column(name = "conditions_paiement")
    private String conditionsPaiement;

    @Column(name = "description_technique")
    private String descriptionTechnique;

    @Column(name = "note_technique")
    private BigDecimal noteTechnique;

    @Column(name = "note_financiere")
    private BigDecimal noteFinanciere;

    @Column(name = "note_finale")
    private BigDecimal noteFinale;

    @Column(name = "rang_classement")
    private Integer rangClassement;

    @Column(name = "statut", nullable = false)
    private String statut = "RECUE";

    @Column(name = "motif_rejet")
    private String motifRejet;

    @Column(name = "document_id")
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
