// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Coûts production — table `couts_production`.
 */
@Entity
@Table(name = "couts_production")
public class CoutProduction extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "ordre_production_id", nullable = false)
    private Long ordreProductionId;

    @Column(name = "categorie_cout", nullable = false)
    private String categorieCout;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "date_cout", nullable = false)
    private LocalDate dateCout;

    @Column(name = "quantite", nullable = false)
    private BigDecimal quantite = new BigDecimal("1");

    @Column(name = "cout_unitaire", nullable = false)
    private BigDecimal coutUnitaire;

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "reference_externe")
    private String referenceExterne;

    @Column(name = "observation")
    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getOrdreProductionId() {
        return ordreProductionId;
    }

    public void setOrdreProductionId(Long ordreProductionId) {
        this.ordreProductionId = ordreProductionId;
    }

    public String getCategorieCout() {
        return categorieCout;
    }

    public void setCategorieCout(String categorieCout) {
        this.categorieCout = categorieCout;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public LocalDate getDateCout() {
        return dateCout;
    }

    public void setDateCout(LocalDate dateCout) {
        this.dateCout = dateCout;
    }

    public BigDecimal getQuantite() {
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getCoutUnitaire() {
        return coutUnitaire;
    }

    public void setCoutUnitaire(BigDecimal coutUnitaire) {
        this.coutUnitaire = coutUnitaire;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public String getReferenceExterne() {
        return referenceExterne;
    }

    public void setReferenceExterne(String referenceExterne) {
        this.referenceExterne = referenceExterne;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
