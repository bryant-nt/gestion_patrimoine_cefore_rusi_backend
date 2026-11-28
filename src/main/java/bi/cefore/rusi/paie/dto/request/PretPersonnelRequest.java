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
 * Données reçues du frontend pour prêts personnel.
 */
public class PretPersonnelRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @Size(max = 50)
    private String numeroPret;

    private LocalDate dateDemande;

    private LocalDate dateAccord;

    @NotNull(message = "Montant demande est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantDemande;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantAccorde;

    private BigDecimal tauxInteret;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantInterets;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTotal;

    private Long deviseId;

    @NotNull(message = "Nombre échéances est obligatoire")
    private Integer nombreEcheances;

    private LocalDate datePremiereEcheance;

    @Pattern(regexp = "DEMANDE|APPROUVE|DECAISSE|EN_REMBOURSEMENT|SOLDE|REJETE", message = "Valeurs autorisées : DEMANDE, APPROUVE, DECAISSE, EN_REMBOURSEMENT, SOLDE, REJETE")
    private String statut;

    private Long approuvePar;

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

    public String getNumeroPret() {
        return numeroPret;
    }

    public void setNumeroPret(String numeroPret) {
        this.numeroPret = numeroPret;
    }

    public LocalDate getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDate dateDemande) {
        this.dateDemande = dateDemande;
    }

    public LocalDate getDateAccord() {
        return dateAccord;
    }

    public void setDateAccord(LocalDate dateAccord) {
        this.dateAccord = dateAccord;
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

    public BigDecimal getTauxInteret() {
        return tauxInteret;
    }

    public void setTauxInteret(BigDecimal tauxInteret) {
        this.tauxInteret = tauxInteret;
    }

    public BigDecimal getMontantInterets() {
        return montantInterets;
    }

    public void setMontantInterets(BigDecimal montantInterets) {
        this.montantInterets = montantInterets;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Integer getNombreEcheances() {
        return nombreEcheances;
    }

    public void setNombreEcheances(Integer nombreEcheances) {
        this.nombreEcheances = nombreEcheances;
    }

    public LocalDate getDatePremiereEcheance() {
        return datePremiereEcheance;
    }

    public void setDatePremiereEcheance(LocalDate datePremiereEcheance) {
        this.datePremiereEcheance = datePremiereEcheance;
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
}
