// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour documents personnel.
 */
public class DocumentPersonnelRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @NotBlank(message = "Catégorie document est obligatoire")
    @Size(max = 100)
    private String categorieDocument;

    @Size(max = 100)
    private String typeDocument;

    @Size(max = 100)
    private String numeroDocument;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private LocalDate dateDocument;

    private LocalDate dateExpiration;

    @NotBlank(message = "Chemin fichier est obligatoire")
    @Size(max = 500)
    private String cheminFichier;

    @Size(max = 255)
    private String nomFichier;

    @Size(max = 100)
    private String typeMime;

    private Long tailleFichier;

    @Size(max = 128)
    private String empreinteFichier;

    @NotBlank(message = "Confidentialite est obligatoire")
    @Pattern(regexp = "NORMAL|CONFIDENTIEL|TRES_CONFIDENTIEL", message = "Valeurs autorisées : NORMAL, CONFIDENTIEL, TRES_CONFIDENTIEL")
    private String confidentialite;

    private Long ajoutePar;

    private LocalDateTime dateAjout;

    private String observations;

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

    public String getCategorieDocument() {
        return categorieDocument;
    }

    public void setCategorieDocument(String categorieDocument) {
        this.categorieDocument = categorieDocument;
    }

    public String getTypeDocument() {
        return typeDocument;
    }

    public void setTypeDocument(String typeDocument) {
        this.typeDocument = typeDocument;
    }

    public String getNumeroDocument() {
        return numeroDocument;
    }

    public void setNumeroDocument(String numeroDocument) {
        this.numeroDocument = numeroDocument;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public LocalDate getDateDocument() {
        return dateDocument;
    }

    public void setDateDocument(LocalDate dateDocument) {
        this.dateDocument = dateDocument;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public String getCheminFichier() {
        return cheminFichier;
    }

    public void setCheminFichier(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }

    public String getNomFichier() {
        return nomFichier;
    }

    public void setNomFichier(String nomFichier) {
        this.nomFichier = nomFichier;
    }

    public String getTypeMime() {
        return typeMime;
    }

    public void setTypeMime(String typeMime) {
        this.typeMime = typeMime;
    }

    public Long getTailleFichier() {
        return tailleFichier;
    }

    public void setTailleFichier(Long tailleFichier) {
        this.tailleFichier = tailleFichier;
    }

    public String getEmpreinteFichier() {
        return empreinteFichier;
    }

    public void setEmpreinteFichier(String empreinteFichier) {
        this.empreinteFichier = empreinteFichier;
    }

    public String getConfidentialite() {
        return confidentialite;
    }

    public void setConfidentialite(String confidentialite) {
        this.confidentialite = confidentialite;
    }

    public Long getAjoutePar() {
        return ajoutePar;
    }

    public void setAjoutePar(Long ajoutePar) {
        this.ajoutePar = ajoutePar;
    }

    public LocalDateTime getDateAjout() {
        return dateAjout;
    }

    public void setDateAjout(LocalDateTime dateAjout) {
        this.dateAjout = dateAjout;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}
