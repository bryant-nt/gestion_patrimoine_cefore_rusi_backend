// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Réceptions — table `receptions`.
 */
@Entity
@Table(name = "receptions")
public class Reception extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "commande_achat_id", nullable = false)
    private Long commandeAchatId;

    @Column(name = "numero_reception", nullable = false)
    private String numeroReception;

    @Column(name = "date_reception", nullable = false)
    private LocalDateTime dateReception;

    @Column(name = "type_reception", nullable = false)
    private String typeReception;

    @Column(name = "lieu_reception")
    private String lieuReception;

    @Column(name = "livreur")
    private String livreur;

    @Column(name = "reference_bon_livraison")
    private String referenceBonLivraison;

    @Column(name = "conformite_globale", nullable = false)
    private String conformiteGlobale;

    @Column(name = "observations")
    private String observations;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "receptionne_par", nullable = false)
    private Long receptionnePar;

    @Column(name = "controle_par")
    private Long controlePar;

    @Column(name = "date_controle")
    private LocalDateTime dateControle;

    @Column(name = "document_id")
    private Long documentId;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCommandeAchatId() {
        return commandeAchatId;
    }

    public void setCommandeAchatId(Long commandeAchatId) {
        this.commandeAchatId = commandeAchatId;
    }

    public String getNumeroReception() {
        return numeroReception;
    }

    public void setNumeroReception(String numeroReception) {
        this.numeroReception = numeroReception;
    }

    public LocalDateTime getDateReception() {
        return dateReception;
    }

    public void setDateReception(LocalDateTime dateReception) {
        this.dateReception = dateReception;
    }

    public String getTypeReception() {
        return typeReception;
    }

    public void setTypeReception(String typeReception) {
        this.typeReception = typeReception;
    }

    public String getLieuReception() {
        return lieuReception;
    }

    public void setLieuReception(String lieuReception) {
        this.lieuReception = lieuReception;
    }

    public String getLivreur() {
        return livreur;
    }

    public void setLivreur(String livreur) {
        this.livreur = livreur;
    }

    public String getReferenceBonLivraison() {
        return referenceBonLivraison;
    }

    public void setReferenceBonLivraison(String referenceBonLivraison) {
        this.referenceBonLivraison = referenceBonLivraison;
    }

    public String getConformiteGlobale() {
        return conformiteGlobale;
    }

    public void setConformiteGlobale(String conformiteGlobale) {
        this.conformiteGlobale = conformiteGlobale;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getReceptionnePar() {
        return receptionnePar;
    }

    public void setReceptionnePar(Long receptionnePar) {
        this.receptionnePar = receptionnePar;
    }

    public Long getControlePar() {
        return controlePar;
    }

    public void setControlePar(Long controlePar) {
        this.controlePar = controlePar;
    }

    public LocalDateTime getDateControle() {
        return dateControle;
    }

    public void setDateControle(LocalDateTime dateControle) {
        this.dateControle = dateControle;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }
}
