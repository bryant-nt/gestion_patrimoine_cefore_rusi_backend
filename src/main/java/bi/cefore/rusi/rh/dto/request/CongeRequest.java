// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour congés.
 */
public class CongeRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @NotNull(message = "Annee est obligatoire")
    private Integer annee;

    @NotBlank(message = "Type conge est obligatoire")
    @Pattern(regexp = "ANNUEL|MALADIE|MATERNITE|PATERNITE|EXCEPTIONNEL|AUTRE", message = "Valeurs autorisées : ANNUEL, MALADIE, MATERNITE, PATERNITE, EXCEPTIONNEL, AUTRE")
    private String typeConge;

    private BigDecimal soldeInitial;

    private BigDecimal joursAcquis;

    private BigDecimal joursPris;

    private BigDecimal joursReportes;

    private BigDecimal joursRestants;

    private LocalDateTime dateDerniereMaj;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getEmployeId() {
        return employeId;
    }

    public void setEmployeId(Long employeId) {
        this.employeId = employeId;
    }

    public Integer getAnnee() {
        return annee;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
    }

    public String getTypeConge() {
        return typeConge;
    }

    public void setTypeConge(String typeConge) {
        this.typeConge = typeConge;
    }

    public BigDecimal getSoldeInitial() {
        return soldeInitial;
    }

    public void setSoldeInitial(BigDecimal soldeInitial) {
        this.soldeInitial = soldeInitial;
    }

    public BigDecimal getJoursAcquis() {
        return joursAcquis;
    }

    public void setJoursAcquis(BigDecimal joursAcquis) {
        this.joursAcquis = joursAcquis;
    }

    public BigDecimal getJoursPris() {
        return joursPris;
    }

    public void setJoursPris(BigDecimal joursPris) {
        this.joursPris = joursPris;
    }

    public BigDecimal getJoursReportes() {
        return joursReportes;
    }

    public void setJoursReportes(BigDecimal joursReportes) {
        this.joursReportes = joursReportes;
    }

    public BigDecimal getJoursRestants() {
        return joursRestants;
    }

    public void setJoursRestants(BigDecimal joursRestants) {
        this.joursRestants = joursRestants;
    }

    public LocalDateTime getDateDerniereMaj() {
        return dateDerniereMaj;
    }

    public void setDateDerniereMaj(LocalDateTime dateDerniereMaj) {
        this.dateDerniereMaj = dateDerniereMaj;
    }
}
