// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Tiers bénéficiaires — table `tiers_beneficiaires`.
 */
@Entity
@Table(name = "tiers_beneficiaires")
public class TiersBeneficiaire extends BaseEntity {

    @Column(name = "tiers_id", nullable = false)
    private Long tiersId;

    @Column(name = "categorie_beneficiaire")
    private String categorieBeneficiaire;

    @Column(name = "numero_dossier")
    private String numeroDossier;

    @Column(name = "date_inscription")
    private LocalDate dateInscription;

    @Column(name = "statut_beneficiaire")
    private String statutBeneficiaire = "ACTIF";

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public String getCategorieBeneficiaire() {
        return categorieBeneficiaire;
    }

    public void setCategorieBeneficiaire(String categorieBeneficiaire) {
        this.categorieBeneficiaire = categorieBeneficiaire;
    }

    public String getNumeroDossier() {
        return numeroDossier;
    }

    public void setNumeroDossier(String numeroDossier) {
        this.numeroDossier = numeroDossier;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }

    public String getStatutBeneficiaire() {
        return statutBeneficiaire;
    }

    public void setStatutBeneficiaire(String statutBeneficiaire) {
        this.statutBeneficiaire = statutBeneficiaire;
    }
}
