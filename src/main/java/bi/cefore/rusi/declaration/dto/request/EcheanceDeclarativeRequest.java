// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour échéances déclaratives.
 */
public class EcheanceDeclarativeRequest {

    private Long entiteId;

    @NotNull(message = "Organisme est obligatoire")
    private Long organismeId;

    private Long declarationFiscaleId;

    private Long declarationSocialeId;

    @NotBlank(message = "Code obligation est obligatoire")
    @Size(max = 50)
    private String codeObligation;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    @NotBlank(message = "Type declaration est obligatoire")
    @Pattern(regexp = "FISCALE|SOCIALE|AUTRE", message = "Valeurs autorisées : FISCALE, SOCIALE, AUTRE")
    private String typeDeclaration;

    @NotBlank(message = "Periodicite est obligatoire")
    @Pattern(regexp = "MENSUELLE|TRIMESTRIELLE|SEMESTRIELLE|ANNUELLE|PONCTUELLE", message = "Valeurs autorisées : MENSUELLE, TRIMESTRIELLE, SEMESTRIELLE, ANNUELLE, PONCTUELLE")
    private String periodicite;

    private LocalDate periodeDebut;

    private LocalDate periodeFin;

    @NotNull(message = "Date echeance est obligatoire")
    private LocalDate dateEcheance;

    private LocalDateTime dateRealisation;

    @Pattern(regexp = "A_VENIR|EN_COURS|REALISEE|EN_RETARD|ANNULEE", message = "Valeurs autorisées : A_VENIR, EN_COURS, REALISEE, EN_RETARD, ANNULEE")
    private String statut;

    private Boolean rappelActive;

    private Integer joursAvantRappel;

    private Long responsableId;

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

    public Long getDeclarationFiscaleId() {
        return declarationFiscaleId;
    }

    public void setDeclarationFiscaleId(Long declarationFiscaleId) {
        this.declarationFiscaleId = declarationFiscaleId;
    }

    public Long getDeclarationSocialeId() {
        return declarationSocialeId;
    }

    public void setDeclarationSocialeId(Long declarationSocialeId) {
        this.declarationSocialeId = declarationSocialeId;
    }

    public String getCodeObligation() {
        return codeObligation;
    }

    public void setCodeObligation(String codeObligation) {
        this.codeObligation = codeObligation;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeDeclaration() {
        return typeDeclaration;
    }

    public void setTypeDeclaration(String typeDeclaration) {
        this.typeDeclaration = typeDeclaration;
    }

    public String getPeriodicite() {
        return periodicite;
    }

    public void setPeriodicite(String periodicite) {
        this.periodicite = periodicite;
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

    public LocalDateTime getDateRealisation() {
        return dateRealisation;
    }

    public void setDateRealisation(LocalDateTime dateRealisation) {
        this.dateRealisation = dateRealisation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Boolean getRappelActive() {
        return rappelActive;
    }

    public void setRappelActive(Boolean rappelActive) {
        this.rappelActive = rappelActive;
    }

    public Integer getJoursAvantRappel() {
        return joursAvantRappel;
    }

    public void setJoursAvantRappel(Integer joursAvantRappel) {
        this.joursAvantRappel = joursAvantRappel;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}
