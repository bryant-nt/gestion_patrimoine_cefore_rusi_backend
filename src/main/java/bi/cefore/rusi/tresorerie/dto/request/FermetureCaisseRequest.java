// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour fermetures caisses.
 */
public class FermetureCaisseRequest {

    private Long ouvertureCaisseId;

    private Long caisseId;

    private LocalDateTime dateFermeture;

    @NotNull(message = "Solde theorique est obligatoire")
    private BigDecimal soldeTheorique;

    @NotNull(message = "Solde physique est obligatoire")
    private BigDecimal soldePhysique;

    @NotNull(message = "Ecart est obligatoire")
    private BigDecimal ecart;

    private BigDecimal totalEntrees;

    private BigDecimal totalSorties;

    private Long fermePar;

    private Long controlePar;

    private String motifEcart;

    @Size(max = 30)
    private String statut;

    public Long getOuvertureCaisseId() {
        return ouvertureCaisseId;
    }

    public void setOuvertureCaisseId(Long ouvertureCaisseId) {
        this.ouvertureCaisseId = ouvertureCaisseId;
    }

    public Long getCaisseId() {
        return caisseId;
    }

    public void setCaisseId(Long caisseId) {
        this.caisseId = caisseId;
    }

    public LocalDateTime getDateFermeture() {
        return dateFermeture;
    }

    public void setDateFermeture(LocalDateTime dateFermeture) {
        this.dateFermeture = dateFermeture;
    }

    public BigDecimal getSoldeTheorique() {
        return soldeTheorique;
    }

    public void setSoldeTheorique(BigDecimal soldeTheorique) {
        this.soldeTheorique = soldeTheorique;
    }

    public BigDecimal getSoldePhysique() {
        return soldePhysique;
    }

    public void setSoldePhysique(BigDecimal soldePhysique) {
        this.soldePhysique = soldePhysique;
    }

    public BigDecimal getEcart() {
        return ecart;
    }

    public void setEcart(BigDecimal ecart) {
        this.ecart = ecart;
    }

    public BigDecimal getTotalEntrees() {
        return totalEntrees;
    }

    public void setTotalEntrees(BigDecimal totalEntrees) {
        this.totalEntrees = totalEntrees;
    }

    public BigDecimal getTotalSorties() {
        return totalSorties;
    }

    public void setTotalSorties(BigDecimal totalSorties) {
        this.totalSorties = totalSorties;
    }

    public Long getFermePar() {
        return fermePar;
    }

    public void setFermePar(Long fermePar) {
        this.fermePar = fermePar;
    }

    public Long getControlePar() {
        return controlePar;
    }

    public void setControlePar(Long controlePar) {
        this.controlePar = controlePar;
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
