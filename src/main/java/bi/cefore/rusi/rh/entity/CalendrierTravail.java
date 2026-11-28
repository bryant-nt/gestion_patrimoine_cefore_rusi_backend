// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Calendriers travail — table `calendriers_travail`.
 */
@Entity
@Table(name = "calendriers_travail")
public class CalendrierTravail extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "annee", nullable = false)
    private Integer annee;

    @Column(name = "date_jour", nullable = false)
    private LocalDate dateJour;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "type_jour", nullable = false)
    private String typeJour;

    @Column(name = "est_travaille", nullable = false)
    private Boolean estTravaille = Boolean.TRUE;

    @Column(name = "nombre_heures", nullable = false)
    private BigDecimal nombreHeures = BigDecimal.ZERO;

    @Column(name = "commentaire")
    private String commentaire;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Integer getAnnee() {
        return annee;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
    }

    public LocalDate getDateJour() {
        return dateJour;
    }

    public void setDateJour(LocalDate dateJour) {
        this.dateJour = dateJour;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeJour() {
        return typeJour;
    }

    public void setTypeJour(String typeJour) {
        this.typeJour = typeJour;
    }

    public Boolean getEstTravaille() {
        return estTravaille;
    }

    public void setEstTravaille(Boolean estTravaille) {
        this.estTravaille = estTravaille;
    }

    public BigDecimal getNombreHeures() {
        return nombreHeures;
    }

    public void setNombreHeures(BigDecimal nombreHeures) {
        this.nombreHeures = nombreHeures;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
}
