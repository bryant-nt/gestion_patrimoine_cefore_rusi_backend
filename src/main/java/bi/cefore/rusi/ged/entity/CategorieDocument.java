// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Catégories documents — table `categories_documents`.
 */
@Entity
@Table(name = "categories_documents")
public class CategorieDocument extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "categorie_parent_id")
    private Long categorieParentId;

    @Column(name = "duree_conservation")
    private Integer dureeConservation;

    @Column(name = "confidentialite_defaut")
    private String confidentialiteDefaut = "INTERNE";

    @Column(name = "extension_autorisees")
    private String extensionAutorisees;

    @Column(name = "taille_maximale_octets")
    private Long tailleMaximaleOctets;

    @Column(name = "est_active", nullable = false)
    private Boolean estActive = Boolean.TRUE;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getCategorieParentId() {
        return categorieParentId;
    }

    public void setCategorieParentId(Long categorieParentId) {
        this.categorieParentId = categorieParentId;
    }

    public Integer getDureeConservation() {
        return dureeConservation;
    }

    public void setDureeConservation(Integer dureeConservation) {
        this.dureeConservation = dureeConservation;
    }

    public String getConfidentialiteDefaut() {
        return confidentialiteDefaut;
    }

    public void setConfidentialiteDefaut(String confidentialiteDefaut) {
        this.confidentialiteDefaut = confidentialiteDefaut;
    }

    public String getExtensionAutorisees() {
        return extensionAutorisees;
    }

    public void setExtensionAutorisees(String extensionAutorisees) {
        this.extensionAutorisees = extensionAutorisees;
    }

    public Long getTailleMaximaleOctets() {
        return tailleMaximaleOctets;
    }

    public void setTailleMaximaleOctets(Long tailleMaximaleOctets) {
        this.tailleMaximaleOctets = tailleMaximaleOctets;
    }

    public Boolean getEstActive() {
        return estActive;
    }

    public void setEstActive(Boolean estActive) {
        this.estActive = estActive;
    }
}
