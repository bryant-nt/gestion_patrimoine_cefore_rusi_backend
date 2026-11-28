// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Fermetures caisses — table `fermetures_caisses`.
 */
@Entity
@Table(name = "fermetures_caisses")
public class FermetureCaisse extends BaseEntity {

    @Column(name = "ouverture_caisse_id")
    private Long ouvertureCaisseId;

    @Column(name = "caisse_id")
    private Long caisseId;

    @Column(name = "date_fermeture", nullable = false)
    private LocalDateTime dateFermeture;

    @Column(name = "solde_theorique", nullable = false)
    private BigDecimal soldeTheorique;

    @Column(name = "solde_physique", nullable = false)
    private BigDecimal soldePhysique;

    @Column(name = "ecart", nullable = false)
    private BigDecimal ecart;

    @Column(name = "total_entrees", nullable = false)
    private BigDecimal totalEntrees = BigDecimal.ZERO;

    @Column(name = "total_sorties", nullable = false)
    private BigDecimal totalSorties = BigDecimal.ZERO;

    @Column(name = "ferme_par")
    private Long fermePar;

    @Column(name = "controle_par")
    private Long controlePar;

    @Column(name = "motif_ecart")
    private String motifEcart;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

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
