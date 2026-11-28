// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Justifications avances — table `justifications_avances`.
 */
@Entity
@Table(name = "justifications_avances")
public class JustificationAvance extends BaseEntity {

    @Column(name = "avance_id")
    private Long avanceId;

    @Column(name = "numero_justification", nullable = false)
    private String numeroJustification;

    @Column(name = "date_justification", nullable = false)
    private LocalDate dateJustification;

    @Column(name = "type_justificatif", nullable = false)
    private String typeJustificatif;

    @Column(name = "reference_document")
    private String referenceDocument;

    @Column(name = "montant_justifie", nullable = false)
    private BigDecimal montantJustifie;

    @Column(name = "tiers_id")
    private Long tiersId;

    @Column(name = "document_id")
    private Long documentId;

    @Column(name = "observation")
    private String observation;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "soumis_par")
    private Long soumisPar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "date_validation")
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
