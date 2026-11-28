// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour rubriques catégories personnel.
 */
public class RubriqueCategoriePersonnelRequest {

    @NotNull(message = "Rubrique est obligatoire")
    private Long rubriqueId;

    @NotNull(message = "Catégorie personnel est obligatoire")
    private Long categoriePersonnelId;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantDefaut;

    private BigDecimal tauxDefaut;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private Boolean estObligatoire;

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
