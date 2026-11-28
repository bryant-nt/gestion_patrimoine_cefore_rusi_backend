// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import bi.cefore.rusi.shared.security.ChiffrementConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Comptes bancaires — table `comptes_bancaires`.
 */
@Entity
@Table(name = "comptes_bancaires")
public class CompteBancaire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "banque_id")
    private Long banqueId;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "journal_comptable_id")
    private Long journalComptableId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "numero_compte", nullable = false)
    @Convert(converter = ChiffrementConverter.class)
    private String numeroCompte;

    @Column(name = "titulaire")
    private String titulaire;

    @Column(name = "solde_initial", nullable = false)
    private BigDecimal soldeInitial = BigDecimal.ZERO;

    @Column(name = "date_solde_initial")
    private LocalDate dateSoldeInitial;

    @Column(name = "statut")
    private String statut = "ACTIF";

    @Column(name = "numero_masque")
    private String numeroMasque;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getBanqueId() {
        return banqueId;
    }

    public void setBanqueId(Long banqueId) {
        this.banqueId = banqueId;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getJournalComptableId() {
        return journalComptableId;
    }

    public void setJournalComptableId(Long journalComptableId) {
        this.journalComptableId = journalComptableId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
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

    public String getNumeroCompte() {
        return numeroCompte;
    }

    public void setNumeroCompte(String numeroCompte) {
        this.numeroCompte = numeroCompte;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    public BigDecimal getSoldeInitial() {
        return soldeInitial;
    }

    public void setSoldeInitial(BigDecimal soldeInitial) {
        this.soldeInitial = soldeInitial;
    }

    public LocalDate getDateSoldeInitial() {
        return dateSoldeInitial;
    }

    public void setDateSoldeInitial(LocalDate dateSoldeInitial) {
        this.dateSoldeInitial = dateSoldeInitial;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getNumeroMasque() {
        return numeroMasque;
    }

    public void setNumeroMasque(String numeroMasque) {
        this.numeroMasque = numeroMasque;
    }
}
