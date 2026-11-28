// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour tiers bancaires.
 */
public class TiersBancaireRequest {

    private Long tiersId;

    private Long banqueId;

    @NotBlank(message = "Nom titulaire est obligatoire")
    @Size(max = 150)
    private String nomTitulaire;

    @Size(max = 255)
    private String numeroCompte;

    @Size(max = 255)
    private String iban;

    @Size(max = 20)
    private String swiftBic;

    private Long deviseId;

    private Boolean estPrincipal;

    @Size(max = 20)
    private String statut;

    @Size(max = 40)
    private String numeroMasque;

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public Long getBanqueId() {
        return banqueId;
    }

    public void setBanqueId(Long banqueId) {
        this.banqueId = banqueId;
    }

    public String getNomTitulaire() {
        return nomTitulaire;
    }

    public void setNomTitulaire(String nomTitulaire) {
        this.nomTitulaire = nomTitulaire;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }

    public void setNumeroCompte(String numeroCompte) {
        this.numeroCompte = numeroCompte;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getSwiftBic() {
        return swiftBic;
    }

    public void setSwiftBic(String swiftBic) {
        this.swiftBic = swiftBic;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Boolean getEstPrincipal() {
        return estPrincipal;
    }

    public void setEstPrincipal(Boolean estPrincipal) {
        this.estPrincipal = estPrincipal;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getNumeroMasque() {
        return numeroMasque;
    }

    public void setNumeroMasque(String numeroMasque) {
        this.numeroMasque = numeroMasque;
    }
}
