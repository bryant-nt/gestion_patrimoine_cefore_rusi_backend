// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour historique rémunérations.
 */
public class HistoriqueRemunerationRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    private Long contratId;

    private BigDecimal ancienSalaireBase;

    @NotNull(message = "Nouveau salaire base est obligatoire")
    private BigDecimal nouveauSalaireBase;

    private Long deviseId;

    @NotNull(message = "Date effet est obligatoire")
    private LocalDate dateEffet;

    private String motif;

    @Size(max = 100)
    private String referenceDecision;

    private Long modifiePar;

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

    public Long getContratId() {
        return contratId;
    }

    public void setContratId(Long contratId) {
        this.contratId = contratId;
    }

    public BigDecimal getAncienSalaireBase() {
        return ancienSalaireBase;
    }

    public void setAncienSalaireBase(BigDecimal ancienSalaireBase) {
        this.ancienSalaireBase = ancienSalaireBase;
    }

    public BigDecimal getNouveauSalaireBase() {
        return nouveauSalaireBase;
    }

    public void setNouveauSalaireBase(BigDecimal nouveauSalaireBase) {
        this.nouveauSalaireBase = nouveauSalaireBase;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDateEffet() {
        return dateEffet;
    }

    public void setDateEffet(LocalDate dateEffet) {
        this.dateEffet = dateEffet;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getReferenceDecision() {
        return referenceDecision;
    }

    public void setReferenceDecision(String referenceDecision) {
        this.referenceDecision = referenceDecision;
    }

    public Long getModifiePar() {
        return modifiePar;
    }

    public void setModifiePar(Long modifiePar) {
        this.modifiePar = modifiePar;
    }
}
