// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Tiers clients — table `tiers_clients`.
 */
@Entity
@Table(name = "tiers_clients")
public class TiersClient extends BaseEntity {

    @Column(name = "tiers_id", nullable = false)
    private Long tiersId;

    @Column(name = "compte_collectif_id")
    private Long compteCollectifId;

    @Column(name = "compte_auxiliaire")
    private String compteAuxiliaire;

    @Column(name = "code_client")
    private String codeClient;

    @Column(name = "limite_credit")
    private BigDecimal limiteCredit;

    @Column(name = "conditions_paiement")
    private String conditionsPaiement;

    @Column(name = "solde_initial", nullable = false)
    private BigDecimal soldeInitial = BigDecimal.ZERO;

    @Column(name = "statut_client")
    private String statutClient = "ACTIF";

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public String getCodeClient() {
        return codeClient;
    }

    public void setCodeClient(String codeClient) {
        this.codeClient = codeClient;
    }

    public BigDecimal getLimiteCredit() {
        return limiteCredit;
    }

    public void setLimiteCredit(BigDecimal limiteCredit) {
        this.limiteCredit = limiteCredit;
    }

    public String getConditionsPaiement() {
        return conditionsPaiement;
    }

    public void setConditionsPaiement(String conditionsPaiement) {
        this.conditionsPaiement = conditionsPaiement;
    }

    public BigDecimal getSoldeInitial() {
        return soldeInitial;
    }

    public void setSoldeInitial(BigDecimal soldeInitial) {
        this.soldeInitial = soldeInitial;
    }

    public String getStatutClient() {
        return statutClient;
    }

    public void setStatutClient(String statutClient) {
        this.statutClient = statutClient;
    }

    public Long getCompteCollectifId() {
        return compteCollectifId;
    }

    public void setCompteCollectifId(Long compteCollectifId) {
        this.compteCollectifId = compteCollectifId;
    }

    public String getCompteAuxiliaire() {
        return compteAuxiliaire;
    }

    public void setCompteAuxiliaire(String compteAuxiliaire) {
        this.compteAuxiliaire = compteAuxiliaire;
    }
}
