// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour projets prévisions coûts.
 */
public class ProjetPrevisionCoutRequest {

    @NotNull(message = "Projet prévision est obligatoire")
    private Long projetPrevisionId;

    @NotNull(message = "Catégorie cout est obligatoire")
    private Long categorieCoutId;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private String description;

    private BigDecimal quantite;

    private Long uniteMesureId;

    @NotNull(message = "Cout unitaire est obligatoire")
    private BigDecimal coutUnitaire;

    @NotNull(message = "Montant total est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTotal;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private LocalDate datePrevue;

    private String observation;

    public Long getProjetPrevisionId() {
        return projetPrevisionId;
    }

    public void setProjetPrevisionId(Long projetPrevisionId) {
        this.projetPrevisionId = projetPrevisionId;
    }

    public Long getCategorieCoutId() {
        return categorieCoutId;
    }

    public void setCategorieCoutId(Long categorieCoutId) {
        this.categorieCoutId = categorieCoutId;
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

    public BigDecimal getQuantite() {
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public BigDecimal getCoutUnitaire() {
        return coutUnitaire;
    }

    public void setCoutUnitaire(BigDecimal coutUnitaire) {
        this.coutUnitaire = coutUnitaire;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDatePrevue() {
        return datePrevue;
    }

    public void setDatePrevue(LocalDate datePrevue) {
        this.datePrevue = datePrevue;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
