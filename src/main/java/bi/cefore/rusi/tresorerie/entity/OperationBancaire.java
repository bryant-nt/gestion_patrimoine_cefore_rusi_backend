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
 * Opérations bancaires — table `operations_bancaires`.
 */
@Entity
@Table(name = "operations_bancaires")
public class OperationBancaire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "compte_bancaire_id")
    private Long compteBancaireId;

    @Column(name = "releve_bancaire_ligne_id")
    private Long releveBancaireLigneId;

    @Column(name = "paiement_id")
    private Long paiementId;

    @Column(name = "date_operation", nullable = false)
    private LocalDate dateOperation;

    @Column(name = "date_valeur")
    private LocalDate dateValeur;

    @Column(name = "reference_banque")
    private String referenceBanque;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_operation", nullable = false)
    private String typeOperation;

    @Column(name = "sens", nullable = false)
    private String sens;

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "frais_bancaires", nullable = false)
    private BigDecimal fraisBancaires = BigDecimal.ZERO;

    @Column(name = "statut_rapprochement")
    private String statutRapprochement = "NON_RAPPROCHE";

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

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

    public Long getReleveBancaireLigneId() {
        return releveBancaireLigneId;
    }

    public void setReleveBancaireLigneId(Long releveBancaireLigneId) {
        this.releveBancaireLigneId = releveBancaireLigneId;
    }

    public Long getPaiementId() {
        return paiementId;
    }

    public void setPaiementId(Long paiementId) {
        this.paiementId = paiementId;
    }

    public LocalDate getDateOperation() {
        return dateOperation;
    }

    public void setDateOperation(LocalDate dateOperation) {
        this.dateOperation = dateOperation;
    }

    public LocalDate getDateValeur() {
        return dateValeur;
    }

    public void setDateValeur(LocalDate dateValeur) {
        this.dateValeur = dateValeur;
    }

    public String getReferenceBanque() {
        return referenceBanque;
    }

    public void setReferenceBanque(String referenceBanque) {
        this.referenceBanque = referenceBanque;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeOperation() {
        return typeOperation;
    }

    public void setTypeOperation(String typeOperation) {
        this.typeOperation = typeOperation;
    }

    public String getSens() {
        return sens;
    }

    public void setSens(String sens) {
        this.sens = sens;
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

    public BigDecimal getFraisBancaires() {
        return fraisBancaires;
    }

    public void setFraisBancaires(BigDecimal fraisBancaires) {
        this.fraisBancaires = fraisBancaires;
    }

    public String getStatutRapprochement() {
        return statutRapprochement;
    }

    public void setStatutRapprochement(String statutRapprochement) {
        this.statutRapprochement = statutRapprochement;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }
}
