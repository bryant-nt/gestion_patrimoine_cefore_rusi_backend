// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Indicateurs PTBA — table `indicateurs_ptba`.
 */
@Entity
@Table(name = "indicateurs_ptba")
public class IndicateurPtba extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "activite_ptba_id")
    private Long activitePtbaId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "type_indicateur", nullable = false)
    private String typeIndicateur;

    @Column(name = "valeur_cible")
    private BigDecimal valeurCible;

    @Column(name = "unite_mesure_id")
    private Long uniteMesureId;

    @Column(name = "frequence_mesure")
    private String frequenceMesure;

    @Column(name = "methode_calcul")
    private String methodeCalcul;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "statut")
    private String statut = "ACTIF";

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
