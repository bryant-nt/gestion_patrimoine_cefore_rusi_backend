// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour plans trésorerie prévisionnels.
 */
public class PlanTresoreriePrevisionnelRequest {

    private Long entiteId;

    private Long projetPrevisionId;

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

    @NotBlank(message = "Periodicite est obligatoire")
    @Size(max = 20)
    private String periodicite;

    private BigDecimal soldeInitial;

    private BigDecimal totalEncaissements;

    private BigDecimal totalDecaissements;

    private BigDecimal soldeFinalPrevisionnel;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    @Size(max = 30)
    private String statut;

    private Long creePar;

    private Long validePar;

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

    public String getPeriodicite() {
        return periodicite;
    }

    public void setPeriodicite(String periodicite) {
        this.periodicite = periodicite;
    }

    public BigDecimal getSoldeInitial() {
        return soldeInitial;
    }

    public void setSoldeInitial(BigDecimal soldeInitial) {
        this.soldeInitial = soldeInitial;
    }

    public BigDecimal getTotalEncaissements() {
        return totalEncaissements;
    }

    public void setTotalEncaissements(BigDecimal totalEncaissements) {
        this.totalEncaissements = totalEncaissements;
    }

    public BigDecimal getTotalDecaissements() {
        return totalDecaissements;
    }

    public void setTotalDecaissements(BigDecimal totalDecaissements) {
        this.totalDecaissements = totalDecaissements;
    }

    public BigDecimal getSoldeFinalPrevisionnel() {
        return soldeFinalPrevisionnel;
    }

    public void setSoldeFinalPrevisionnel(BigDecimal soldeFinalPrevisionnel) {
        this.soldeFinalPrevisionnel = soldeFinalPrevisionnel;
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

    public Integer getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(Integer numeroVersion) {
        this.numeroVersion = numeroVersion;
    }
}
