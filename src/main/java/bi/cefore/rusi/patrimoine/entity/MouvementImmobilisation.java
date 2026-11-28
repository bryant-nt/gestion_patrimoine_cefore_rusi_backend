// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Mouvements immobilisations — table `mouvements_immobilisations`.
 */
@Entity
@Table(name = "mouvements_immobilisations")
public class MouvementImmobilisation extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "immobilisation_id", nullable = false)
    private Long immobilisationId;

    @Column(name = "numero_mouvement", nullable = false)
    private String numeroMouvement;

    @Column(name = "type_mouvement", nullable = false)
    private String typeMouvement;

    @Column(name = "date_mouvement", nullable = false)
    private LocalDateTime dateMouvement;

    @Column(name = "service_source_id")
    private Long serviceSourceId;

    @Column(name = "service_destination_id")
    private Long serviceDestinationId;

    @Column(name = "utilisateur_source_id")
    private Long utilisateurSourceId;

    @Column(name = "utilisateur_destination_id")
    private Long utilisateurDestinationId;

    @Column(name = "lieu_source")
    private String lieuSource;

    @Column(name = "lieu_destination")
    private String lieuDestination;

    @Column(name = "motif")
    private String motif;

    @Column(name = "effectue_par", nullable = false)
    private Long effectuePar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "document_reference")
    private String documentReference;

    @Column(name = "observation")
    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getImmobilisationId() {
        return immobilisationId;
    }

    public void setImmobilisationId(Long immobilisationId) {
        this.immobilisationId = immobilisationId;
    }

    public String getNumeroMouvement() {
        return numeroMouvement;
    }

    public void setNumeroMouvement(String numeroMouvement) {
        this.numeroMouvement = numeroMouvement;
    }

    public String getTypeMouvement() {
        return typeMouvement;
    }

    public void setTypeMouvement(String typeMouvement) {
        this.typeMouvement = typeMouvement;
    }

    public LocalDateTime getDateMouvement() {
        return dateMouvement;
    }

    public void setDateMouvement(LocalDateTime dateMouvement) {
        this.dateMouvement = dateMouvement;
    }

    public Long getServiceSourceId() {
        return serviceSourceId;
    }

    public void setServiceSourceId(Long serviceSourceId) {
        this.serviceSourceId = serviceSourceId;
    }

    public Long getServiceDestinationId() {
        return serviceDestinationId;
    }

    public void setServiceDestinationId(Long serviceDestinationId) {
        this.serviceDestinationId = serviceDestinationId;
    }

    public Long getUtilisateurSourceId() {
        return utilisateurSourceId;
    }

    public void setUtilisateurSourceId(Long utilisateurSourceId) {
        this.utilisateurSourceId = utilisateurSourceId;
    }

    public Long getUtilisateurDestinationId() {
        return utilisateurDestinationId;
    }

    public void setUtilisateurDestinationId(Long utilisateurDestinationId) {
        this.utilisateurDestinationId = utilisateurDestinationId;
    }

    public String getLieuSource() {
        return lieuSource;
    }

    public void setLieuSource(String lieuSource) {
        this.lieuSource = lieuSource;
    }

    public String getLieuDestination() {
        return lieuDestination;
    }

    public void setLieuDestination(String lieuDestination) {
        this.lieuDestination = lieuDestination;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Long getEffectuePar() {
        return effectuePar;
    }

    public void setEffectuePar(Long effectuePar) {
        this.effectuePar = effectuePar;
    }

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getDocumentReference() {
        return documentReference;
    }

    public void setDocumentReference(String documentReference) {
        this.documentReference = documentReference;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
