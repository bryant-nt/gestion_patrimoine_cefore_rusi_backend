// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour circuits signature.
 */
public class CircuitSignatureRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private String description;

    @NotBlank(message = "Type document est obligatoire")
    @Size(max = 100)
    private String typeDocument;

    @NotBlank(message = "Mode signature est obligatoire")
    @Size(max = 30)
    private String modeSignature;

    @Size(max = 30)
    private String ordreSignature;

    private Integer nombreSignaturesRequises;

    private Boolean estActif;

    private Long creePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTypeDocument() {
        return typeDocument;
    }

    public void setTypeDocument(String typeDocument) {
        this.typeDocument = typeDocument;
    }

    public String getModeSignature() {
        return modeSignature;
    }

    public void setModeSignature(String modeSignature) {
        this.modeSignature = modeSignature;
    }

    public String getOrdreSignature() {
        return ordreSignature;
    }

    public void setOrdreSignature(String ordreSignature) {
        this.ordreSignature = ordreSignature;
    }

    public Integer getNombreSignaturesRequises() {
        return nombreSignaturesRequises;
    }

    public void setNombreSignaturesRequises(Integer nombreSignaturesRequises) {
        this.nombreSignaturesRequises = nombreSignaturesRequises;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }
}
