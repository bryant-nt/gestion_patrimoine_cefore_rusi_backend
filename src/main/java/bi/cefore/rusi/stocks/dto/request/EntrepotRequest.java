// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour entrepôts.
 */
public class EntrepotRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 255)
    private String libelle;

    private String description;

    @Size(max = 50)
    private String typeEntrepot;

    @Size(max = 500)
    private String adresse;

    private Long responsableId;

    @Size(max = 30)
    private String telephone;

    private BigDecimal capaciteMaximale;

    private Long uniteCapaciteId;

    private Boolean estActif;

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
