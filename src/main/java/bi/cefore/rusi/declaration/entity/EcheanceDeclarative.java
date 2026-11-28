// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Échéances déclaratives — table `echeances_declaratives`.
 */
@Entity
@Table(name = "echeances_declaratives")
public class EcheanceDeclarative extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "organisme_id", nullable = false)
    private Long organismeId;

    @Column(name = "declaration_fiscale_id")
    private Long declarationFiscaleId;

    @Column(name = "declaration_sociale_id")
    private Long declarationSocialeId;

    @Column(name = "code_obligation", nullable = false)
    private String codeObligation;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_declaration", nullable = false)
    private String typeDeclaration;

    @Column(name = "periodicite", nullable = false)
    private String periodicite;

    @Column(name = "periode_debut")
    private LocalDate periodeDebut;

    @Column(name = "periode_fin")
    private LocalDate periodeFin;

    @Column(name = "date_echeance", nullable = false)
    private LocalDate dateEcheance;

    @Column(name = "date_realisation")
    private LocalDateTime dateRealisation;

    @Column(name = "statut", nullable = false)
    private String statut = "A_VENIR";

    @Column(name = "rappel_active", nullable = false)
    private Boolean rappelActive = Boolean.TRUE;

    @Column(name = "jours_avant_rappel", nullable = false)
    private Integer joursAvantRappel = Integer.valueOf(5);

    @Column(name = "responsable_id")
    private Long responsableId;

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
