// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour rapprochements bancaires lignes.
 */
public class RapprochementBancaireLigneRequest {

    private Long rapprochementBancaireId;

    private Long operationBancaireId;

    private Long releveBancaireLigneId;

    @NotNull(message = "Montant rapproche est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRapproche;

    @NotBlank(message = "Type correspondance est obligatoire")
    @Size(max = 30)
    private String typeCorrespondance;

    private BigDecimal ecart;

    private String motifEcart;

    @Size(max = 30)
    private String statut;

    public Long getRapprochementBancaireId() {
        return rapprochementBancaireId;
    }

    public void setRapprochementBancaireId(Long rapprochementBancaireId) {
        this.rapprochementBancaireId = rapprochementBancaireId;
    }

    public Long getOperationBancaireId() {
        return operationBancaireId;
    }

    public void setOperationBancaireId(Long operationBancaireId) {
        this.operationBancaireId = operationBancaireId;
    }

    public Long getReleveBancaireLigneId() {
        return releveBancaireLigneId;
    }

    public void setReleveBancaireLigneId(Long releveBancaireLigneId) {
        this.releveBancaireLigneId = releveBancaireLigneId;
    }

    public BigDecimal getMontantRapproche() {
        return montantRapproche;
    }

    public void setMontantRapproche(BigDecimal montantRapproche) {
        this.montantRapproche = montantRapproche;
    }

    public String getTypeCorrespondance() {
        return typeCorrespondance;
    }

    public void setTypeCorrespondance(String typeCorrespondance) {
        this.typeCorrespondance = typeCorrespondance;
    }

    public BigDecimal getEcart() {
        return ecart;
    }

    public void setEcart(BigDecimal ecart) {
        this.ecart = ecart;
    }

    public String getMotifEcart() {
        return motifEcart;
    }

    public void setMotifEcart(String motifEcart) {
        this.motifEcart = motifEcart;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
