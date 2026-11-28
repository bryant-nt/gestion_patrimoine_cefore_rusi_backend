// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour comptes bancaires.
 */
public class CompteBancaireRequest {

    private Long entiteId;

    private Long banqueId;

    private Long deviseId;

    private Long journalComptableId;

    private Long compteComptableId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    @Size(max = 255)
    private String numeroCompte;

    @Size(max = 150)
    private String titulaire;

    private BigDecimal soldeInitial;

    private LocalDate dateSoldeInitial;

    @Size(max = 20)
    private String statut;

    @Size(max = 40)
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
