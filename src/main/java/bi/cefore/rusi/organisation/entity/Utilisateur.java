// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Utilisateurs — table `utilisateurs`.
 */
@Entity
@Table(name = "utilisateurs")
public class Utilisateur extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "nom", nullable = false)
    private String nom;

    @Column(name = "prenom", nullable = false)
    private String prenom;

    @Column(name = "nom_utilisateur", nullable = false)
    private String nomUtilisateur;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "mot_de_passe_hash", nullable = false)
    private String motDePasseHash;

    @Column(name = "photo")
    private String photo;

    @Column(name = "statut")
    private String statut = "ACTIF";

    @Column(name = "derniere_connexion")
    private LocalDateTime derniereConnexion;

    @Column(name = "changement_mot_de_passe", nullable = false)
    private Boolean changementMotDePasse = Boolean.FALSE;

    @Column(name = "employe_id")
    private Long employeId;

    @Column(name = "tentatives_echec", nullable = false)
    private Integer tentativesEchec = Integer.valueOf(0);

    @Column(name = "date_verrouillage")
    private LocalDateTime dateVerrouillage;

    @Column(name = "mfa_active", nullable = false)
    private Boolean mfaActive = Boolean.FALSE;

    @Column(name = "mfa_secret")
    private String mfaSecret;

    @Column(name = "date_changement_mot_de_passe")
    private LocalDateTime dateChangementMotDePasse;

    @Column(name = "jeton_reinitialisation_hash")
    private String jetonReinitialisationHash;

    @Column(name = "date_expiration_reinitialisation")
    private LocalDateTime dateExpirationReinitialisation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getMotDePasseHash() {
        return motDePasseHash;
    }

    public void setMotDePasseHash(String motDePasseHash) {
        this.motDePasseHash = motDePasseHash;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDateTime getDerniereConnexion() {
        return derniereConnexion;
    }

    public void setDerniereConnexion(LocalDateTime derniereConnexion) {
        this.derniereConnexion = derniereConnexion;
    }

    public Boolean getChangementMotDePasse() {
        return changementMotDePasse;
    }

    public void setChangementMotDePasse(Boolean changementMotDePasse) {
        this.changementMotDePasse = changementMotDePasse;
    }

    public Long getEmployeId() {
        return employeId;
    }

    public void setEmployeId(Long employeId) {
        this.employeId = employeId;
    }

    public Integer getTentativesEchec() {
        return tentativesEchec;
    }

    public void setTentativesEchec(Integer tentativesEchec) {
        this.tentativesEchec = tentativesEchec;
    }

    public LocalDateTime getDateVerrouillage() {
        return dateVerrouillage;
    }

    public void setDateVerrouillage(LocalDateTime dateVerrouillage) {
        this.dateVerrouillage = dateVerrouillage;
    }

    public Boolean getMfaActive() {
        return mfaActive;
    }

    public void setMfaActive(Boolean mfaActive) {
        this.mfaActive = mfaActive;
    }

    public String getMfaSecret() {
        return mfaSecret;
    }

    public void setMfaSecret(String mfaSecret) {
        this.mfaSecret = mfaSecret;
    }

    public LocalDateTime getDateChangementMotDePasse() {
        return dateChangementMotDePasse;
    }

    public void setDateChangementMotDePasse(LocalDateTime dateChangementMotDePasse) {
        this.dateChangementMotDePasse = dateChangementMotDePasse;
    }

    public String getJetonReinitialisationHash() {
        return jetonReinitialisationHash;
    }

    public void setJetonReinitialisationHash(String jetonReinitialisationHash) {
        this.jetonReinitialisationHash = jetonReinitialisationHash;
    }

    public LocalDateTime getDateExpirationReinitialisation() {
        return dateExpirationReinitialisation;
    }

    public void setDateExpirationReinitialisation(LocalDateTime dateExpirationReinitialisation) {
        this.dateExpirationReinitialisation = dateExpirationReinitialisation;
    }
}
