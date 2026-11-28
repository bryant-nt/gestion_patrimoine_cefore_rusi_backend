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
 * Activités projet — table `activites_projet`.
 */
@Entity
@Table(name = "activites_projet")
public class ActiviteProjet extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "projet_id", nullable = false)
    private Long projetId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "resultat_attendu")
    private String resultatAttendu;

    @Column(name = "indicateur")
    private String indicateur;

    @Column(name = "cible")
    private BigDecimal cible;

    @Column(name = "realisation", nullable = false)
    private BigDecimal realisation = BigDecimal.ZERO;

    @Column(name = "unite_mesure_id")
    private Long uniteMesureId;

    @Column(name = "date_debut_prevue")
    private LocalDate dateDebutPrevue;

    @Column(name = "date_fin_prevue")
    private LocalDate dateFinPrevue;

    @Column(name = "date_debut_reelle")
    private LocalDate dateDebutReelle;

    @Column(name = "date_fin_reelle")
    private LocalDate dateFinReelle;

    @Column(name = "budget_prevu", nullable = false)
    private BigDecimal budgetPrevu = BigDecimal.ZERO;

    @Column(name = "budget_execute", nullable = false)
    private BigDecimal budgetExecute = BigDecimal.ZERO;

    @Column(name = "responsable_id")
    private Long responsableId;

    @Column(name = "statut")
    private String statut = "PLANIFIEE";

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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public String getResultatAttendu() {
        return resultatAttendu;
    }

    public void setResultatAttendu(String resultatAttendu) {
        this.resultatAttendu = resultatAttendu;
    }

    public String getIndicateur() {
        return indicateur;
    }

    public void setIndicateur(String indicateur) {
        this.indicateur = indicateur;
    }

    public BigDecimal getCible() {
        return cible;
    }

    public void setCible(BigDecimal cible) {
        this.cible = cible;
    }

    public BigDecimal getRealisation() {
        return realisation;
    }

    public void setRealisation(BigDecimal realisation) {
        this.realisation = realisation;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public LocalDate getDateDebutPrevue() {
        return dateDebutPrevue;
    }

    public void setDateDebutPrevue(LocalDate dateDebutPrevue) {
        this.dateDebutPrevue = dateDebutPrevue;
    }

    public LocalDate getDateFinPrevue() {
        return dateFinPrevue;
    }

    public void setDateFinPrevue(LocalDate dateFinPrevue) {
        this.dateFinPrevue = dateFinPrevue;
    }

    public LocalDate getDateDebutReelle() {
        return dateDebutReelle;
    }

    public void setDateDebutReelle(LocalDate dateDebutReelle) {
        this.dateDebutReelle = dateDebutReelle;
    }

    public LocalDate getDateFinReelle() {
        return dateFinReelle;
    }

    public void setDateFinReelle(LocalDate dateFinReelle) {
        this.dateFinReelle = dateFinReelle;
    }

    public BigDecimal getBudgetPrevu() {
        return budgetPrevu;
    }

    public void setBudgetPrevu(BigDecimal budgetPrevu) {
        this.budgetPrevu = budgetPrevu;
    }

    public BigDecimal getBudgetExecute() {
        return budgetExecute;
    }

    public void setBudgetExecute(BigDecimal budgetExecute) {
        this.budgetExecute = budgetExecute;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
