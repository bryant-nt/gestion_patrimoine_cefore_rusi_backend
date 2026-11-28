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
 * Conventions financement — table `conventions_financement`.
 */
@Entity
@Table(name = "conventions_financement")
public class ConventionFinancement extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "projet_id")
    private Long projetId;

    @Column(name = "bailleur_id", nullable = false)
    private Long bailleurId;

    @Column(name = "numero_convention", nullable = false)
    private String numeroConvention;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "type_financement", nullable = false)
    private String typeFinancement;

    @Column(name = "date_signature")
    private LocalDate dateSignature;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "montant_convention", nullable = false)
    private BigDecimal montantConvention;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "contrepartie_nationale", nullable = false)
    private BigDecimal contrepartieNationale = BigDecimal.ZERO;

    @Column(name = "conditions_financement")
    private String conditionsFinancement;

    @Column(name = "periodicite_rapport")
    private String periodiciteRapport;

    @Column(name = "document_id")
    private Long documentId;

    @Column(name = "statut")
    private String statut = "BROUILLON";

    @Column(name = "cree_par")
    private Long creePar;

    @Column(name = "valide_par")
    private Long validePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public Long getBailleurId() {
        return bailleurId;
    }

    public void setBailleurId(Long bailleurId) {
        this.bailleurId = bailleurId;
    }

    public String getNumeroConvention() {
        return numeroConvention;
    }

    public void setNumeroConvention(String numeroConvention) {
        this.numeroConvention = numeroConvention;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTypeFinancement() {
        return typeFinancement;
    }

    public void setTypeFinancement(String typeFinancement) {
        this.typeFinancement = typeFinancement;
    }

    public LocalDate getDateSignature() {
        return dateSignature;
    }

    public void setDateSignature(LocalDate dateSignature) {
        this.dateSignature = dateSignature;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public BigDecimal getMontantConvention() {
        return montantConvention;
    }

    public void setMontantConvention(BigDecimal montantConvention) {
        this.montantConvention = montantConvention;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public BigDecimal getContrepartieNationale() {
        return contrepartieNationale;
    }

    public void setContrepartieNationale(BigDecimal contrepartieNationale) {
        this.contrepartieNationale = contrepartieNationale;
    }

    public String getConditionsFinancement() {
        return conditionsFinancement;
    }

    public void setConditionsFinancement(String conditionsFinancement) {
        this.conditionsFinancement = conditionsFinancement;
    }

    public String getPeriodiciteRapport() {
        return periodiciteRapport;
    }

    public void setPeriodiciteRapport(String periodiciteRapport) {
        this.periodiciteRapport = periodiciteRapport;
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
}
