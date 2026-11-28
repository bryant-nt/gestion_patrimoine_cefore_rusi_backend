// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Documents versions — table `documents_versions`.
 */
@Entity
@Table(name = "documents_versions")
public class DocumentVersion extends BaseEntity {

    @Column(name = "document_id", nullable = false)
    private Long documentId;

    @Column(name = "numero_version", nullable = false)
    private Integer numeroVersion;

    @Column(name = "nom_fichier", nullable = false)
    private String nomFichier;

    @Column(name = "nom_fichier_stocke", nullable = false)
    private String nomFichierStocke;

    @Column(name = "chemin_stockage", nullable = false)
    private String cheminStockage;

    @Column(name = "extension")
    private String extension;

    @Column(name = "type_mime")
    private String typeMime;

    @Column(name = "taille_octets")
    private Long tailleOctets;

    @Column(name = "empreinte_sha256", nullable = false)
    private String empreinteSha256;

    @Column(name = "motif_modification")
    private String motifModification;

    @Column(name = "est_version_courante", nullable = false)
    private Boolean estVersionCourante = Boolean.FALSE;

    @Column(name = "ajoute_par", nullable = false)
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
