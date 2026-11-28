// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Congés — table `conges`.
 */
@Entity
@Table(name = "conges")
public class Conge extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "annee", nullable = false)
    private Integer annee;

    @Column(name = "type_conge", nullable = false)
    private String typeConge;

    @Column(name = "solde_initial", nullable = false)
    private BigDecimal soldeInitial = BigDecimal.ZERO;

    @Column(name = "jours_acquis", nullable = false)
    private BigDecimal joursAcquis = BigDecimal.ZERO;

    @Column(name = "jours_pris", nullable = false)
    private BigDecimal joursPris = BigDecimal.ZERO;

    @Column(name = "jours_reportes", nullable = false)
    private BigDecimal joursReportes = BigDecimal.ZERO;

    @Column(name = "jours_restants", nullable = false)
    private BigDecimal joursRestants = BigDecimal.ZERO;

    @Column(name = "date_derniere_maj")
    private LocalDateTime dateDerniereMaj;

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

    public Integer getAnnee() {
        return annee;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
    }

    public String getTypeConge() {
        return typeConge;
    }

    public void setTypeConge(String typeConge) {
        this.typeConge = typeConge;
    }

    public BigDecimal getSoldeInitial() {
        return soldeInitial;
    }

    public void setSoldeInitial(BigDecimal soldeInitial) {
        this.soldeInitial = soldeInitial;
    }

    public BigDecimal getJoursAcquis() {
        return joursAcquis;
    }

    public void setJoursAcquis(BigDecimal joursAcquis) {
        this.joursAcquis = joursAcquis;
    }

    public BigDecimal getJoursPris() {
        return joursPris;
    }

    public void setJoursPris(BigDecimal joursPris) {
        this.joursPris = joursPris;
    }

    public BigDecimal getJoursReportes() {
        return joursReportes;
    }

    public void setJoursReportes(BigDecimal joursReportes) {
        this.joursReportes = joursReportes;
    }

    public BigDecimal getJoursRestants() {
        return joursRestants;
    }

    public void setJoursRestants(BigDecimal joursRestants) {
        this.joursRestants = joursRestants;
    }

    public LocalDateTime getDateDerniereMaj() {
        return dateDerniereMaj;
    }

    public void setDateDerniereMaj(LocalDateTime dateDerniereMaj) {
        this.dateDerniereMaj = dateDerniereMaj;
    }
}
