// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Documents immobilisations — table `documents_immobilisations`.
 */
@Entity
@Table(name = "documents_immobilisations")
public class DocumentImmobilisation extends BaseEntity {

    @Column(name = "immobilisation_id", nullable = false)
    private Long immobilisationId;

    @Column(name = "categorie_document_id")
    private Long categorieDocumentId;

    @Column(name = "document_id")
    private Long documentId;

    @Column(name = "type_document", nullable = false)
    private String typeDocument;

    @Column(name = "numero_document")
    private String numeroDocument;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "date_document")
    private LocalDate dateDocument;

    @Column(name = "chemin_fichier")
    private String cheminFichier;

    @Column(name = "nom_fichier")
    private String nomFichier;

    @Column(name = "format_fichier")
    private String formatFichier;

    @Column(name = "taille_fichier")
    private Long tailleFichier;

    @Column(name = "ajoute_par", nullable = false)
    private Long ajoutePar;

    @Column(name = "date_ajout")
    private LocalDateTime dateAjout;

    @Column(name = "observation")
    private String observation;

    public Long getImmobilisationId() {
        return immobilisationId;
    }

    public void setImmobilisationId(Long immobilisationId) {
        this.immobilisationId = immobilisationId;
    }

    public Long getCategorieDocumentId() {
        return categorieDocumentId;
    }

    public void setCategorieDocumentId(Long categorieDocumentId) {
        this.categorieDocumentId = categorieDocumentId;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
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

    public String getFormatFichier() {
        return formatFichier;
    }

    public void setFormatFichier(String formatFichier) {
        this.formatFichier = formatFichier;
    }

    public Long getTailleFichier() {
        return tailleFichier;
    }

    public void setTailleFichier(Long tailleFichier) {
        this.tailleFichier = tailleFichier;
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

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
