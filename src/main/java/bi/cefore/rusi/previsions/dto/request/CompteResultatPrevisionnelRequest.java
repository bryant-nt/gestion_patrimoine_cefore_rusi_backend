// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour comptes résultat prévisionnels.
 */
public class CompteResultatPrevisionnelRequest {

    private Long entiteId;

    private Long projetPrevisionId;

    private Long versionPrevisionId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "Date fin est obligatoire")
    private LocalDate dateFin;

    private BigDecimal totalProduits;

    private BigDecimal totalCharges;

    private BigDecimal resultatPrevisionnel;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    @Size(max = 30)
    private String statut;

    private Long creePar;

    private Long validePar;

    private LocalDateTime dateValidation;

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

    public Long getVersionPrevisionId() {
        return versionPrevisionId;
    }

    public void setVersionPrevisionId(Long versionPrevisionId) {
        this.versionPrevisionId = versionPrevisionId;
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

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public BigDecimal getTotalProduits() {
        return totalProduits;
    }

    public void setTotalProduits(BigDecimal totalProduits) {
        this.totalProduits = totalProduits;
    }

    public BigDecimal getTotalCharges() {
        return totalCharges;
    }

    public void setTotalCharges(BigDecimal totalCharges) {
        this.totalCharges = totalCharges;
    }

    public BigDecimal getResultatPrevisionnel() {
        return resultatPrevisionnel;
    }

    public void setResultatPrevisionnel(BigDecimal resultatPrevisionnel) {
        this.resultatPrevisionnel = resultatPrevisionnel;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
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

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }
}
