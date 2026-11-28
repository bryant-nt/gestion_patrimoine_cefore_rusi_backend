// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour demandes achat lignes.
 */
public class DemandeAchatLigneRequest {

    @NotNull(message = "Demande achat est obligatoire")
    private Long demandeAchatId;

    private Long articleId;

    @NotBlank(message = "Designation est obligatoire")
    @Size(max = 255)
    private String designation;

    private String description;

    @NotNull(message = "Quantite est obligatoire")
    private BigDecimal quantite;

    private Long uniteMesureId;

    private BigDecimal prixUnitaireEstime;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantEstime;

    private Long budgetId;

    private Long ligneBudgetaireId;

    private Long projetId;

    private String observation;

    private Integer ordreLigne;

    public Long getDemandeAchatId() {
        return demandeAchatId;
    }

    public void setDemandeAchatId(Long demandeAchatId) {
        this.demandeAchatId = demandeAchatId;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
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

    public BigDecimal getPrixUnitaireEstime() {
        return prixUnitaireEstime;
    }

    public void setPrixUnitaireEstime(BigDecimal prixUnitaireEstime) {
        this.prixUnitaireEstime = prixUnitaireEstime;
    }

    public BigDecimal getMontantEstime() {
        return montantEstime;
    }

    public void setMontantEstime(BigDecimal montantEstime) {
        this.montantEstime = montantEstime;
    }

    public Long getBudgetId() {
        return budgetId;
    }

    public void setBudgetId(Long budgetId) {
        this.budgetId = budgetId;
    }

    public Long getLigneBudgetaireId() {
        return ligneBudgetaireId;
    }

    public void setLigneBudgetaireId(Long ligneBudgetaireId) {
        this.ligneBudgetaireId = ligneBudgetaireId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public Integer getOrdreLigne() {
        return ordreLigne;
    }

    public void setOrdreLigne(Integer ordreLigne) {
        this.ordreLigne = ordreLigne;
    }
}
