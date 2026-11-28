// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Emplacements — table `emplacements`.
 */
@Entity
@Table(name = "emplacements")
public class Emplacement extends BaseEntity {

    @Column(name = "entrepot_id", nullable = false)
    private Long entrepotId;

    @Column(name = "emplacement_parent_id")
    private Long emplacementParentId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_emplacement")
    private String typeEmplacement;

    @Column(name = "description")
    private String description;

    @Column(name = "capacite_maximale")
    private BigDecimal capaciteMaximale;

    @Column(name = "unite_capacite_id")
    private Long uniteCapaciteId;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

    public Long getEntrepotId() {
        return entrepotId;
    }

    public void setEntrepotId(Long entrepotId) {
        this.entrepotId = entrepotId;
    }

    public Long getEmplacementParentId() {
        return emplacementParentId;
    }

    public void setEmplacementParentId(Long emplacementParentId) {
        this.emplacementParentId = emplacementParentId;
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

    public String getTypeEmplacement() {
        return typeEmplacement;
    }

    public void setTypeEmplacement(String typeEmplacement) {
        this.typeEmplacement = typeEmplacement;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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
