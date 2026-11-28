// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour signatures électroniques.
 */
public class SignatureElectroniqueRequest {

    private Long entiteId;

    @NotNull(message = "Document est obligatoire")
    private Long documentId;

    @NotNull(message = "Document version est obligatoire")
    private Long documentVersionId;

    @NotNull(message = "Signataire est obligatoire")
    private Long signataireId;

    private Long circuitSignatureId;

    @NotBlank(message = "Reference signature est obligatoire")
    @Size(max = 150)
    private String referenceSignature;

    @NotBlank(message = "Type signature est obligatoire")
    @Size(max = 30)
    private String typeSignature;

    @Size(max = 100)
    private String algorithmeSignature;

    @NotBlank(message = "Empreinte document est obligatoire")
    @Size(max = 64)
    private String empreinteDocument;

    private String empreinteSignature;

    @Size(max = 255)
    private String identifiantCertificat;

    @Size(max = 200)
    private String prestataireSignature;

    private LocalDateTime dateDemande;

    private LocalDateTime dateSignature;

    @Size(max = 30)
    private String statut;

    private String motifEchec;

    @Size(max = 255)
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
