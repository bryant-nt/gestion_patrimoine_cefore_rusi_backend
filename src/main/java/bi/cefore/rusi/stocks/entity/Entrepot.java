// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entrepôts — table `entrepots`.
 */
@Entity
@Table(name = "entrepots")
public class Entrepot extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "type_entrepot")
    private String typeEntrepot;

    @Column(name = "adresse")
    private String adresse;

    @Column(name = "responsable_id")
    private Long responsableId;

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "capacite_maximale")
    private BigDecimal capaciteMaximale;

    @Column(name = "unite_capacite_id")
    private Long uniteCapaciteId;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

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

    public String getTypeEntrepot() {
        return typeEntrepot;
    }

    public void setTypeEntrepot(String typeEntrepot) {
        this.typeEntrepot = typeEntrepot;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public BigDecimal getCapaciteMaximale() {
        return capaciteMaximale;
    }

    public void setCapaciteMaximale(BigDecimal capaciteMaximale) {
        this.capaciteMaximale = capaciteMaximale;
    }

    public Long getUniteCapaciteId() {
        return uniteCapaciteId;
    }

    public void setUniteCapaciteId(Long uniteCapaciteId) {
        this.uniteCapaciteId = uniteCapaciteId;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
