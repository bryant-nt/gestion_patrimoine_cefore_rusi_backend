// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour tiers bénéficiaires.
 */
public class TiersBeneficiaireRequest {

    @NotNull(message = "Tiers est obligatoire")
    private Long tiersId;

    @Size(max = 100)
    private String categorieBeneficiaire;

    @Size(max = 100)
    private String numeroDossier;

    private LocalDate dateInscription;

    @Size(max = 30)
    private String statutBeneficiaire;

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
