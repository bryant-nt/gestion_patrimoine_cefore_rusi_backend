// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Preuves signature — table `preuves_signature`.
 */
@Entity
@Table(name = "preuves_signature")
public class PreuveSignature extends BaseEntity {

    @Column(name = "signature_electronique_id", nullable = false)
    private Long signatureElectroniqueId;

    @Column(name = "type_preuve", nullable = false)
    private String typePreuve;

    @Column(name = "reference_preuve")
    private String referencePreuve;

    @Column(name = "description")
    private String description;

    @Column(name = "chemin_stockage")
    private String cheminStockage;

    @Column(name = "empreinte_sha256")
    private String empreinteSha256;

    @Column(name = "donnees_validation", columnDefinition = "json")
    private String donneesValidation;

    @Column(name = "date_generation", nullable = false)
    private LocalDateTime dateGeneration;

    @Column(name = "prestataire")
    private String prestataire;

    public Long getSignatureElectroniqueId() {
        return signatureElectroniqueId;
    }

    public void setSignatureElectroniqueId(Long signatureElectroniqueId) {
        this.signatureElectroniqueId = signatureElectroniqueId;
    }

    public String getTypePreuve() {
        return typePreuve;
    }

    public void setTypePreuve(String typePreuve) {
        this.typePreuve = typePreuve;
    }

    public String getReferencePreuve() {
        return referencePreuve;
    }

    public void setReferencePreuve(String referencePreuve) {
        this.referencePreuve = referencePreuve;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCheminStockage() {
        return cheminStockage;
    }

    public void setCheminStockage(String cheminStockage) {
        this.cheminStockage = cheminStockage;
    }

    public String getEmpreinteSha256() {
        return empreinteSha256;
    }

    public void setEmpreinteSha256(String empreinteSha256) {
        this.empreinteSha256 = empreinteSha256;
    }

    public String getDonneesValidation() {
        return donneesValidation;
    }

    public void setDonneesValidation(String donneesValidation) {
        this.donneesValidation = donneesValidation;
    }

    public LocalDateTime getDateGeneration() {
        return dateGeneration;
    }

    public void setDateGeneration(LocalDateTime dateGeneration) {
        this.dateGeneration = dateGeneration;
    }

    public String getPrestataire() {
        return prestataire;
    }

    public void setPrestataire(String prestataire) {
        this.prestataire = prestataire;
    }
}
