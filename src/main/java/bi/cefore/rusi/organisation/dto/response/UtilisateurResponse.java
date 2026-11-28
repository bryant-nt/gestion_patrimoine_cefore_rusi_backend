// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour utilisateurs.
 */
public class UtilisateurResponse {

    private Long id;
    private Long entiteId;
    private String nom;
    private String prenom;
    private String nomUtilisateur;
    private String email;
    private String telephone;
    private String photo;
    private String statut;
    private LocalDateTime derniereConnexion;
    private Boolean changementMotDePasse;
    private Long employeId;
    private Integer tentativesEchec;
    private LocalDateTime dateVerrouillage;
    private Boolean mfaActive;
    private LocalDateTime dateChangementMotDePasse;
    private LocalDateTime dateExpirationReinitialisation;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Long version;
    private LocalDateTime deletedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getDateChangementMotDePasse() {
        return dateChangementMotDePasse;
    }

    public void setDateChangementMotDePasse(LocalDateTime dateChangementMotDePasse) {
        this.dateChangementMotDePasse = dateChangementMotDePasse;
    }

    public LocalDateTime getDateExpirationReinitialisation() {
        return dateExpirationReinitialisation;
    }

    public void setDateExpirationReinitialisation(LocalDateTime dateExpirationReinitialisation) {
        this.dateExpirationReinitialisation = dateExpirationReinitialisation;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }
}
