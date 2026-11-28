// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import bi.cefore.rusi.shared.security.ChiffrementConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Tiers bancaires — table `tiers_bancaires`.
 */
@Entity
@Table(name = "tiers_bancaires")
public class TiersBancaire extends BaseEntity {

    @Column(name = "tiers_id")
    private Long tiersId;

    @Column(name = "banque_id")
    private Long banqueId;

    @Column(name = "nom_titulaire", nullable = false)
    private String nomTitulaire;

    @Column(name = "numero_compte", nullable = false)
    @Convert(converter = ChiffrementConverter.class)
    private String numeroCompte;

    @Column(name = "iban")
    @Convert(converter = ChiffrementConverter.class)
    private String iban;

    @Column(name = "swift_bic")
    private String swiftBic;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "est_principal", nullable = false)
    private Boolean estPrincipal = Boolean.FALSE;

    @Column(name = "statut")
    private String statut = "ACTIF";

    @Column(name = "numero_masque")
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
