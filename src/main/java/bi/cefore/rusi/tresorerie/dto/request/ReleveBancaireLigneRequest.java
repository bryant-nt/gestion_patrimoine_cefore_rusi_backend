// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour relevés bancaires lignes.
 */
public class ReleveBancaireLigneRequest {

    private Long releveBancaireId;

    @NotNull(message = "Numero ligne est obligatoire")
    private Integer numeroLigne;

    private LocalDate dateOperation;

    private LocalDate dateValeur;

    @Size(max = 150)
    private String referenceBanque;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 255)
    private String libelle;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal debit;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal credit;

    private BigDecimal solde;

    private Long deviseId;

    @Size(max = 128)
    private String empreinteOperation;

    @Size(max = 30)
    private String statutRapprochement;

    public Long getReleveBancaireId() {
        return releveBancaireId;
    }

    public void setReleveBancaireId(Long releveBancaireId) {
        this.releveBancaireId = releveBancaireId;
    }

    public Integer getNumeroLigne() {
        return numeroLigne;
    }

    public void setNumeroLigne(Integer numeroLigne) {
        this.numeroLigne = numeroLigne;
    }

    public LocalDate getDateOperation() {
        return dateOperation;
    }

    public void setDateOperation(LocalDate dateOperation) {
        this.dateOperation = dateOperation;
    }

    public LocalDate getDateValeur() {
        return dateValeur;
    }

    public void setDateValeur(LocalDate dateValeur) {
        this.dateValeur = dateValeur;
    }

    public String getReferenceBanque() {
        return referenceBanque;
    }

    public void setReferenceBanque(String referenceBanque) {
        this.referenceBanque = referenceBanque;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public BigDecimal getDebit() {
        return debit;
    }

    public void setDebit(BigDecimal debit) {
        this.debit = debit;
    }

    public BigDecimal getCredit() {
        return credit;
    }

    public void setCredit(BigDecimal credit) {
        this.credit = credit;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getEmpreinteOperation() {
        return empreinteOperation;
    }

    public void setEmpreinteOperation(String empreinteOperation) {
        this.empreinteOperation = empreinteOperation;
    }

    public String getStatutRapprochement() {
        return statutRapprochement;
    }

    public void setStatutRapprochement(String statutRapprochement) {
        this.statutRapprochement = statutRapprochement;
    }
}
