// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour documents versions.
 */
public class DocumentVersionRequest {

    @NotNull(message = "Document est obligatoire")
    private Long documentId;

    @NotNull(message = "Numero version est obligatoire")
    private Integer numeroVersion;

    @NotBlank(message = "Nom fichier est obligatoire")
    @Size(max = 255)
    private String nomFichier;

    @NotBlank(message = "Nom fichier stocke est obligatoire")
    @Size(max = 255)
    private String nomFichierStocke;

    @NotBlank(message = "Chemin stockage est obligatoire")
    @Size(max = 500)
    private String cheminStockage;

    @Size(max = 20)
    private String extension;

    @Size(max = 150)
    private String typeMime;

    private Long tailleOctets;

    @NotBlank(message = "Empreinte sha256 est obligatoire")
    @Size(max = 64)
    private String empreinteSha256;

    private String motifModification;

    private Boolean estVersionCourante;

    private Long ajoutePar;

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public Integer getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(Integer numeroVersion) {
        this.numeroVersion = numeroVersion;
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

    public String getCheminStockage() {
        return cheminStockage;
    }

    public void setCheminStockage(String cheminStockage) {
        this.cheminStockage = cheminStockage;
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

    public String getEmpreinteSha256() {
        return empreinteSha256;
    }

    public void setEmpreinteSha256(String empreinteSha256) {
        this.empreinteSha256 = empreinteSha256;
    }

    public String getMotifModification() {
        return motifModification;
    }

    public void setMotifModification(String motifModification) {
        this.motifModification = motifModification;
    }

    public Boolean getEstVersionCourante() {
        return estVersionCourante;
    }

    public void setEstVersionCourante(Boolean estVersionCourante) {
        this.estVersionCourante = estVersionCourante;
    }

    public Long getAjoutePar() {
        return ajoutePar;
    }

    public void setAjoutePar(Long ajoutePar) {
        this.ajoutePar = ajoutePar;
    }
}
