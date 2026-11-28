// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour relevés bancaires.
 */
public class ReleveBancaireRequest {

    private Long entiteId;

    private Long compteBancaireId;

    @Size(max = 100)
    private String numeroReleve;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "Date fin est obligatoire")
    private LocalDate dateFin;

    private LocalDateTime dateReception;

    @NotNull(message = "Solde initial est obligatoire")
    private BigDecimal soldeInitial;

    private BigDecimal totalDebits;

    private BigDecimal totalCredits;

    @NotNull(message = "Solde final est obligatoire")
    private BigDecimal soldeFinal;

    private Long deviseId;

    @Size(max = 255)
    private String nomFichier;

    @Size(max = 128)
    private String empreinteFichier;

    @Size(max = 30)
    private String formatImport;

    @Size(max = 30)
    private String statut;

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
