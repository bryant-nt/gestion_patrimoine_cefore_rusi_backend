// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Répartitions coûts lignes — table `repartitions_couts_lignes`.
 */
@Entity
@Table(name = "repartitions_couts_lignes")
public class RepartitionCoutLigne extends BaseEntity {

    @Column(name = "repartition_cout_id", nullable = false)
    private Long repartitionCoutId;

    @Column(name = "projet_id")
    private Long projetId;

    @Column(name = "activite_projet_id")
    private Long activiteProjetId;

    @Column(name = "centre_cout_id")
    private Long centreCoutId;

    @Column(name = "axe_analytique_id")
    private Long axeAnalytiqueId;

    @Column(name = "pourcentage", nullable = false)
    private BigDecimal pourcentage;

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "description")
    private String description;

    public Long getRepartitionCoutId() {
        return repartitionCoutId;
    }

    public void setRepartitionCoutId(Long repartitionCoutId) {
        this.repartitionCoutId = repartitionCoutId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public Long getActiviteProjetId() {
        return activiteProjetId;
    }

    public void setActiviteProjetId(Long activiteProjetId) {
        this.activiteProjetId = activiteProjetId;
    }

    public Long getCentreCoutId() {
        return centreCoutId;
    }

    public void setCentreCoutId(Long centreCoutId) {
        this.centreCoutId = centreCoutId;
    }

    public Long getAxeAnalytiqueId() {
        return axeAnalytiqueId;
    }

    public void setAxeAnalytiqueId(Long axeAnalytiqueId) {
        this.axeAnalytiqueId = axeAnalytiqueId;
    }

    public BigDecimal getPourcentage() {
        return pourcentage;
    }

    public void setPourcentage(BigDecimal pourcentage) {
        this.pourcentage = pourcentage;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
