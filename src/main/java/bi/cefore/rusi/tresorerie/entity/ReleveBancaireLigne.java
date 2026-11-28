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
 * Relevés bancaires lignes — table `releves_bancaires_lignes`.
 */
@Entity
@Table(name = "releves_bancaires_lignes")
public class ReleveBancaireLigne extends BaseEntity {

    @Column(name = "releve_bancaire_id")
    private Long releveBancaireId;

    @Column(name = "numero_ligne", nullable = false)
    private Integer numeroLigne;

    @Column(name = "date_operation", nullable = false)
    private LocalDate dateOperation;

    @Column(name = "date_valeur")
    private LocalDate dateValeur;

    @Column(name = "reference_banque")
    private String referenceBanque;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "debit", nullable = false)
    private BigDecimal debit = BigDecimal.ZERO;

    @Column(name = "credit", nullable = false)
    private BigDecimal credit = BigDecimal.ZERO;

    @Column(name = "solde")
    private BigDecimal solde;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "empreinte_operation")
    private String empreinteOperation;

    @Column(name = "statut_rapprochement")
    private String statutRapprochement = "NON_RAPPROCHE";

    public Long getReleveBancaireId() {
        return releveBancaireId;
    }

    public void setReleveBancaireId(Long releveBancaireId) {
        this.releveBancaireId = releveBancaireId;
    }

    public Integer getNumeroLigne() {
        return numeroLigne;
    }

    public void setNumeroLigne(Integer numeroLigne) {
        this.numeroLigne = numeroLigne;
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

    public BigDecimal getDebit() {
        return debit;
    }

    public void setDebit(BigDecimal debit) {
        this.debit = debit;
    }

    public BigDecimal getCredit() {
        return credit;
    }

    public void setCredit(BigDecimal credit) {
        this.credit = credit;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getEmpreinteOperation() {
        return empreinteOperation;
    }

    public void setEmpreinteOperation(String empreinteOperation) {
        this.empreinteOperation = empreinteOperation;
    }

    public String getStatutRapprochement() {
        return statutRapprochement;
    }

    public void setStatutRapprochement(String statutRapprochement) {
        this.statutRapprochement = statutRapprochement;
    }
}
