// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Signataires — table `signataires`.
 */
@Entity
@Table(name = "signataires")
public class Signataire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "utilisateur_id", nullable = false)
    private Long utilisateurId;

    @Column(name = "circuit_signature_id")
    private Long circuitSignatureId;

    @Column(name = "fonction_signataire")
    private String fonctionSignataire;

    @Column(name = "niveau_autorisation")
    private String niveauAutorisation;

    @Column(name = "identifiant_certificat")
    private String identifiantCertificat;

    @Column(name = "prestataire_certificat")
    private String prestataireCertificat;

    @Column(name = "date_debut_validite")
    private LocalDate dateDebutValidite;

    @Column(name = "date_fin_validite")
    private LocalDate dateFinValidite;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

    @Column(name = "autorise_par")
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
