// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour justifications avances.
 */
public class JustificationAvanceRequest {

    private Long avanceId;

    @Size(max = 50)
    private String numeroJustification;

    @NotNull(message = "Date justification est obligatoire")
    private LocalDate dateJustification;

    @NotBlank(message = "Type justificatif est obligatoire")
    @Size(max = 50)
    private String typeJustificatif;

    @Size(max = 100)
    private String referenceDocument;

    @NotNull(message = "Montant justifie est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantJustifie;

    private Long tiersId;

    private Long documentId;

    private String observation;

    @Size(max = 30)
    private String statut;

    private Long soumisPar;

    private Long validePar;

    private LocalDateTime dateValidation;

    public Long getAvanceId() {
        return avanceId;
    }

    public void setAvanceId(Long avanceId) {
        this.avanceId = avanceId;
    }

    public String getNumeroJustification() {
        return numeroJustification;
    }

    public void setNumeroJustification(String numeroJustification) {
        this.numeroJustification = numeroJustification;
    }

    public LocalDate getDateJustification() {
        return dateJustification;
    }

    public void setDateJustification(LocalDate dateJustification) {
        this.dateJustification = dateJustification;
    }

    public String getTypeJustificatif() {
        return typeJustificatif;
    }

    public void setTypeJustificatif(String typeJustificatif) {
        this.typeJustificatif = typeJustificatif;
    }

    public String getReferenceDocument() {
        return referenceDocument;
    }

    public void setReferenceDocument(String referenceDocument) {
        this.referenceDocument = referenceDocument;
    }

    public BigDecimal getMontantJustifie() {
        return montantJustifie;
    }

    public void setMontantJustifie(BigDecimal montantJustifie) {
        this.montantJustifie = montantJustifie;
    }

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getSoumisPar() {
        return soumisPar;
    }

    public void setSoumisPar(Long soumisPar) {
        this.soumisPar = soumisPar;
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
}
