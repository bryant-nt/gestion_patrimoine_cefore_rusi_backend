// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour signataires.
 */
public class SignataireRequest {

    private Long entiteId;

    @NotNull(message = "Utilisateur est obligatoire")
    private Long utilisateurId;

    private Long circuitSignatureId;

    @Size(max = 150)
    private String fonctionSignataire;

    @Size(max = 50)
    private String niveauAutorisation;

    @Size(max = 255)
    private String identifiantCertificat;

    @Size(max = 200)
    private String prestataireCertificat;

    private LocalDate dateDebutValidite;

    private LocalDate dateFinValidite;

    private Boolean estActif;

    private Long autorisePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getCircuitSignatureId() {
        return circuitSignatureId;
    }

    public void setCircuitSignatureId(Long circuitSignatureId) {
        this.circuitSignatureId = circuitSignatureId;
    }

    public String getFonctionSignataire() {
        return fonctionSignataire;
    }

    public void setFonctionSignataire(String fonctionSignataire) {
        this.fonctionSignataire = fonctionSignataire;
    }

    public String getNiveauAutorisation() {
        return niveauAutorisation;
    }

    public void setNiveauAutorisation(String niveauAutorisation) {
        this.niveauAutorisation = niveauAutorisation;
    }

    public String getIdentifiantCertificat() {
        return identifiantCertificat;
    }

    public void setIdentifiantCertificat(String identifiantCertificat) {
        this.identifiantCertificat = identifiantCertificat;
    }

    public String getPrestataireCertificat() {
        return prestataireCertificat;
    }

    public void setPrestataireCertificat(String prestataireCertificat) {
        this.prestataireCertificat = prestataireCertificat;
    }

    public LocalDate getDateDebutValidite() {
        return dateDebutValidite;
    }

    public void setDateDebutValidite(LocalDate dateDebutValidite) {
        this.dateDebutValidite = dateDebutValidite;
    }

    public LocalDate getDateFinValidite() {
        return dateFinValidite;
    }

    public void setDateFinValidite(LocalDate dateFinValidite) {
        this.dateFinValidite = dateFinValidite;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }

    public Long getAutorisePar() {
        return autorisePar;
    }

    public void setAutorisePar(Long autorisePar) {
        this.autorisePar = autorisePar;
    }
}
