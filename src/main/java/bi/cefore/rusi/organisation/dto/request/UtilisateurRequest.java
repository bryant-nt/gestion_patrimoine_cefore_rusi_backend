// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour utilisateurs.
 */
public class UtilisateurRequest {

    private Long entiteId;

    @NotBlank(message = "Nom est obligatoire")
    @Size(max = 100)
    private String nom;

    @NotBlank(message = "Prenom est obligatoire")
    @Size(max = 100)
    private String prenom;

    @NotBlank(message = "Nom utilisateur est obligatoire")
    @Size(max = 80)
    private String nomUtilisateur;

    @NotBlank(message = "Email est obligatoire")
    @Size(max = 150)
    @Email
    private String email;

    @Size(max = 30)
    private String telephone;

    @Size(max = 255)
    private String photo;

    @Pattern(regexp = "ACTIF|INACTIF|BLOQUE", message = "Valeurs autorisées : ACTIF, INACTIF, BLOQUE")
    private String statut;

    private LocalDateTime derniereConnexion;

    private Boolean changementMotDePasse;

    private Long employeId;

    private Integer tentativesEchec;

    private LocalDateTime dateVerrouillage;

    private Boolean mfaActive;

    private LocalDateTime dateChangementMotDePasse;

    private LocalDateTime dateExpirationReinitialisation;

    @Size(min = 8, max = 100)
    private String motDePasse;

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

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
}
