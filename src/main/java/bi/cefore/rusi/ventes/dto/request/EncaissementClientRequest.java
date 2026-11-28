// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour encaissements clients.
 */
public class EncaissementClientRequest {

    private Long entiteId;

    private Long exerciceComptableId;

    @NotNull(message = "Client est obligatoire")
    private Long clientId;

    private Long factureClientId;

    private Long paiementId;

    @Size(max = 50)
    private String numeroEncaissement;

    private LocalDateTime dateEncaissement;

    @NotNull(message = "Montant est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montant;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    @NotNull(message = "Mode paiement est obligatoire")
    private Long modePaiementId;

    private Long compteBancaireId;

    private Long caisseId;

    @Size(max = 100)
    private String referencePaiement;

    @Size(max = 30)
    private String statut;

    private Long recuPar;

    private Long confirmePar;

    private LocalDateTime dateConfirmation;

    private Long pieceComptableId;

    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Long getFactureClientId() {
        return factureClientId;
    }

    public void setFactureClientId(Long factureClientId) {
        this.factureClientId = factureClientId;
    }

    public Long getPaiementId() {
        return paiementId;
    }

    public void setPaiementId(Long paiementId) {
        this.paiementId = paiementId;
    }

    public String getNumeroEncaissement() {
        return numeroEncaissement;
    }

    public void setNumeroEncaissement(String numeroEncaissement) {
        this.numeroEncaissement = numeroEncaissement;
    }

    public LocalDateTime getDateEncaissement() {
        return dateEncaissement;
    }

    public void setDateEncaissement(LocalDateTime dateEncaissement) {
        this.dateEncaissement = dateEncaissement;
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

    public Long getModePaiementId() {
        return modePaiementId;
    }

    public void setModePaiementId(Long modePaiementId) {
        this.modePaiementId = modePaiementId;
    }

    public Long getCompteBancaireId() {
        return compteBancaireId;
    }

    public void setCompteBancaireId(Long compteBancaireId) {
        this.compteBancaireId = compteBancaireId;
    }

    public Long getCaisseId() {
        return caisseId;
    }

    public void setCaisseId(Long caisseId) {
        this.caisseId = caisseId;
    }

    public String getReferencePaiement() {
        return referencePaiement;
    }

    public void setReferencePaiement(String referencePaiement) {
        this.referencePaiement = referencePaiement;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getRecuPar() {
        return recuPar;
    }

    public void setRecuPar(Long recuPar) {
        this.recuPar = recuPar;
    }

    public Long getConfirmePar() {
        return confirmePar;
    }

    public void setConfirmePar(Long confirmePar) {
        this.confirmePar = confirmePar;
    }

    public LocalDateTime getDateConfirmation() {
        return dateConfirmation;
    }

    public void setDateConfirmation(LocalDateTime dateConfirmation) {
        this.dateConfirmation = dateConfirmation;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
