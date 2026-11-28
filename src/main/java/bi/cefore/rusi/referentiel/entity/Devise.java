// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Devises — table `devises`.
 */
@Entity
@Table(name = "devises")
public class Devise extends BaseEntity {

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "symbole")
    private String symbole;

    @Column(name = "nombre_decimales", nullable = false)
    private Integer nombreDecimales = Integer.valueOf(2);

    @Column(name = "mode_arrondi", nullable = false)
    private String modeArrondi = "HALF_UP";

    @Column(name = "est_devise_base", nullable = false)
    private Boolean estDeviseBase = Boolean.FALSE;

    @Column(name = "statut")
    private String statut = "ACTIF";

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

    public String getSymbole() {
        return symbole;
    }

    public void setSymbole(String symbole) {
        this.symbole = symbole;
    }

    public Integer getNombreDecimales() {
        return nombreDecimales;
    }

    public void setNombreDecimales(Integer nombreDecimales) {
        this.nombreDecimales = nombreDecimales;
    }

    public String getModeArrondi() {
        return modeArrondi;
    }

    public void setModeArrondi(String modeArrondi) {
        this.modeArrondi = modeArrondi;
    }

    public Boolean getEstDeviseBase() {
        return estDeviseBase;
    }

    public void setEstDeviseBase(Boolean estDeviseBase) {
        this.estDeviseBase = estDeviseBase;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
