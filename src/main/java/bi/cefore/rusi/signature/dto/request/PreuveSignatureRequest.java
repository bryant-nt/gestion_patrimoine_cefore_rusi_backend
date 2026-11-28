// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour preuves signature.
 */
public class PreuveSignatureRequest {

    @NotNull(message = "Signature electronique est obligatoire")
    private Long signatureElectroniqueId;

    @NotBlank(message = "Type preuve est obligatoire")
    @Size(max = 50)
    private String typePreuve;

    @Size(max = 255)
    private String referencePreuve;

    private String description;

    @Size(max = 500)
    private String cheminStockage;

    @Size(max = 64)
    private String empreinteSha256;

    private String donneesValidation;

    private LocalDateTime dateGeneration;

    @Size(max = 200)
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
