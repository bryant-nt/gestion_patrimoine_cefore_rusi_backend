// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Documents personnel — table `documents_personnel`.
 */
@Entity
@Table(name = "documents_personnel")
public class DocumentPersonnel extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "categorie_document", nullable = false)
    private String categorieDocument;

    @Column(name = "type_document")
    private String typeDocument;

    @Column(name = "numero_document")
    private String numeroDocument;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "date_document")
    private LocalDate dateDocument;

    @Column(name = "date_expiration")
    private LocalDate dateExpiration;

    @Column(name = "chemin_fichier", nullable = false)
    private String cheminFichier;

    @Column(name = "nom_fichier")
    private String nomFichier;

    @Column(name = "type_mime")
    private String typeMime;

    @Column(name = "taille_fichier")
    private Long tailleFichier;

    @Column(name = "empreinte_fichier")
    private String empreinteFichier;

    @Column(name = "confidentialite", nullable = false)
    private String confidentialite;

    @Column(name = "ajoute_par")
    private Long ajoutePar;

    @Column(name = "date_ajout", nullable = false)
    private LocalDateTime dateAjout;

    @Column(name = "observations")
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
