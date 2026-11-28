// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour commandes achat lignes.
 */
public class CommandeAchatLigneRequest {

    @NotNull(message = "Commande achat est obligatoire")
    private Long commandeAchatId;

    private Long articleId;

    @NotBlank(message = "Designation est obligatoire")
    @Size(max = 255)
    private String designation;

    private String description;

    @NotNull(message = "Quantite commandee est obligatoire")
    private BigDecimal quantiteCommandee;

    private Long uniteMesureId;

    @NotNull(message = "Prix unitaire est obligatoire")
    private BigDecimal prixUnitaire;

    private BigDecimal tauxTaxe;

    @NotNull(message = "Montant ht est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantHt;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTaxe;

    @NotNull(message = "Montant ttc est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTtc;

    private BigDecimal quantiteRecue;

    private BigDecimal quantiteFacturee;

    private Long ligneBudgetaireId;

    private Long projetId;

    private Integer ordreLigne;

    public Long getCommandeAchatId() {
        return commandeAchatId;
    }

    public void setCommandeAchatId(Long commandeAchatId) {
        this.commandeAchatId = commandeAchatId;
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

    public BigDecimal getQuantiteCommandee() {
        return quantiteCommandee;
    }

    public void setQuantiteCommandee(BigDecimal quantiteCommandee) {
        this.quantiteCommandee = quantiteCommandee;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(BigDecimal prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public BigDecimal getTauxTaxe() {
        return tauxTaxe;
    }

    public void setTauxTaxe(BigDecimal tauxTaxe) {
        this.tauxTaxe = tauxTaxe;
    }

    public BigDecimal getMontantHt() {
        return montantHt;
    }

    public void setMontantHt(BigDecimal montantHt) {
        this.montantHt = montantHt;
    }

    public BigDecimal getMontantTaxe() {
        return montantTaxe;
    }

    public void setMontantTaxe(BigDecimal montantTaxe) {
        this.montantTaxe = montantTaxe;
    }

    public BigDecimal getMontantTtc() {
        return montantTtc;
    }

    public void setMontantTtc(BigDecimal montantTtc) {
        this.montantTtc = montantTtc;
    }

    public BigDecimal getQuantiteRecue() {
        return quantiteRecue;
    }

    public void setQuantiteRecue(BigDecimal quantiteRecue) {
        this.quantiteRecue = quantiteRecue;
    }

    public BigDecimal getQuantiteFacturee() {
        return quantiteFacturee;
    }

    public void setQuantiteFacturee(BigDecimal quantiteFacturee) {
        this.quantiteFacturee = quantiteFacturee;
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

    public Integer getOrdreLigne() {
        return ordreLigne;
    }

    public void setOrdreLigne(Integer ordreLigne) {
        this.ordreLigne = ordreLigne;
    }
}
