// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Projets prévisions objectifs — table `projets_previsions_objectifs`.
 */
@Entity
@Table(name = "projets_previsions_objectifs")
public class ProjetPrevisionObjectif extends BaseEntity {

    @Column(name = "projet_prevision_id", nullable = false)
    private Long projetPrevisionId;

    @Column(name = "code")
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "type_objectif")
    private String typeObjectif;

    @Column(name = "indicateur")
    private String indicateur;

    @Column(name = "valeur_initiale")
    private BigDecimal valeurInitiale;

    @Column(name = "valeur_cible")
    private BigDecimal valeurCible;

    @Column(name = "unite_mesure_id")
    private Long uniteMesureId;

    @Column(name = "date_echeance")
    private LocalDate dateEcheance;

    @Column(name = "statut")
    private String statut = "PREVU";

    public Long getProjetPrevisionId() {
        return projetPrevisionId;
    }

    public void setProjetPrevisionId(Long projetPrevisionId) {
        this.projetPrevisionId = projetPrevisionId;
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

    public String getTypeObjectif() {
        return typeObjectif;
    }

    public void setTypeObjectif(String typeObjectif) {
        this.typeObjectif = typeObjectif;
    }

    public String getIndicateur() {
        return indicateur;
    }

    public void setIndicateur(String indicateur) {
        this.indicateur = indicateur;
    }

    public BigDecimal getValeurInitiale() {
        return valeurInitiale;
    }

    public void setValeurInitiale(BigDecimal valeurInitiale) {
        this.valeurInitiale = valeurInitiale;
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

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
