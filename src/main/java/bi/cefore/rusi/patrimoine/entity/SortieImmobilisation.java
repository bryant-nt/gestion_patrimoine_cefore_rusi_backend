// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Sorties immobilisations — table `sorties_immobilisations`.
 */
@Entity
@Table(name = "sorties_immobilisations")
public class SortieImmobilisation extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "immobilisation_id", nullable = false)
    private Long immobilisationId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "numero_sortie", nullable = false)
    private String numeroSortie;

    @Column(name = "date_sortie", nullable = false)
    private LocalDate dateSortie;

    @Column(name = "motif_sortie", nullable = false)
    private String motifSortie;

    @Column(name = "description_motif")
    private String descriptionMotif;

    @Column(name = "valeur_acquisition", nullable = false)
    private BigDecimal valeurAcquisition;

    @Column(name = "cumul_amortissements", nullable = false)
    private BigDecimal cumulAmortissements;

    @Column(name = "valeur_comptable_nette", nullable = false)
    private BigDecimal valeurComptableNette;

    @Column(name = "prix_cession", nullable = false)
    private BigDecimal prixCession = BigDecimal.ZERO;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "acquereur_id")
    private Long acquereurId;

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "autorise_par")
    private Long autorisePar;

    @Column(name = "date_autorisation")
    private LocalDateTime dateAutorisation;

    @Column(name = "execute_par", nullable = false)
    private Long executePar;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "document_justificatif")
    private String documentJustificatif;

    @Column(name = "observation")
    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getImmobilisationId() {
        return immobilisationId;
    }

    public void setImmobilisationId(Long immobilisationId) {
        this.immobilisationId = immobilisationId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public String getNumeroSortie() {
        return numeroSortie;
    }

    public void setNumeroSortie(String numeroSortie) {
        this.numeroSortie = numeroSortie;
    }

    public LocalDate getDateSortie() {
        return dateSortie;
    }

    public void setDateSortie(LocalDate dateSortie) {
        this.dateSortie = dateSortie;
    }

    public String getMotifSortie() {
        return motifSortie;
    }

    public void setMotifSortie(String motifSortie) {
        this.motifSortie = motifSortie;
    }

    public String getDescriptionMotif() {
        return descriptionMotif;
    }

    public void setDescriptionMotif(String descriptionMotif) {
        this.descriptionMotif = descriptionMotif;
    }

    public BigDecimal getValeurAcquisition() {
        return valeurAcquisition;
    }

    public void setValeurAcquisition(BigDecimal valeurAcquisition) {
        this.valeurAcquisition = valeurAcquisition;
    }

    public BigDecimal getCumulAmortissements() {
        return cumulAmortissements;
    }

    public void setCumulAmortissements(BigDecimal cumulAmortissements) {
        this.cumulAmortissements = cumulAmortissements;
    }

    public BigDecimal getValeurComptableNette() {
        return valeurComptableNette;
    }

    public void setValeurComptableNette(BigDecimal valeurComptableNette) {
        this.valeurComptableNette = valeurComptableNette;
    }

    public BigDecimal getPrixCession() {
        return prixCession;
    }

    public void setPrixCession(BigDecimal prixCession) {
        this.prixCession = prixCession;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getAcquereurId() {
        return acquereurId;
    }

    public void setAcquereurId(Long acquereurId) {
        this.acquereurId = acquereurId;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public Long getAutorisePar() {
        return autorisePar;
    }

    public void setAutorisePar(Long autorisePar) {
        this.autorisePar = autorisePar;
    }

    public LocalDateTime getDateAutorisation() {
        return dateAutorisation;
    }

    public void setDateAutorisation(LocalDateTime dateAutorisation) {
        this.dateAutorisation = dateAutorisation;
    }

    public Long getExecutePar() {
        return executePar;
    }

    public void setExecutePar(Long executePar) {
        this.executePar = executePar;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getDocumentJustificatif() {
        return documentJustificatif;
    }

    public void setDocumentJustificatif(String documentJustificatif) {
        this.documentJustificatif = documentJustificatif;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
