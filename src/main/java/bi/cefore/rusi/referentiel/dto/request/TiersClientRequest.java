// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour tiers clients.
 */
public class TiersClientRequest {

    @NotNull(message = "Tiers est obligatoire")
    private Long tiersId;

    private Long compteCollectifId;

    @Size(max = 30)
    private String codeClient;

    private BigDecimal limiteCredit;

    @Size(max = 150)
    private String conditionsPaiement;

    private BigDecimal soldeInitial;

    @Size(max = 30)
    private String statutClient;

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
}
