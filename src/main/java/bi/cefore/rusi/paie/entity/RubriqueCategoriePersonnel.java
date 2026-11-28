// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Rubriques catégories personnel — table `rubriques_categories_personnel`.
 */
@Entity
@Table(name = "rubriques_categories_personnel")
public class RubriqueCategoriePersonnel extends BaseEntity {

    @Column(name = "rubrique_id", nullable = false)
    private Long rubriqueId;

    @Column(name = "categorie_personnel_id", nullable = false)
    private Long categoriePersonnelId;

    @Column(name = "montant_defaut")
    private BigDecimal montantDefaut;

    @Column(name = "taux_defaut")
    private BigDecimal tauxDefaut;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "est_obligatoire", nullable = false)
    private Boolean estObligatoire = Boolean.FALSE;

    public Long getRubriqueId() {
        return rubriqueId;
    }

    public void setRubriqueId(Long rubriqueId) {
        this.rubriqueId = rubriqueId;
    }

    public Long getCategoriePersonnelId() {
        return categoriePersonnelId;
    }

    public void setCategoriePersonnelId(Long categoriePersonnelId) {
        this.categoriePersonnelId = categoriePersonnelId;
    }

    public BigDecimal getMontantDefaut() {
        return montantDefaut;
    }

    public void setMontantDefaut(BigDecimal montantDefaut) {
        this.montantDefaut = montantDefaut;
    }

    public BigDecimal getTauxDefaut() {
        return tauxDefaut;
    }

    public void setTauxDefaut(BigDecimal tauxDefaut) {
        this.tauxDefaut = tauxDefaut;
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

    public Boolean getEstObligatoire() {
        return estObligatoire;
    }

    public void setEstObligatoire(Boolean estObligatoire) {
        this.estObligatoire = estObligatoire;
    }
}
