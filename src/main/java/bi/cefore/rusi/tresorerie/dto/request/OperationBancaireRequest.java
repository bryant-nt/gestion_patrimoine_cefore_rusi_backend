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
 * Données reçues du frontend pour opérations bancaires.
 */
public class OperationBancaireRequest {

    private Long entiteId;

    private Long compteBancaireId;

    private Long releveBancaireLigneId;

    private Long paiementId;

    private LocalDate dateOperation;

    private LocalDate dateValeur;

    @Size(max = 150)
    private String referenceBanque;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 255)
    private String libelle;

    @NotBlank(message = "Type opération est obligatoire")
    @Size(max = 30)
    private String typeOperation;

    @NotBlank(message = "Sens est obligatoire")
    @Size(max = 10)
    private String sens;

    @NotNull(message = "Montant est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montant;

    private Long deviseId;

    private BigDecimal fraisBancaires;

    @Size(max = 30)
    private String statutRapprochement;

    private Long pieceComptableId;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCompteBancaireId() {
        return compteBancaireId;
    }

    public void setCompteBancaireId(Long compteBancaireId) {
        this.compteBancaireId = compteBancaireId;
    }

    public Long getReleveBancaireLigneId() {
        return releveBancaireLigneId;
    }

    public void setReleveBancaireLigneId(Long releveBancaireLigneId) {
        this.releveBancaireLigneId = releveBancaireLigneId;
    }

    public Long getPaiementId() {
        return paiementId;
    }

    public void setPaiementId(Long paiementId) {
        this.paiementId = paiementId;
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

    public String getTypeOperation() {
        return typeOperation;
    }

    public void setTypeOperation(String typeOperation) {
        this.typeOperation = typeOperation;
    }

    public String getSens() {
        return sens;
    }

    public void setSens(String sens) {
        this.sens = sens;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public BigDecimal getFraisBancaires() {
        return fraisBancaires;
    }

    public void setFraisBancaires(BigDecimal fraisBancaires) {
        this.fraisBancaires = fraisBancaires;
    }

    public String getStatutRapprochement() {
        return statutRapprochement;
    }

    public void setStatutRapprochement(String statutRapprochement) {
        this.statutRapprochement = statutRapprochement;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }
}
