// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour périodes paie.
 */
public class PeriodePaieRequest {

    private Long entiteId;

    private Long exerciceComptableId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 100)
    private String libelle;

    @NotNull(message = "Mois est obligatoire")
    private Integer mois;

    @NotNull(message = "Annee est obligatoire")
    private Integer annee;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "Date fin est obligatoire")
    private LocalDate dateFin;

    private LocalDate dateLimiteSaisie;

    private LocalDate datePaiementPrevue;

    @Pattern(regexp = "OUVERTE|EN_CALCUL|EN_VALIDATION|VALIDEE|CLOTUREE", message = "Valeurs autorisées : OUVERTE, EN_CALCUL, EN_VALIDATION, VALIDEE, CLOTUREE")
    private String statut;

    private Long ouvertePar;

    private Long clotureePar;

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
