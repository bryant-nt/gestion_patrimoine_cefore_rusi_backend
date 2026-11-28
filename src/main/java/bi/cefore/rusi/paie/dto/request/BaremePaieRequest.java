// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour barèmes paie.
 */
public class BaremePaieRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    private String description;

    @NotBlank(message = "Type bareme est obligatoire")
    @Pattern(regexp = "SALAIRE|IMPOT|COTISATION|INDEMNITE|AUTRE", message = "Valeurs autorisées : SALAIRE, IMPOT, COTISATION, INDEMNITE, AUTRE")
    private String typeBareme;

    private Long deviseId;

    @NotNull(message = "Date debut application est obligatoire")
    private LocalDate dateDebutApplication;

    private LocalDate dateFinApplication;

    @Pattern(regexp = "BROUILLON|ACTIF|EXPIRE|INACTIF", message = "Valeurs autorisées : BROUILLON, ACTIF, EXPIRE, INACTIF")
    private String statut;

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

    public String getTypeBareme() {
        return typeBareme;
    }

    public void setTypeBareme(String typeBareme) {
        this.typeBareme = typeBareme;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDateDebutApplication() {
        return dateDebutApplication;
    }

    public void setDateDebutApplication(LocalDate dateDebutApplication) {
        this.dateDebutApplication = dateDebutApplication;
    }

    public LocalDate getDateFinApplication() {
        return dateFinApplication;
    }

    public void setDateFinApplication(LocalDate dateFinApplication) {
        this.dateFinApplication = dateFinApplication;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
