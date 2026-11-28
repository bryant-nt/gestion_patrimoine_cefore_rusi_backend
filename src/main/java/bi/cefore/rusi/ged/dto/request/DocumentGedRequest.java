// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour documents.
 */
public class DocumentGedRequest {

    private Long entiteId;

    private Long categorieDocumentId;

    @NotBlank(message = "Code document est obligatoire")
    @Size(max = 100)
    private String codeDocument;

    @NotBlank(message = "Titre est obligatoire")
    @Size(max = 250)
    private String titre;

    private String description;

    @NotBlank(message = "Nom fichier est obligatoire")
    @Size(max = 255)
    private String nomFichier;

    @NotBlank(message = "Nom fichier stocke est obligatoire")
    @Size(max = 255)
    private String nomFichierStocke;

    @Size(max = 20)
    private String extension;

    @Size(max = 150)
    private String typeMime;

    private Long tailleOctets;

    @NotBlank(message = "Chemin stockage est obligatoire")
    @Size(max = 500)
    private String cheminStockage;

    @Size(max = 64)
    private String empreinteSha256;

    @Size(max = 100)
    private String numeroDocument;

    private LocalDate dateDocument;

    private LocalDateTime dateReception;

    private LocalDate dateExpiration;

    @Size(max = 30)
    private String confidentialite;

    private Integer versionCourante;

    @Size(max = 30)
    private String statut;

    private Long creePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCategorieDocumentId() {
        return categorieDocumentId;
    }

    public void setCategorieDocumentId(Long categorieDocumentId) {
        this.categorieDocumentId = categorieDocumentId;
    }

    public String getCodeDocument() {
        return codeDocument;
    }

    public void setCodeDocument(String codeDocument) {
        this.codeDocument = codeDocument;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNomFichier() {
        return nomFichier;
    }

    public void setNomFichier(String nomFichier) {
        this.nomFichier = nomFichier;
    }

    public String getNomFichierStocke() {
        return nomFichierStocke;
    }

    public void setNomFichierStocke(String nomFichierStocke) {
        this.nomFichierStocke = nomFichierStocke;
    }

    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public String getTypeMime() {
        return typeMime;
    }

    public void setTypeMime(String typeMime) {
        this.typeMime = typeMime;
    }

    public Long getTailleOctets() {
        return tailleOctets;
    }

    public void setTailleOctets(Long tailleOctets) {
        this.tailleOctets = tailleOctets;
    }

    public String getCheminStockage() {
        return cheminStockage;
    }

    public void setCheminStockage(String cheminStockage) {
        this.cheminStockage = cheminStockage;
    }

    public String getEmpreinteSha256() {
        return empreinteSha256;
    }

    public void setEmpreinteSha256(String empreinteSha256) {
        this.empreinteSha256 = empreinteSha256;
    }

    public String getNumeroDocument() {
        return numeroDocument;
    }

    public void setNumeroDocument(String numeroDocument) {
        this.numeroDocument = numeroDocument;
    }

    public LocalDate getDateDocument() {
        return dateDocument;
    }

    public void setDateDocument(LocalDate dateDocument) {
        this.dateDocument = dateDocument;
    }

    public LocalDateTime getDateReception() {
        return dateReception;
    }

    public void setDateReception(LocalDateTime dateReception) {
        this.dateReception = dateReception;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public String getConfidentialite() {
        return confidentialite;
    }

    public void setConfidentialite(String confidentialite) {
        this.confidentialite = confidentialite;
    }

    public Integer getVersionCourante() {
        return versionCourante;
    }

    public void setVersionCourante(Integer versionCourante) {
        this.versionCourante = versionCourante;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }
}
