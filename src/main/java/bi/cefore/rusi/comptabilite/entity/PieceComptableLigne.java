// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Pièces comptables lignes — table `pieces_comptables_lignes`.
 */
@Entity
@Table(name = "pieces_comptables_lignes")
public class PieceComptableLigne extends BaseEntity {

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "tiers_id")
    private Long tiersId;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "axe_analytique_id")
    private Long axeAnalytiqueId;

    @Column(name = "projet_id")
    private Long projetId;

    @Column(name = "centre_cout_id")
    private Long centreCoutId;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "debit", nullable = false)
    private BigDecimal debit = BigDecimal.ZERO;

    @Column(name = "credit", nullable = false)
    private BigDecimal credit = BigDecimal.ZERO;

    @Column(name = "montant_devise_origine")
    private BigDecimal montantDeviseOrigine;

    @Column(name = "taux_change")
    private BigDecimal tauxChange;

    @Column(name = "reference")
    private String reference;

    @Column(name = "ordre_ligne", nullable = false)
    private Integer ordreLigne = Integer.valueOf(1);

    @Column(name = "code_lettrage")
    private String codeLettrage;

    @Column(name = "date_echeance")
    private LocalDate dateEcheance;

    @Column(name = "quantite")
    private BigDecimal quantite;

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getAxeAnalytiqueId() {
        return axeAnalytiqueId;
    }

    public void setAxeAnalytiqueId(Long axeAnalytiqueId) {
        this.axeAnalytiqueId = axeAnalytiqueId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public Long getCentreCoutId() {
        return centreCoutId;
    }

    public void setCentreCoutId(Long centreCoutId) {
        this.centreCoutId = centreCoutId;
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

    public BigDecimal getMontantDeviseOrigine() {
        return montantDeviseOrigine;
    }

    public void setMontantDeviseOrigine(BigDecimal montantDeviseOrigine) {
        this.montantDeviseOrigine = montantDeviseOrigine;
    }

    public BigDecimal getTauxChange() {
        return tauxChange;
    }

    public void setTauxChange(BigDecimal tauxChange) {
        this.tauxChange = tauxChange;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Integer getOrdreLigne() {
        return ordreLigne;
    }

    public void setOrdreLigne(Integer ordreLigne) {
        this.ordreLigne = ordreLigne;
    }

    public String getCodeLettrage() {
        return codeLettrage;
    }

    public void setCodeLettrage(String codeLettrage) {
        this.codeLettrage = codeLettrage;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public BigDecimal getQuantite() {
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }
}
