// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour déclarations sociales.
 */
public class DeclarationSocialeRequest {

    private Long entiteId;

    @NotNull(message = "Organisme est obligatoire")
    private Long organismeId;

    private Long exerciceComptableId;

    private Long periodePaieId;

    @NotBlank(message = "Code declaration est obligatoire")
    @Size(max = 50)
    private String codeDeclaration;

    @Size(max = 100)
    private String numeroDeclaration;

    @NotBlank(message = "Type declaration est obligatoire")
    @Size(max = 100)
    private String typeDeclaration;

    @NotNull(message = "Date declaration est obligatoire")
    private LocalDate dateDeclaration;

    @NotNull(message = "Période debut est obligatoire")
    private LocalDate periodeDebut;

    @NotNull(message = "Période fin est obligatoire")
    private LocalDate periodeFin;

    @NotNull(message = "Date echeance est obligatoire")
    private LocalDate dateEcheance;

    private Integer nombreEmployes;

    private BigDecimal masseSalariale;

    private BigDecimal totalBaseCotisation;

    private BigDecimal totalPartSalariale;

    private BigDecimal totalPartPatronale;

    private BigDecimal totalPenalites;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTotal;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPaye;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRestant;

    private Long deviseId;

    @Pattern(regexp = "BROUILLON|EN_PREPARATION|A_VALIDER|VALIDEE|TRANSMISE|PAYEE|PARTIELLEMENT_PAYEE|REJETEE|ANNULEE", message = "Valeurs autorisées : BROUILLON, EN_PREPARATION, A_VALIDER, VALIDEE, TRANSMISE, PAYEE, PARTIELLEMENT_PAYEE, REJETEE, ANNULEE")
    private String statut;

    @Size(max = 150)
    private String referenceDepot;

    private LocalDateTime dateTransmission;

    @Size(max = 500)
    private String fichierDeclaration;

    @Size(max = 500)
    private String preuveDepot;

    private Long prepareePar;

    private Long valideePar;

    private LocalDateTime dateValidation;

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
