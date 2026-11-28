// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Lettrages lignes — table `lettrages_lignes`.
 */
@Entity
@Table(name = "lettrages_lignes")
public class LettrageLigne extends BaseEntity {

    @Column(name = "lettrage_id")
    private Long lettrageId;

    @Column(name = "piece_comptable_ligne_id")
    private Long pieceComptableLigneId;

    @Column(name = "montant_lettrage", nullable = false)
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
