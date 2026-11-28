// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour ouvertures caisses.
 */
public class OuvertureCaisseRequest {

    private Long entiteId;

    private Long caisseId;

    private LocalDateTime dateOuverture;

    @NotNull(message = "Solde initial est obligatoire")
    private BigDecimal soldeInitial;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantFondCaisse;

    private Long deviseId;

    private Long responsableId;

    private Long ouvertPar;

    @Size(max = 30)
    private String statut;

    private String observations;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCaisseId() {
        return caisseId;
    }

    public void setCaisseId(Long caisseId) {
        this.caisseId = caisseId;
    }

    public LocalDateTime getDateOuverture() {
        return dateOuverture;
    }

    public void setDateOuverture(LocalDateTime dateOuverture) {
        this.dateOuverture = dateOuverture;
    }

    public BigDecimal getSoldeInitial() {
        return soldeInitial;
    }

    public void setSoldeInitial(BigDecimal soldeInitial) {
        this.soldeInitial = soldeInitial;
    }

    public BigDecimal getMontantFondCaisse() {
        return montantFondCaisse;
    }

    public void setMontantFondCaisse(BigDecimal montantFondCaisse) {
        this.montantFondCaisse = montantFondCaisse;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public Long getOuvertPar() {
        return ouvertPar;
    }

    public void setOuvertPar(Long ouvertPar) {
        this.ouvertPar = ouvertPar;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}
