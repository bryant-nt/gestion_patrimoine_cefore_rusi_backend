// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour sorties immobilisations.
 */
public class SortieImmobilisationRequest {

    private Long entiteId;

    @NotNull(message = "Immobilisation est obligatoire")
    private Long immobilisationId;

    private Long exerciceComptableId;

    @Size(max = 50)
    private String numeroSortie;

    @NotNull(message = "Date sortie est obligatoire")
    private LocalDate dateSortie;

    @NotBlank(message = "Motif sortie est obligatoire")
    @Size(max = 100)
    private String motifSortie;

    private String descriptionMotif;

    @NotNull(message = "Valeur acquisition est obligatoire")
    private BigDecimal valeurAcquisition;

    @NotNull(message = "Cumul amortissements est obligatoire")
    private BigDecimal cumulAmortissements;

    @NotNull(message = "Valeur comptable nette est obligatoire")
    private BigDecimal valeurComptableNette;

    private BigDecimal prixCession;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private Long acquereurId;

    private Long pieceComptableId;

    private Long autorisePar;

    private LocalDateTime dateAutorisation;

    private Long executePar;

    @Size(max = 30)
    private String statut;

    @Size(max = 500)
    private String documentJustificatif;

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
