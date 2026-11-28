// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Lieux géographiques — table `lieux_geographiques`.
 */
@Entity
@Table(name = "lieux_geographiques")
public class LieuxGeographique extends BaseEntity {

    @Column(name = "lieu_parent_id")
    private Long lieuParentId;

    @Column(name = "code")
    private String code;

    @Column(name = "nom", nullable = false)
    private String nom;

    @Column(name = "type_lieu", nullable = false)
    private String typeLieu;

    @Column(name = "pays")
    private String pays;

    @Column(name = "latitude")
    private BigDecimal latitude;

    @Column(name = "longitude")
    private BigDecimal longitude;

    @Column(name = "statut")
    private String statut = "ACTIF";

    public Long getLieuParentId() {
        return lieuParentId;
    }

    public void setLieuParentId(Long lieuParentId) {
        this.lieuParentId = lieuParentId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTypeLieu() {
        return typeLieu;
    }

    public void setTypeLieu(String typeLieu) {
        this.typeLieu = typeLieu;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
