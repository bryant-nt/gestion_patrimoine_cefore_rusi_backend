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
 * Règles fiscales paie — table `regles_fiscales_paie`.
 */
@Entity
@Table(name = "regles_fiscales_paie")
public class RegleFiscalePaie extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_impot", nullable = false)
    private String typeImpot;

    @Column(name = "bareme_id")
    private Long baremeId;

    @Column(name = "base_imposable")
    private String baseImposable;

    @Column(name = "taux_fixe")
    private BigDecimal tauxFixe;

    @Column(name = "montant_abattement")
    private BigDecimal montantAbattement;

    @Column(name = "montant_plafond")
    private BigDecimal montantPlafond;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIVE";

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
