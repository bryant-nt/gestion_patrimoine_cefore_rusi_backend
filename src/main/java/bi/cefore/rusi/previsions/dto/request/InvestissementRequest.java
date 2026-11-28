// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour investissements.
 */
public class InvestissementRequest {

    private Long entiteId;

    @NotNull(message = "Projet prévision est obligatoire")
    private Long projetPrevisionId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private String description;

    private Long categorieCoutId;

    private BigDecimal quantite;

    @NotNull(message = "Cout unitaire est obligatoire")
    private BigDecimal coutUnitaire;

    @NotNull(message = "Cout total est obligatoire")
    private BigDecimal coutTotal;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private LocalDate dateAcquisitionPrevue;

    private Integer dureeUtilisation;

    private BigDecimal valeurResiduelle;

    private Long responsableId;

    @Size(max = 30)
    private String statut;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getProjetPrevisionId() {
        return projetPrevisionId;
    }

    public void setProjetPrevisionId(Long projetPrevisionId) {
        this.projetPrevisionId = projetPrevisionId;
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

    public Long getCategorieCoutId() {
        return categorieCoutId;
    }

    public void setCategorieCoutId(Long categorieCoutId) {
        this.categorieCoutId = categorieCoutId;
    }

    public BigDecimal getQuantite() {
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getCoutUnitaire() {
        return coutUnitaire;
    }

    public void setCoutUnitaire(BigDecimal coutUnitaire) {
        this.coutUnitaire = coutUnitaire;
    }

    public BigDecimal getCoutTotal() {
        return coutTotal;
    }

    public void setCoutTotal(BigDecimal coutTotal) {
        this.coutTotal = coutTotal;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDateAcquisitionPrevue() {
        return dateAcquisitionPrevue;
    }

    public void setDateAcquisitionPrevue(LocalDate dateAcquisitionPrevue) {
        this.dateAcquisitionPrevue = dateAcquisitionPrevue;
    }

    public Integer getDureeUtilisation() {
        return dureeUtilisation;
    }

    public void setDureeUtilisation(Integer dureeUtilisation) {
        this.dureeUtilisation = dureeUtilisation;
    }

    public BigDecimal getValeurResiduelle() {
        return valeurResiduelle;
    }

    public void setValeurResiduelle(BigDecimal valeurResiduelle) {
        this.valeurResiduelle = valeurResiduelle;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
