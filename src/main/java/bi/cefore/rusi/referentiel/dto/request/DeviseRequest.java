// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour devises.
 */
public class DeviseRequest {

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 3)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 100)
    private String libelle;

    @Size(max = 10)
    private String symbole;

    private Integer nombreDecimales;

    @Size(max = 20)
    private String modeArrondi;

    private Boolean estDeviseBase;

    @Size(max = 20)
    private String statut;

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
