// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Avances salaire — table `avances_salaire`.
 */
@Entity
@Table(name = "avances_salaire")
public class AvanceSalaire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "numero_avance", nullable = false)
    private String numeroAvance;

    @Column(name = "date_demande", nullable = false)
    private LocalDate dateDemande;

    @Column(name = "montant_demande", nullable = false)
    private BigDecimal montantDemande;

    @Column(name = "montant_accorde")
    private BigDecimal montantAccorde;

    @Column(name = "montant_rembourse", nullable = false)
    private BigDecimal montantRembourse = BigDecimal.ZERO;

    @Column(name = "montant_restant")
    private BigDecimal montantRestant;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "motif")
    private String motif;

    @Column(name = "nombre_echeances")
    private Integer nombreEcheances;

    @Column(name = "periode_debut_remboursement_id")
    private Long periodeDebutRemboursementId;

    @Column(name = "statut", nullable = false)
    private String statut = "DEMANDEE";

    @Column(name = "approuve_par")
    private Long approuvePar;

    @Column(name = "date_decaissement")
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
