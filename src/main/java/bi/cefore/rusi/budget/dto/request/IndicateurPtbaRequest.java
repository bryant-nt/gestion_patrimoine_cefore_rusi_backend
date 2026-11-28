// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour indicateurs ptba.
 */
public class IndicateurPtbaRequest {

    private Long entiteId;

    private Long activitePtbaId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 40)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private String description;

    @NotBlank(message = "Type indicateur est obligatoire")
    @Size(max = 30)
    private String typeIndicateur;

    private BigDecimal valeurCible;

    private Long uniteMesureId;

    @Size(max = 30)
    private String frequenceMesure;

    private String methodeCalcul;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    @Size(max = 20)
    private String statut;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getActivitePtbaId() {
        return activitePtbaId;
    }

    public void setActivitePtbaId(Long activitePtbaId) {
        this.activitePtbaId = activitePtbaId;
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

    public String getTypeIndicateur() {
        return typeIndicateur;
    }

    public void setTypeIndicateur(String typeIndicateur) {
        this.typeIndicateur = typeIndicateur;
    }

    public BigDecimal getValeurCible() {
        return valeurCible;
    }

    public void setValeurCible(BigDecimal valeurCible) {
        this.valeurCible = valeurCible;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public String getFrequenceMesure() {
        return frequenceMesure;
    }

    public void setFrequenceMesure(String frequenceMesure) {
        this.frequenceMesure = frequenceMesure;
    }

    public String getMethodeCalcul() {
        return methodeCalcul;
    }

    public void setMethodeCalcul(String methodeCalcul) {
        this.methodeCalcul = methodeCalcul;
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

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
