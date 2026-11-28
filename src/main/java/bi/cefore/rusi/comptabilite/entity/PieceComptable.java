// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Pièces comptables — table `pieces_comptables`.
 */
@Entity
@Table(name = "pieces_comptables")
public class PieceComptable extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "periode_comptable_id", nullable = false)
    private Long periodeComptableId;

    @Column(name = "journal_id", nullable = false)
    private Long journalId;

    @Column(name = "numero_piece")
    private String numeroPiece;

    @Column(name = "date_piece", nullable = false)
    private LocalDate datePiece;

    @Column(name = "date_comptabilisation")
    private LocalDateTime dateComptabilisation;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "reference_externe")
    private String referenceExterne;

    @Column(name = "type_piece", nullable = false)
    private String typePiece = "OD";

    @Column(name = "source_module")
    private String sourceModule;

    @Column(name = "source_id")
    private String sourceId;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "total_debit", nullable = false)
    private BigDecimal totalDebit = BigDecimal.ZERO;

    @Column(name = "total_credit", nullable = false)
    private BigDecimal totalCredit = BigDecimal.ZERO;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "cree_par")
    private Long creePar;

    @Column(name = "controle_par")
    private Long controlePar;

    @Column(name = "approuve_par")
    private Long approuvePar;

    @Column(name = "comptabilise_par")
    private Long comptabilisePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    @Column(name = "piece_extournee_id")
    private Long pieceExtourneeId;

    @Column(name = "date_echeance")
    private LocalDate dateEcheance;

    @Column(name = "motif_rejet")
    private String motifRejet;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getPeriodeComptableId() {
        return periodeComptableId;
    }

    public void setPeriodeComptableId(Long periodeComptableId) {
        this.periodeComptableId = periodeComptableId;
    }

    public Long getJournalId() {
        return journalId;
    }

    public void setJournalId(Long journalId) {
        this.journalId = journalId;
    }

    public String getNumeroPiece() {
        return numeroPiece;
    }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public LocalDate getDatePiece() {
        return datePiece;
    }

    public void setDatePiece(LocalDate datePiece) {
        this.datePiece = datePiece;
    }

    public LocalDateTime getDateComptabilisation() {
        return dateComptabilisation;
    }

    public void setDateComptabilisation(LocalDateTime dateComptabilisation) {
        this.dateComptabilisation = dateComptabilisation;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getReferenceExterne() {
        return referenceExterne;
    }

    public void setReferenceExterne(String referenceExterne) {
        this.referenceExterne = referenceExterne;
    }

    public String getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getSourceModule() {
        return sourceModule;
    }

    public void setSourceModule(String sourceModule) {
        this.sourceModule = sourceModule;
    }

    public String getSourceId() {
        return sourceId;
    }

    public void setSourceId(String sourceId) {
        this.sourceId = sourceId;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public BigDecimal getTotalDebit() {
        return totalDebit;
    }

    public void setTotalDebit(BigDecimal totalDebit) {
        this.totalDebit = totalDebit;
    }

    public BigDecimal getTotalCredit() {
        return totalCredit;
    }

    public void setTotalCredit(BigDecimal totalCredit) {
        this.totalCredit = totalCredit;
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

    public Long getControlePar() {
        return controlePar;
    }

    public void setControlePar(Long controlePar) {
        this.controlePar = controlePar;
    }

    public Long getApprouvePar() {
        return approuvePar;
    }

    public void setApprouvePar(Long approuvePar) {
        this.approuvePar = approuvePar;
    }

    public Long getComptabilisePar() {
        return comptabilisePar;
    }

    public void setComptabilisePar(Long comptabilisePar) {
        this.comptabilisePar = comptabilisePar;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public Long getPieceExtourneeId() {
        return pieceExtourneeId;
    }

    public void setPieceExtourneeId(Long pieceExtourneeId) {
        this.pieceExtourneeId = pieceExtourneeId;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public String getMotifRejet() {
        return motifRejet;
    }

    public void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }
}
