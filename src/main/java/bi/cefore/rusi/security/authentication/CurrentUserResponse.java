package bi.cefore.rusi.security.authentication;

import java.util.List;
import java.util.Set;

/**
 * Profil de l'utilisateur connecté, ses rôles, permissions et entités.
 */
public class CurrentUserResponse {

    private Long id;
    private String nomUtilisateur;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String photo;
    private Long entiteId;
    private Long employeId;
    private Boolean mfaActive;
    private Boolean superAdmin;
    private Boolean toutesEntites;
    private List<Long> entitesAutorisees;
    private Set<String> roles;
    private Set<String> permissions;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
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

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getEmployeId() {
        return employeId;
    }

    public void setEmployeId(Long employeId) {
        this.employeId = employeId;
    }

    public Boolean getMfaActive() {
        return mfaActive;
    }

    public void setMfaActive(Boolean mfaActive) {
        this.mfaActive = mfaActive;
    }

    public Boolean getSuperAdmin() {
        return superAdmin;
    }

    public void setSuperAdmin(Boolean superAdmin) {
        this.superAdmin = superAdmin;
    }

    public Boolean getToutesEntites() {
        return toutesEntites;
    }

    public void setToutesEntites(Boolean toutesEntites) {
        this.toutesEntites = toutesEntites;
    }

    public List<Long> getEntitesAutorisees() {
        return entitesAutorisees;
    }

    public void setEntitesAutorisees(List<Long> entitesAutorisees) {
        this.entitesAutorisees = entitesAutorisees;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }

    public Set<String> getPermissions() {
        return permissions;
    }

    public void setPermissions(Set<String> permissions) {
        this.permissions = permissions;
    }

}
