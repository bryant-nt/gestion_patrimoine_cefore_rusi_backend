// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour rapprochements bancaires.
 */
public class RapprochementBancaireRequest {

    private Long entiteId;

    private Long compteBancaireId;

    private Long releveBancaireId;

    @Size(max = 50)
    private String numeroRapprochement;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "Date fin est obligatoire")
    private LocalDate dateFin;

    private LocalDateTime dateRapprochement;

    @NotNull(message = "Solde comptable est obligatoire")
    private BigDecimal soldeComptable;

    @NotNull(message = "Solde bancaire est obligatoire")
    private BigDecimal soldeBancaire;

    @NotNull(message = "Ecart est obligatoire")
    private BigDecimal ecart;

    @NotBlank(message = "Type rapprochement est obligatoire")
    @Size(max = 30)
    private String typeRapprochement;

    @Size(max = 30)
    private String statut;

    private Long rapprochePar;

    private Long validePar;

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
