// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Signatures électroniques — table `signatures_electroniques`.
 */
@Entity
@Table(name = "signatures_electroniques")
public class SignatureElectronique extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "document_id", nullable = false)
    private Long documentId;

    @Column(name = "document_version_id", nullable = false)
    private Long documentVersionId;

    @Column(name = "signataire_id", nullable = false)
    private Long signataireId;

    @Column(name = "circuit_signature_id")
    private Long circuitSignatureId;

    @Column(name = "reference_signature", nullable = false)
    private String referenceSignature;

    @Column(name = "type_signature", nullable = false)
    private String typeSignature;

    @Column(name = "algorithme_signature")
    private String algorithmeSignature;

    @Column(name = "empreinte_document", nullable = false)
    private String empreinteDocument;

    @Column(name = "empreinte_signature")
    private String empreinteSignature;

    @Column(name = "identifiant_certificat")
    private String identifiantCertificat;

    @Column(name = "prestataire_signature")
    private String prestataireSignature;

    @Column(name = "date_demande", nullable = false)
    private LocalDateTime dateDemande;

    @Column(name = "date_signature")
    private LocalDateTime dateSignature;

    @Column(name = "statut")
    private String statut = "EN_ATTENTE";

    @Column(name = "motif_echec")
    private String motifEchec;

    @Column(name = "reference_externe")
    private String referenceExterne;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public Long getDocumentVersionId() {
        return documentVersionId;
    }

    public void setDocumentVersionId(Long documentVersionId) {
        this.documentVersionId = documentVersionId;
    }

    public Long getSignataireId() {
        return signataireId;
    }

    public void setSignataireId(Long signataireId) {
        this.signataireId = signataireId;
    }

    public Long getCircuitSignatureId() {
        return circuitSignatureId;
    }

    public void setCircuitSignatureId(Long circuitSignatureId) {
        this.circuitSignatureId = circuitSignatureId;
    }

    public String getReferenceSignature() {
        return referenceSignature;
    }

    public void setReferenceSignature(String referenceSignature) {
        this.referenceSignature = referenceSignature;
    }

    public String getTypeSignature() {
        return typeSignature;
    }

    public void setTypeSignature(String typeSignature) {
        this.typeSignature = typeSignature;
    }

    public String getAlgorithmeSignature() {
        return algorithmeSignature;
    }

    public void setAlgorithmeSignature(String algorithmeSignature) {
        this.algorithmeSignature = algorithmeSignature;
    }

    public String getEmpreinteDocument() {
        return empreinteDocument;
    }

    public void setEmpreinteDocument(String empreinteDocument) {
        this.empreinteDocument = empreinteDocument;
    }

    public String getEmpreinteSignature() {
        return empreinteSignature;
    }

    public void setEmpreinteSignature(String empreinteSignature) {
        this.empreinteSignature = empreinteSignature;
    }

    public String getIdentifiantCertificat() {
        return identifiantCertificat;
    }

    public void setIdentifiantCertificat(String identifiantCertificat) {
        this.identifiantCertificat = identifiantCertificat;
    }

    public String getPrestataireSignature() {
        return prestataireSignature;
    }

    public void setPrestataireSignature(String prestataireSignature) {
        this.prestataireSignature = prestataireSignature;
    }

    public LocalDateTime getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDateTime dateDemande) {
        this.dateDemande = dateDemande;
    }

    public LocalDateTime getDateSignature() {
        return dateSignature;
    }

    public void setDateSignature(LocalDateTime dateSignature) {
        this.dateSignature = dateSignature;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getMotifEchec() {
        return motifEchec;
    }

    public void setMotifEchec(String motifEchec) {
        this.motifEchec = motifEchec;
    }

    public String getReferenceExterne() {
        return referenceExterne;
    }

    public void setReferenceExterne(String referenceExterne) {
        this.referenceExterne = referenceExterne;
    }
}
