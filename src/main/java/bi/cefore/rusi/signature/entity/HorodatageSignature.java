// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Horodatages signature — table `horodatages_signature`.
 */
@Entity
@Table(name = "horodatages_signature")
public class HorodatageSignature extends BaseEntity {

    @Column(name = "signature_electronique_id", nullable = false)
    private Long signatureElectroniqueId;

    @Column(name = "reference_horodatage", nullable = false)
    private String referenceHorodatage;

    @Column(name = "date_heure_utc", nullable = false)
    private LocalDateTime dateHeureUtc;

    @Column(name = "fuseau_horaire")
    private String fuseauHoraire = "UTC";

    @Column(name = "autorite_horodatage")
    private String autoriteHorodatage;

    @Column(name = "empreinte_document")
    private String empreinteDocument;

    @Column(name = "jeton_horodatage")
    private String jetonHorodatage;

    @Column(name = "algorithme")
    private String algorithme;

    @Column(name = "statut_validation")
    private String statutValidation = "A_VERIFIER";

    @Column(name = "date_verification")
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
