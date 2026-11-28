// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour mouvements immobilisations.
 */
public class MouvementImmobilisationRequest {

    private Long entiteId;

    @NotNull(message = "Immobilisation est obligatoire")
    private Long immobilisationId;

    @Size(max = 50)
    private String numeroMouvement;

    @NotBlank(message = "Type mouvement est obligatoire")
    @Size(max = 50)
    private String typeMouvement;

    private LocalDateTime dateMouvement;

    private Long serviceSourceId;

    private Long serviceDestinationId;

    private Long utilisateurSourceId;

    private Long utilisateurDestinationId;

    @Size(max = 255)
    private String lieuSource;

    @Size(max = 255)
    private String lieuDestination;

    private String motif;

    private Long effectuePar;

    private Long validePar;

    private LocalDateTime dateValidation;

    @Size(max = 30)
    private String statut;

    @Size(max = 100)
    private String documentReference;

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
