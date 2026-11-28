// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Encaissements clients — table `encaissements_clients`.
 */
@Entity
@Table(name = "encaissements_clients")
public class EncaissementClient extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "client_id", nullable = false)
    private Long clientId;

    @Column(name = "facture_client_id")
    private Long factureClientId;

    @Column(name = "paiement_id")
    private Long paiementId;

    @Column(name = "numero_encaissement", nullable = false)
    private String numeroEncaissement;

    @Column(name = "date_encaissement", nullable = false)
    private LocalDateTime dateEncaissement;

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "mode_paiement_id", nullable = false)
    private Long modePaiementId;

    @Column(name = "compte_bancaire_id")
    private Long compteBancaireId;

    @Column(name = "caisse_id")
    private Long caisseId;

    @Column(name = "reference_paiement")
    private String referencePaiement;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "recu_par", nullable = false)
    private Long recuPar;

    @Column(name = "confirme_par")
    private Long confirmePar;

    @Column(name = "date_confirmation")
    private LocalDateTime dateConfirmation;

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "observation")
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
