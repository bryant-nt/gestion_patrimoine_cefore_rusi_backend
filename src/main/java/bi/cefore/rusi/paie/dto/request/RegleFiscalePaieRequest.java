// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour règles fiscales paie.
 */
public class RegleFiscalePaieRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    @NotBlank(message = "Type impot est obligatoire")
    @Size(max = 100)
    private String typeImpot;

    private Long baremeId;

    @Size(max = 100)
    private String baseImposable;

    private BigDecimal tauxFixe;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantAbattement;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPlafond;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @Pattern(regexp = "ACTIVE|INACTIVE", message = "Valeurs autorisées : ACTIVE, INACTIVE")
    private String statut;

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

    public String getTypeImpot() {
        return typeImpot;
    }

    public void setTypeImpot(String typeImpot) {
        this.typeImpot = typeImpot;
    }

    public Long getBaremeId() {
        return baremeId;
    }

    public void setBaremeId(Long baremeId) {
        this.baremeId = baremeId;
    }

    public String getBaseImposable() {
        return baseImposable;
    }

    public void setBaseImposable(String baseImposable) {
        this.baseImposable = baseImposable;
    }

    public BigDecimal getTauxFixe() {
        return tauxFixe;
    }

    public void setTauxFixe(BigDecimal tauxFixe) {
        this.tauxFixe = tauxFixe;
    }

    public BigDecimal getMontantAbattement() {
        return montantAbattement;
    }

    public void setMontantAbattement(BigDecimal montantAbattement) {
        this.montantAbattement = montantAbattement;
    }

    public BigDecimal getMontantPlafond() {
        return montantPlafond;
    }

    public void setMontantPlafond(BigDecimal montantPlafond) {
        this.montantPlafond = montantPlafond;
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

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
