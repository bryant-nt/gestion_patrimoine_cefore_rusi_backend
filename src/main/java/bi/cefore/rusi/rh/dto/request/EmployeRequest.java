// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour employés.
 */
public class EmployeRequest {

    private Long entiteId;

    private Long utilisateurId;

    @NotBlank(message = "Matricule est obligatoire")
    @Size(max = 50)
    private String matricule;

    @NotBlank(message = "Nom est obligatoire")
    @Size(max = 100)
    private String nom;

    @NotBlank(message = "Prenom est obligatoire")
    @Size(max = 100)
    private String prenom;

    @Size(max = 200)
    private String nomComplet;

    @Pattern(regexp = "M|F|AUTRE", message = "Valeurs autorisées : M, F, AUTRE")
    private String sexe;

    private LocalDate dateNaissance;

    @Size(max = 150)
    private String lieuNaissance;

    @Size(max = 100)
    private String nationalite;

    @Size(max = 255)
    private String adresse;

    @Size(max = 30)
    private String telephone;

    @Size(max = 150)
    @Email
    private String emailPersonnel;

    @Size(max = 150)
    @Email
    private String emailProfessionnel;

    private Long categoriePersonnelId;

    private Long fonctionPersonnelId;

    private LocalDate dateRecrutement;

    private LocalDate datePriseService;

    @Pattern(regexp = "ACTIF|SUSPENDU|EN_CONGE|DETACHE|SORTI", message = "Valeurs autorisées : ACTIF, SUSPENDU, EN_CONGE, DETACHE, SORTI")
    private String statut;

    private LocalDate dateSortie;

    @Size(max = 255)
    private String motifSortie;

    @Size(max = 500)
    private String photo;

    private Long tiersId;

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

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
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

    public String getNomComplet() {
        return nomComplet;
    }

    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getLieuNaissance() {
        return lieuNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmailPersonnel() {
        return emailPersonnel;
    }

    public void setEmailPersonnel(String emailPersonnel) {
        this.emailPersonnel = emailPersonnel;
    }

    public String getEmailProfessionnel() {
        return emailProfessionnel;
    }

    public void setEmailProfessionnel(String emailProfessionnel) {
        this.emailProfessionnel = emailProfessionnel;
    }

    public Long getCategoriePersonnelId() {
        return categoriePersonnelId;
    }

    public void setCategoriePersonnelId(Long categoriePersonnelId) {
        this.categoriePersonnelId = categoriePersonnelId;
    }

    public Long getFonctionPersonnelId() {
        return fonctionPersonnelId;
    }

    public void setFonctionPersonnelId(Long fonctionPersonnelId) {
        this.fonctionPersonnelId = fonctionPersonnelId;
    }

    public LocalDate getDateRecrutement() {
        return dateRecrutement;
    }

    public void setDateRecrutement(LocalDate dateRecrutement) {
        this.dateRecrutement = dateRecrutement;
    }

    public LocalDate getDatePriseService() {
        return datePriseService;
    }

    public void setDatePriseService(LocalDate datePriseService) {
        this.datePriseService = datePriseService;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDate getDateSortie() {
        return dateSortie;
    }

    public void setDateSortie(LocalDate dateSortie) {
        this.dateSortie = dateSortie;
    }

    public String getMotifSortie() {
        return motifSortie;
    }

    public void setMotifSortie(String motifSortie) {
        this.motifSortie = motifSortie;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }
}
