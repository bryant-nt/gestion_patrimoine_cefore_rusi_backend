// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Déclarations sociales — table `declarations_sociales`.
 */
@Entity
@Table(name = "declarations_sociales")
public class DeclarationSociale extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "organisme_id", nullable = false)
    private Long organismeId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "periode_paie_id")
    private Long periodePaieId;

    @Column(name = "code_declaration", nullable = false)
    private String codeDeclaration;

    @Column(name = "numero_declaration", nullable = false)
    private String numeroDeclaration;

    @Column(name = "type_declaration", nullable = false)
    private String typeDeclaration;

    @Column(name = "date_declaration", nullable = false)
    private LocalDate dateDeclaration;

    @Column(name = "periode_debut", nullable = false)
    private LocalDate periodeDebut;

    @Column(name = "periode_fin", nullable = false)
    private LocalDate periodeFin;

    @Column(name = "date_echeance", nullable = false)
    private LocalDate dateEcheance;

    @Column(name = "nombre_employes", nullable = false)
    private Integer nombreEmployes = Integer.valueOf(0);

    @Column(name = "masse_salariale", nullable = false)
    private BigDecimal masseSalariale = BigDecimal.ZERO;

    @Column(name = "total_base_cotisation", nullable = false)
    private BigDecimal totalBaseCotisation = BigDecimal.ZERO;

    @Column(name = "total_part_salariale", nullable = false)
    private BigDecimal totalPartSalariale = BigDecimal.ZERO;

    @Column(name = "total_part_patronale", nullable = false)
    private BigDecimal totalPartPatronale = BigDecimal.ZERO;

    @Column(name = "total_penalites", nullable = false)
    private BigDecimal totalPenalites = BigDecimal.ZERO;

    @Column(name = "montant_total", nullable = false)
    private BigDecimal montantTotal = BigDecimal.ZERO;

    @Column(name = "montant_paye", nullable = false)
    private BigDecimal montantPaye = BigDecimal.ZERO;

    @Column(name = "montant_restant", nullable = false)
    private BigDecimal montantRestant = BigDecimal.ZERO;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "reference_depot")
    private String referenceDepot;

    @Column(name = "date_transmission")
    private LocalDateTime dateTransmission;

    @Column(name = "fichier_declaration")
    private String fichierDeclaration;

    @Column(name = "preuve_depot")
    private String preuveDepot;

    @Column(name = "preparee_par")
    private Long prepareePar;

    @Column(name = "validee_par")
    private Long valideePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    @Column(name = "observations")
    private String observations;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getOrganismeId() {
        return organismeId;
    }

    public void setOrganismeId(Long organismeId) {
        this.organismeId = organismeId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getPeriodePaieId() {
        return periodePaieId;
    }

    public void setPeriodePaieId(Long periodePaieId) {
        this.periodePaieId = periodePaieId;
    }

    public String getCodeDeclaration() {
        return codeDeclaration;
    }

    public void setCodeDeclaration(String codeDeclaration) {
        this.codeDeclaration = codeDeclaration;
    }

    public String getNumeroDeclaration() {
        return numeroDeclaration;
    }

    public void setNumeroDeclaration(String numeroDeclaration) {
        this.numeroDeclaration = numeroDeclaration;
    }

    public String getTypeDeclaration() {
        return typeDeclaration;
    }

    public void setTypeDeclaration(String typeDeclaration) {
        this.typeDeclaration = typeDeclaration;
    }

    public LocalDate getDateDeclaration() {
        return dateDeclaration;
    }

    public void setDateDeclaration(LocalDate dateDeclaration) {
        this.dateDeclaration = dateDeclaration;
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

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public Integer getNombreEmployes() {
        return nombreEmployes;
    }

    public void setNombreEmployes(Integer nombreEmployes) {
        this.nombreEmployes = nombreEmployes;
    }

    public BigDecimal getMasseSalariale() {
        return masseSalariale;
    }

    public void setMasseSalariale(BigDecimal masseSalariale) {
        this.masseSalariale = masseSalariale;
    }

    public BigDecimal getTotalBaseCotisation() {
        return totalBaseCotisation;
    }

    public void setTotalBaseCotisation(BigDecimal totalBaseCotisation) {
        this.totalBaseCotisation = totalBaseCotisation;
    }

    public BigDecimal getTotalPartSalariale() {
        return totalPartSalariale;
    }

    public void setTotalPartSalariale(BigDecimal totalPartSalariale) {
        this.totalPartSalariale = totalPartSalariale;
    }

    public BigDecimal getTotalPartPatronale() {
        return totalPartPatronale;
    }

    public void setTotalPartPatronale(BigDecimal totalPartPatronale) {
        this.totalPartPatronale = totalPartPatronale;
    }

    public BigDecimal getTotalPenalites() {
        return totalPenalites;
    }

    public void setTotalPenalites(BigDecimal totalPenalites) {
        this.totalPenalites = totalPenalites;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public BigDecimal getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(BigDecimal montantPaye) {
        this.montantPaye = montantPaye;
    }

    public BigDecimal getMontantRestant() {
        return montantRestant;
    }

    public void setMontantRestant(BigDecimal montantRestant) {
        this.montantRestant = montantRestant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getReferenceDepot() {
        return referenceDepot;
    }

    public void setReferenceDepot(String referenceDepot) {
        this.referenceDepot = referenceDepot;
    }

    public LocalDateTime getDateTransmission() {
        return dateTransmission;
    }

    public void setDateTransmission(LocalDateTime dateTransmission) {
        this.dateTransmission = dateTransmission;
    }

    public String getFichierDeclaration() {
        return fichierDeclaration;
    }

    public void setFichierDeclaration(String fichierDeclaration) {
        this.fichierDeclaration = fichierDeclaration;
    }

    public String getPreuveDepot() {
        return preuveDepot;
    }

    public void setPreuveDepot(String preuveDepot) {
        this.preuveDepot = preuveDepot;
    }

    public Long getPrepareePar() {
        return prepareePar;
    }

    public void setPrepareePar(Long prepareePar) {
        this.prepareePar = prepareePar;
    }

    public Long getValideePar() {
        return valideePar;
    }

    public void setValideePar(Long valideePar) {
        this.valideePar = valideePar;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}
