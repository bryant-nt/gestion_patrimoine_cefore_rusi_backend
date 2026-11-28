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
 * Relevés bancaires — table `releves_bancaires`.
 */
@Entity
@Table(name = "releves_bancaires")
public class ReleveBancaire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "compte_bancaire_id")
    private Long compteBancaireId;

    @Column(name = "numero_releve")
    private String numeroReleve;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDate dateFin;

    @Column(name = "date_reception")
    private LocalDateTime dateReception;

    @Column(name = "solde_initial", nullable = false)
    private BigDecimal soldeInitial;

    @Column(name = "total_debits", nullable = false)
    private BigDecimal totalDebits = BigDecimal.ZERO;

    @Column(name = "total_credits", nullable = false)
    private BigDecimal totalCredits = BigDecimal.ZERO;

    @Column(name = "solde_final", nullable = false)
    private BigDecimal soldeFinal;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "nom_fichier")
    private String nomFichier;

    @Column(name = "empreinte_fichier")
    private String empreinteFichier;

    @Column(name = "format_import")
    private String formatImport;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "importe_par")
    private Long importePar;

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

    public String getNumeroReleve() {
        return numeroReleve;
    }

    public void setNumeroReleve(String numeroReleve) {
        this.numeroReleve = numeroReleve;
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

    public LocalDateTime getDateReception() {
        return dateReception;
    }

    public void setDateReception(LocalDateTime dateReception) {
        this.dateReception = dateReception;
    }

    public BigDecimal getSoldeInitial() {
        return soldeInitial;
    }

    public void setSoldeInitial(BigDecimal soldeInitial) {
        this.soldeInitial = soldeInitial;
    }

    public BigDecimal getTotalDebits() {
        return totalDebits;
    }

    public void setTotalDebits(BigDecimal totalDebits) {
        this.totalDebits = totalDebits;
    }

    public BigDecimal getTotalCredits() {
        return totalCredits;
    }

    public void setTotalCredits(BigDecimal totalCredits) {
        this.totalCredits = totalCredits;
    }

    public BigDecimal getSoldeFinal() {
        return soldeFinal;
    }

    public void setSoldeFinal(BigDecimal soldeFinal) {
        this.soldeFinal = soldeFinal;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getNomFichier() {
        return nomFichier;
    }

    public void setNomFichier(String nomFichier) {
        this.nomFichier = nomFichier;
    }

    public String getEmpreinteFichier() {
        return empreinteFichier;
    }

    public void setEmpreinteFichier(String empreinteFichier) {
        this.empreinteFichier = empreinteFichier;
    }

    public String getFormatImport() {
        return formatImport;
    }

    public void setFormatImport(String formatImport) {
        this.formatImport = formatImport;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getImportePar() {
        return importePar;
    }

    public void setImportePar(Long importePar) {
        this.importePar = importePar;
    }
}
