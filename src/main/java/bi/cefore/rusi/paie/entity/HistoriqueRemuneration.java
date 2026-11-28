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
 * Historique rémunérations — table `historique_remunerations`.
 */
@Entity
@Table(name = "historique_remunerations")
public class HistoriqueRemuneration extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "contrat_id")
    private Long contratId;

    @Column(name = "ancien_salaire_base")
    private BigDecimal ancienSalaireBase;

    @Column(name = "nouveau_salaire_base", nullable = false)
    private BigDecimal nouveauSalaireBase;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "date_effet", nullable = false)
    private LocalDate dateEffet;

    @Column(name = "motif")
    private String motif;

    @Column(name = "reference_decision")
    private String referenceDecision;

    @Column(name = "modifie_par")
    private Long modifiePar;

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

    public Long getContratId() {
        return contratId;
    }

    public void setContratId(Long contratId) {
        this.contratId = contratId;
    }

    public BigDecimal getAncienSalaireBase() {
        return ancienSalaireBase;
    }

    public void setAncienSalaireBase(BigDecimal ancienSalaireBase) {
        this.ancienSalaireBase = ancienSalaireBase;
    }

    public BigDecimal getNouveauSalaireBase() {
        return nouveauSalaireBase;
    }

    public void setNouveauSalaireBase(BigDecimal nouveauSalaireBase) {
        this.nouveauSalaireBase = nouveauSalaireBase;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDateEffet() {
        return dateEffet;
    }

    public void setDateEffet(LocalDate dateEffet) {
        this.dateEffet = dateEffet;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getReferenceDecision() {
        return referenceDecision;
    }

    public void setReferenceDecision(String referenceDecision) {
        this.referenceDecision = referenceDecision;
    }

    public Long getModifiePar() {
        return modifiePar;
    }

    public void setModifiePar(Long modifiePar) {
        this.modifiePar = modifiePar;
    }
}
