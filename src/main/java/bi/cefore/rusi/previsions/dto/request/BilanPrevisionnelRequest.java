// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour bilans prévisionnels.
 */
public class BilanPrevisionnelRequest {

    private Long entiteId;

    private Long projetPrevisionId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    @NotNull(message = "Date bilan est obligatoire")
    private LocalDate dateBilan;

    private BigDecimal totalActif;

    private BigDecimal totalPassif;

    private BigDecimal resultatPrevisionnel;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    @Size(max = 30)
    private String statut;

    private Long creePar;

    private Long validePar;

    private LocalDateTime dateValidation;

    private Integer numeroVersion;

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

    public LocalDate getDateBilan() {
        return dateBilan;
    }

    public void setDateBilan(LocalDate dateBilan) {
        this.dateBilan = dateBilan;
    }

    public BigDecimal getTotalActif() {
        return totalActif;
    }

    public void setTotalActif(BigDecimal totalActif) {
        this.totalActif = totalActif;
    }

    public BigDecimal getTotalPassif() {
        return totalPassif;
    }

    public void setTotalPassif(BigDecimal totalPassif) {
        this.totalPassif = totalPassif;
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

    public Integer getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(Integer numeroVersion) {
        this.numeroVersion = numeroVersion;
    }
}
