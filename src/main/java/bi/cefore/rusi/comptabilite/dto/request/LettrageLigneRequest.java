// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour lettrages lignes.
 */
public class LettrageLigneRequest {

    private Long lettrageId;

    private Long pieceComptableLigneId;

    @NotNull(message = "Montant lettrage est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantLettrage;

    public Long getLettrageId() {
        return lettrageId;
    }

    public void setLettrageId(Long lettrageId) {
        this.lettrageId = lettrageId;
    }

    public Long getPieceComptableLigneId() {
        return pieceComptableLigneId;
    }

    public void setPieceComptableLigneId(Long pieceComptableLigneId) {
        this.pieceComptableLigneId = pieceComptableLigneId;
    }

    public BigDecimal getMontantLettrage() {
        return montantLettrage;
    }

    public void setMontantLettrage(BigDecimal montantLettrage) {
        this.montantLettrage = montantLettrage;
    }
}
