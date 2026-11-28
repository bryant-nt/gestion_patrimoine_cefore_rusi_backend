// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Répartitions coûts — table `repartitions_couts`.
 */
@Entity
@Table(name = "repartitions_couts")
public class RepartitionCout extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "numero_repartition", nullable = false)
    private String numeroRepartition;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "date_repartition", nullable = false)
    private LocalDate dateRepartition;

    @Column(name = "type_cout", nullable = false)
    private String typeCout;

    @Column(name = "montant_total", nullable = false)
    private BigDecimal montantTotal;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "methode_repartition", nullable = false)
    private String methodeRepartition;

    @Column(name = "base_repartition")
    private String baseRepartition;

    @Column(name = "statut")
    private String statut = "BROUILLON";

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "cree_par")
    private Long creePar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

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

    public String getNumeroRepartition() {
        return numeroRepartition;
    }

    public void setNumeroRepartition(String numeroRepartition) {
        this.numeroRepartition = numeroRepartition;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public LocalDate getDateRepartition() {
        return dateRepartition;
    }

    public void setDateRepartition(LocalDate dateRepartition) {
        this.dateRepartition = dateRepartition;
    }

    public String getTypeCout() {
        return typeCout;
    }

    public void setTypeCout(String typeCout) {
        this.typeCout = typeCout;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getMethodeRepartition() {
        return methodeRepartition;
    }

    public void setMethodeRepartition(String methodeRepartition) {
        this.methodeRepartition = methodeRepartition;
    }

    public String getBaseRepartition() {
        return baseRepartition;
    }

    public void setBaseRepartition(String baseRepartition) {
        this.baseRepartition = baseRepartition;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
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

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }
}
