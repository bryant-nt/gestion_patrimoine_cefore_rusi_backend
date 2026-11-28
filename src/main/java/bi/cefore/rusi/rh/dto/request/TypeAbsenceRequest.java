// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour types absences.
 */
public class TypeAbsenceRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    private String description;

    private Boolean justificatifObligatoire;

    private Boolean impactePaie;

    private Boolean estRemuneree;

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

    public Boolean getJustificatifObligatoire() {
        return justificatifObligatoire;
    }

    public void setJustificatifObligatoire(Boolean justificatifObligatoire) {
        this.justificatifObligatoire = justificatifObligatoire;
    }

    public Boolean getImpactePaie() {
        return impactePaie;
    }

    public void setImpactePaie(Boolean impactePaie) {
        this.impactePaie = impactePaie;
    }

    public Boolean getEstRemuneree() {
        return estRemuneree;
    }

    public void setEstRemuneree(Boolean estRemuneree) {
        this.estRemuneree = estRemuneree;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
