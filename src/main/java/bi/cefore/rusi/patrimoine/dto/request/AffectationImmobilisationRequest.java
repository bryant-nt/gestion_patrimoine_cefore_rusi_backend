// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour affectations immobilisations.
 */
public class AffectationImmobilisationRequest {

    private Long entiteId;

    @NotNull(message = "Immobilisation est obligatoire")
    private Long immobilisationId;

    private Long serviceId;

    private Long utilisateurId;

    private Long posteId;

    @Size(max = 255)
    private String lieuAffectation;

    @NotNull(message = "Date affectation est obligatoire")
    private LocalDate dateAffectation;

    private LocalDate dateFinAffectation;

    private Long affectePar;

    private Long receptionnePar;

    @Size(max = 50)
    private String etatInitial;

    @Size(max = 50)
    private String etatFinal;

    @Size(max = 100)
    private String referenceDocument;

    @Size(max = 30)
    private String statut;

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

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getPosteId() {
        return posteId;
    }

    public void setPosteId(Long posteId) {
        this.posteId = posteId;
    }

    public String getLieuAffectation() {
        return lieuAffectation;
    }

    public void setLieuAffectation(String lieuAffectation) {
        this.lieuAffectation = lieuAffectation;
    }

    public LocalDate getDateAffectation() {
        return dateAffectation;
    }

    public void setDateAffectation(LocalDate dateAffectation) {
        this.dateAffectation = dateAffectation;
    }

    public LocalDate getDateFinAffectation() {
        return dateFinAffectation;
    }

    public void setDateFinAffectation(LocalDate dateFinAffectation) {
        this.dateFinAffectation = dateFinAffectation;
    }

    public Long getAffectePar() {
        return affectePar;
    }

    public void setAffectePar(Long affectePar) {
        this.affectePar = affectePar;
    }

    public Long getReceptionnePar() {
        return receptionnePar;
    }

    public void setReceptionnePar(Long receptionnePar) {
        this.receptionnePar = receptionnePar;
    }

    public String getEtatInitial() {
        return etatInitial;
    }

    public void setEtatInitial(String etatInitial) {
        this.etatInitial = etatInitial;
    }

    public String getEtatFinal() {
        return etatFinal;
    }

    public void setEtatFinal(String etatFinal) {
        this.etatFinal = etatFinal;
    }

    public String getReferenceDocument() {
        return referenceDocument;
    }

    public void setReferenceDocument(String referenceDocument) {
        this.referenceDocument = referenceDocument;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
