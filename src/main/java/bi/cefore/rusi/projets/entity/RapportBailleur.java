// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Rapports bailleurs — table `rapports_bailleurs`.
 */
@Entity
@Table(name = "rapports_bailleurs")
public class RapportBailleur extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "convention_financement_id", nullable = false)
    private Long conventionFinancementId;

    @Column(name = "projet_id")
    private Long projetId;

    @Column(name = "numero_rapport", nullable = false)
    private String numeroRapport;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_rapport", nullable = false)
    private String typeRapport;

    @Column(name = "periode_debut", nullable = false)
    private LocalDate periodeDebut;

    @Column(name = "periode_fin", nullable = false)
    private LocalDate periodeFin;

    @Column(name = "date_prevue_transmission")
    private LocalDate datePrevueTransmission;

    @Column(name = "date_transmission")
    private LocalDateTime dateTransmission;

    @Column(name = "montant_financement_recu", nullable = false)
    private BigDecimal montantFinancementRecu = BigDecimal.ZERO;

    @Column(name = "montant_depenses", nullable = false)
    private BigDecimal montantDepenses = BigDecimal.ZERO;

    @Column(name = "montant_depenses_eligibles", nullable = false)
    private BigDecimal montantDepensesEligibles = BigDecimal.ZERO;

    @Column(name = "taux_execution_financiere")
    private BigDecimal tauxExecutionFinanciere;

    @Column(name = "synthese_activites")
    private String syntheseActivites;

    @Column(name = "resultats_obtenus")
    private String resultatsObtenus;

    @Column(name = "difficultes_rencontrees")
    private String difficultesRencontrees;

    @Column(name = "recommandations")
    private String recommandations;

    @Column(name = "document_id")
    private Long documentId;

    @Column(name = "statut")
    private String statut = "BROUILLON";

    @Column(name = "prepare_par")
    private Long preparePar;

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

    public Long getConventionFinancementId() {
        return conventionFinancementId;
    }

    public void setConventionFinancementId(Long conventionFinancementId) {
        this.conventionFinancementId = conventionFinancementId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public String getNumeroRapport() {
        return numeroRapport;
    }

    public void setNumeroRapport(String numeroRapport) {
        this.numeroRapport = numeroRapport;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeRapport() {
        return typeRapport;
    }

    public void setTypeRapport(String typeRapport) {
        this.typeRapport = typeRapport;
    }

    public LocalDate getPeriodeDebut() {
        return periodeDebut;
    }

    public void setPeriodeDebut(LocalDate periodeDebut) {
        this.periodeDebut = periodeDebut;
    }

    public LocalDate getPeriodeFin() {
        return periodeFin;
    }

    public void setPeriodeFin(LocalDate periodeFin) {
        this.periodeFin = periodeFin;
    }

    public LocalDate getDatePrevueTransmission() {
        return datePrevueTransmission;
    }

    public void setDatePrevueTransmission(LocalDate datePrevueTransmission) {
        this.datePrevueTransmission = datePrevueTransmission;
    }

    public LocalDateTime getDateTransmission() {
        return dateTransmission;
    }

    public void setDateTransmission(LocalDateTime dateTransmission) {
        this.dateTransmission = dateTransmission;
    }

    public BigDecimal getMontantFinancementRecu() {
        return montantFinancementRecu;
    }

    public void setMontantFinancementRecu(BigDecimal montantFinancementRecu) {
        this.montantFinancementRecu = montantFinancementRecu;
    }

    public BigDecimal getMontantDepenses() {
        return montantDepenses;
    }

    public void setMontantDepenses(BigDecimal montantDepenses) {
        this.montantDepenses = montantDepenses;
    }

    public BigDecimal getMontantDepensesEligibles() {
        return montantDepensesEligibles;
    }

    public void setMontantDepensesEligibles(BigDecimal montantDepensesEligibles) {
        this.montantDepensesEligibles = montantDepensesEligibles;
    }

    public BigDecimal getTauxExecutionFinanciere() {
        return tauxExecutionFinanciere;
    }

    public void setTauxExecutionFinanciere(BigDecimal tauxExecutionFinanciere) {
        this.tauxExecutionFinanciere = tauxExecutionFinanciere;
    }

    public String getSyntheseActivites() {
        return syntheseActivites;
    }

    public void setSyntheseActivites(String syntheseActivites) {
        this.syntheseActivites = syntheseActivites;
    }

    public String getResultatsObtenus() {
        return resultatsObtenus;
    }

    public void setResultatsObtenus(String resultatsObtenus) {
        this.resultatsObtenus = resultatsObtenus;
    }

    public String getDifficultesRencontrees() {
        return difficultesRencontrees;
    }

    public void setDifficultesRencontrees(String difficultesRencontrees) {
        this.difficultesRencontrees = difficultesRencontrees;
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

    public Long getPreparePar() {
        return preparePar;
    }

    public void setPreparePar(Long preparePar) {
        this.preparePar = preparePar;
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
