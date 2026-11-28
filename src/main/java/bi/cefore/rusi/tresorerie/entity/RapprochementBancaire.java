// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Rapprochements bancaires — table `rapprochements_bancaires`.
 */
@Entity
@Table(name = "rapprochements_bancaires")
public class RapprochementBancaire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "compte_bancaire_id")
    private Long compteBancaireId;

    @Column(name = "releve_bancaire_id")
    private Long releveBancaireId;

    @Column(name = "numero_rapprochement", nullable = false)
    private String numeroRapprochement;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDate dateFin;

    @Column(name = "date_rapprochement", nullable = false)
    private LocalDateTime dateRapprochement;

    @Column(name = "solde_comptable", nullable = false)
    private BigDecimal soldeComptable;

    @Column(name = "solde_bancaire", nullable = false)
    private BigDecimal soldeBancaire;

    @Column(name = "ecart", nullable = false)
    private BigDecimal ecart;

    @Column(name = "type_rapprochement", nullable = false)
    private String typeRapprochement;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "rapproche_par")
    private Long rapprochePar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "observations")
    private String observations;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCompteBancaireId() {
        return compteBancaireId;
    }

    public void setCompteBancaireId(Long compteBancaireId) {
        this.compteBancaireId = compteBancaireId;
    }

    public Long getReleveBancaireId() {
        return releveBancaireId;
    }

    public void setReleveBancaireId(Long releveBancaireId) {
        this.releveBancaireId = releveBancaireId;
    }

    public String getNumeroRapprochement() {
        return numeroRapprochement;
    }

    public void setNumeroRapprochement(String numeroRapprochement) {
        this.numeroRapprochement = numeroRapprochement;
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

    public LocalDateTime getDateRapprochement() {
        return dateRapprochement;
    }

    public void setDateRapprochement(LocalDateTime dateRapprochement) {
        this.dateRapprochement = dateRapprochement;
    }

    public BigDecimal getSoldeComptable() {
        return soldeComptable;
    }

    public void setSoldeComptable(BigDecimal soldeComptable) {
        this.soldeComptable = soldeComptable;
    }

    public BigDecimal getSoldeBancaire() {
        return soldeBancaire;
    }

    public void setSoldeBancaire(BigDecimal soldeBancaire) {
        this.soldeBancaire = soldeBancaire;
    }

    public BigDecimal getEcart() {
        return ecart;
    }

    public void setEcart(BigDecimal ecart) {
        this.ecart = ecart;
    }

    public String getTypeRapprochement() {
        return typeRapprochement;
    }

    public void setTypeRapprochement(String typeRapprochement) {
        this.typeRapprochement = typeRapprochement;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getRapprochePar() {
        return rapprochePar;
    }

    public void setRapprochePar(Long rapprochePar) {
        this.rapprochePar = rapprochePar;
    }

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}
