// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour horodatages signature.
 */
public class HorodatageSignatureRequest {

    @NotNull(message = "Signature electronique est obligatoire")
    private Long signatureElectroniqueId;

    @NotBlank(message = "Reference horodatage est obligatoire")
    @Size(max = 255)
    private String referenceHorodatage;

    private LocalDateTime dateHeureUtc;

    @Size(max = 50)
    private String fuseauHoraire;

    @Size(max = 200)
    private String autoriteHorodatage;

    @Size(max = 64)
    private String empreinteDocument;

    private String jetonHorodatage;

    @Size(max = 100)
    private String algorithme;

    @Size(max = 30)
    private String statutValidation;

    private LocalDateTime dateVerification;

    public Long getSignatureElectroniqueId() {
        return signatureElectroniqueId;
    }

    public void setSignatureElectroniqueId(Long signatureElectroniqueId) {
        this.signatureElectroniqueId = signatureElectroniqueId;
    }

    public String getReferenceHorodatage() {
        return referenceHorodatage;
    }

    public void setReferenceHorodatage(String referenceHorodatage) {
        this.referenceHorodatage = referenceHorodatage;
    }

    public LocalDateTime getDateHeureUtc() {
        return dateHeureUtc;
    }

    public void setDateHeureUtc(LocalDateTime dateHeureUtc) {
        this.dateHeureUtc = dateHeureUtc;
    }

    public String getFuseauHoraire() {
        return fuseauHoraire;
    }

    public void setFuseauHoraire(String fuseauHoraire) {
        this.fuseauHoraire = fuseauHoraire;
    }

    public String getAutoriteHorodatage() {
        return autoriteHorodatage;
    }

    public void setAutoriteHorodatage(String autoriteHorodatage) {
        this.autoriteHorodatage = autoriteHorodatage;
    }

    public String getEmpreinteDocument() {
        return empreinteDocument;
    }

    public void setEmpreinteDocument(String empreinteDocument) {
        this.empreinteDocument = empreinteDocument;
    }

    public String getJetonHorodatage() {
        return jetonHorodatage;
    }

    public void setJetonHorodatage(String jetonHorodatage) {
        this.jetonHorodatage = jetonHorodatage;
    }

    public String getAlgorithme() {
        return algorithme;
    }

    public void setAlgorithme(String algorithme) {
        this.algorithme = algorithme;
    }

    public String getStatutValidation() {
        return statutValidation;
    }

    public void setStatutValidation(String statutValidation) {
        this.statutValidation = statutValidation;
    }

    public LocalDateTime getDateVerification() {
        return dateVerification;
    }

    public void setDateVerification(LocalDateTime dateVerification) {
        this.dateVerification = dateVerification;
    }
}
