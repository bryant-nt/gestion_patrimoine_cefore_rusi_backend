// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour taxes.
 */
public class TaxeRequest {

    private Long categorieTaxeId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    @NotNull(message = "Taux est obligatoire")
    private BigDecimal taux;

    @NotBlank(message = "Base calcul est obligatoire")
    @Size(max = 30)
    private String baseCalcul;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    private Boolean estInclusif;

    @Size(max = 20)
    private String statut;

    public Long getCategorieTaxeId() {
        return categorieTaxeId;
    }

    public void setCategorieTaxeId(Long categorieTaxeId) {
        this.categorieTaxeId = categorieTaxeId;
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

    public BigDecimal getTaux() {
        return taux;
    }

    public void setTaux(BigDecimal taux) {
        this.taux = taux;
    }

    public String getBaseCalcul() {
        return baseCalcul;
    }

    public void setBaseCalcul(String baseCalcul) {
        this.baseCalcul = baseCalcul;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public Boolean getEstInclusif() {
        return estInclusif;
    }

    public void setEstInclusif(Boolean estInclusif) {
        this.estInclusif = estInclusif;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
