// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour catalogues services.
 */
public class CatalogueServiceRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 255)
    private String libelle;

    private String description;

    @Size(max = 100)
    private String categorie;

    private BigDecimal prixUnitaire;

    private Long deviseId;

    private Long uniteMesureId;

    private Long compteComptableId;

    private Long tauxTaxeId;

    private Boolean estActif;

    private LocalDate dateDebutValidite;

    private LocalDate dateFinValidite;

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

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(BigDecimal prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public Long getTauxTaxeId() {
        return tauxTaxeId;
    }

    public void setTauxTaxeId(Long tauxTaxeId) {
        this.tauxTaxeId = tauxTaxeId;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }

    public LocalDate getDateDebutValidite() {
        return dateDebutValidite;
    }

    public void setDateDebutValidite(LocalDate dateDebutValidite) {
        this.dateDebutValidite = dateDebutValidite;
    }

    public LocalDate getDateFinValidite() {
        return dateFinValidite;
    }

    public void setDateFinValidite(LocalDate dateFinValidite) {
        this.dateFinValidite = dateFinValidite;
    }
}
