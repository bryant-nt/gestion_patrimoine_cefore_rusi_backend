// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Périodes paie — table `periodes_paie`.
 */
@Entity
@Table(name = "periodes_paie")
public class PeriodePaie extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_comptable_id")
    private Long exerciceComptableId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "mois", nullable = false)
    private Integer mois;

    @Column(name = "annee", nullable = false)
    private Integer annee;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDate dateFin;

    @Column(name = "date_limite_saisie")
    private LocalDate dateLimiteSaisie;

    @Column(name = "date_paiement_prevue")
    private LocalDate datePaiementPrevue;

    @Column(name = "statut", nullable = false)
    private String statut = "OUVERTE";

    @Column(name = "ouverte_par")
    private Long ouvertePar;

    @Column(name = "cloturee_par")
    private Long clotureePar;

    @Column(name = "date_cloture")
    private LocalDateTime dateCloture;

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

    public Integer getMois() {
        return mois;
    }

    public void setMois(Integer mois) {
        this.mois = mois;
    }

    public Integer getAnnee() {
        return annee;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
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

    public LocalDate getDateLimiteSaisie() {
        return dateLimiteSaisie;
    }

    public void setDateLimiteSaisie(LocalDate dateLimiteSaisie) {
        this.dateLimiteSaisie = dateLimiteSaisie;
    }

    public LocalDate getDatePaiementPrevue() {
        return datePaiementPrevue;
    }

    public void setDatePaiementPrevue(LocalDate datePaiementPrevue) {
        this.datePaiementPrevue = datePaiementPrevue;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getOuvertePar() {
        return ouvertePar;
    }

    public void setOuvertePar(Long ouvertePar) {
        this.ouvertePar = ouvertePar;
    }

    public Long getClotureePar() {
        return clotureePar;
    }

    public void setClotureePar(Long clotureePar) {
        this.clotureePar = clotureePar;
    }

    public LocalDateTime getDateCloture() {
        return dateCloture;
    }

    public void setDateCloture(LocalDateTime dateCloture) {
        this.dateCloture = dateCloture;
    }
}
