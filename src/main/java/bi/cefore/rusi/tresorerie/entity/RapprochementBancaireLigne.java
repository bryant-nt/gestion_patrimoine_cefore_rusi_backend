// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Rapprochements bancaires lignes — table `rapprochements_bancaires_lignes`.
 */
@Entity
@Table(name = "rapprochements_bancaires_lignes")
public class RapprochementBancaireLigne extends BaseEntity {

    @Column(name = "rapprochement_bancaire_id")
    private Long rapprochementBancaireId;

    @Column(name = "operation_bancaire_id")
    private Long operationBancaireId;

    @Column(name = "releve_bancaire_ligne_id")
    private Long releveBancaireLigneId;

    @Column(name = "montant_rapproche", nullable = false)
    private BigDecimal montantRapproche;

    @Column(name = "type_correspondance", nullable = false)
    private String typeCorrespondance;

    @Column(name = "ecart", nullable = false)
    private BigDecimal ecart = BigDecimal.ZERO;

    @Column(name = "motif_ecart")
    private String motifEcart;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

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
