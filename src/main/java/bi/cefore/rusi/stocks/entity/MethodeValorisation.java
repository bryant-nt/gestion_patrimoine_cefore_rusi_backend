// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Méthodes valorisation — table `methodes_valorisation`.
 */
@Entity
@Table(name = "methodes_valorisation")
public class MethodeValorisation extends BaseEntity {

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "methode", nullable = false)
    private String methode;

    @Column(name = "est_methode_par_defaut", nullable = false)
    private Boolean estMethodeParDefaut = Boolean.FALSE;

    @Column(name = "est_active", nullable = false)
    private Boolean estActive = Boolean.TRUE;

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

    public String getMethode() {
        return methode;
    }

    public void setMethode(String methode) {
        this.methode = methode;
    }

    public Boolean getEstMethodeParDefaut() {
        return estMethodeParDefaut;
    }

    public void setEstMethodeParDefaut(Boolean estMethodeParDefaut) {
        this.estMethodeParDefaut = estMethodeParDefaut;
    }

    public Boolean getEstActive() {
        return estActive;
    }

    public void setEstActive(Boolean estActive) {
        this.estActive = estActive;
    }
}
