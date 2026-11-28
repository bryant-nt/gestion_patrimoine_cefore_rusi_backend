// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Circuits signature — table `circuits_signature`.
 */
@Entity
@Table(name = "circuits_signature")
public class CircuitSignature extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "type_document", nullable = false)
    private String typeDocument;

    @Column(name = "mode_signature", nullable = false)
    private String modeSignature;

    @Column(name = "ordre_signature")
    private String ordreSignature = "SEQUENTIEL";

    @Column(name = "nombre_signatures_requises", nullable = false)
    private Integer nombreSignaturesRequises = Integer.valueOf(1);

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

    @Column(name = "cree_par")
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
