// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour avances salaire.
 */
public class AvanceSalaireRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @Size(max = 50)
    private String numeroAvance;

    private LocalDate dateDemande;

    @NotNull(message = "Montant demande est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantDemande;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantAccorde;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRembourse;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRestant;

    private Long deviseId;

    private String motif;

    private Integer nombreEcheances;

    private Long periodeDebutRemboursementId;

    @Pattern(regexp = "DEMANDEE|APPROUVEE|REJETEE|DECAISSEE|REMBOURSEE|ANNULEE", message = "Valeurs autorisées : DEMANDEE, APPROUVEE, REJETEE, DECAISSEE, REMBOURSEE, ANNULEE")
    private String statut;

    private Long approuvePar;

    private LocalDate dateDecaissement;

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

    public String getNumeroAvance() {
        return numeroAvance;
    }

    public void setNumeroAvance(String numeroAvance) {
        this.numeroAvance = numeroAvance;
    }

    public LocalDate getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDate dateDemande) {
        this.dateDemande = dateDemande;
    }

    public BigDecimal getMontantDemande() {
        return montantDemande;
    }

    public void setMontantDemande(BigDecimal montantDemande) {
        this.montantDemande = montantDemande;
    }

    public BigDecimal getMontantAccorde() {
        return montantAccorde;
    }

    public void setMontantAccorde(BigDecimal montantAccorde) {
        this.montantAccorde = montantAccorde;
    }

    public BigDecimal getMontantRembourse() {
        return montantRembourse;
    }

    public void setMontantRembourse(BigDecimal montantRembourse) {
        this.montantRembourse = montantRembourse;
    }

    public BigDecimal getMontantRestant() {
        return montantRestant;
    }

    public void setMontantRestant(BigDecimal montantRestant) {
        this.montantRestant = montantRestant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Integer getNombreEcheances() {
        return nombreEcheances;
    }

    public void setNombreEcheances(Integer nombreEcheances) {
        this.nombreEcheances = nombreEcheances;
    }

    public Long getPeriodeDebutRemboursementId() {
        return periodeDebutRemboursementId;
    }

    public void setPeriodeDebutRemboursementId(Long periodeDebutRemboursementId) {
        this.periodeDebutRemboursementId = periodeDebutRemboursementId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getApprouvePar() {
        return approuvePar;
    }

    public void setApprouvePar(Long approuvePar) {
        this.approuvePar = approuvePar;
    }

    public LocalDate getDateDecaissement() {
        return dateDecaissement;
    }

    public void setDateDecaissement(LocalDate dateDecaissement) {
        this.dateDecaissement = dateDecaissement;
    }
}
