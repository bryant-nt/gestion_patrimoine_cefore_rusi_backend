// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour sanctions personnel.
 */
public class SanctionPersonnelRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @NotBlank(message = "Reference sanction est obligatoire")
    @Size(max = 100)
    private String referenceSanction;

    @NotBlank(message = "Type sanction est obligatoire")
    @Pattern(regexp = "AVERTISSEMENT|BLAME|SUSPENSION|AUTRE", message = "Valeurs autorisées : AVERTISSEMENT, BLAME, SUSPENSION, AUTRE")
    private String typeSanction;

    private LocalDate dateFaits;

    @NotNull(message = "Date sanction est obligatoire")
    private LocalDate dateSanction;

    @NotBlank(message = "Motif est obligatoire")
    private String motif;

    private Integer dureeJours;

    private LocalDate dateDebutEffet;

    private LocalDate dateFinEffet;

    @Size(max = 150)
    private String autoriteDecision;

    @Size(max = 500)
    private String documentDecision;

    @Pattern(regexp = "PROPOSEE|APPROUVEE|ANNULEE|EXECUTEE", message = "Valeurs autorisées : PROPOSEE, APPROUVEE, ANNULEE, EXECUTEE")
    private String statut;

    private Long enregistrePar;

    private Long approuvePar;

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

    public String getReferenceSanction() {
        return referenceSanction;
    }

    public void setReferenceSanction(String referenceSanction) {
        this.referenceSanction = referenceSanction;
    }

    public String getTypeSanction() {
        return typeSanction;
    }

    public void setTypeSanction(String typeSanction) {
        this.typeSanction = typeSanction;
    }

    public LocalDate getDateFaits() {
        return dateFaits;
    }

    public void setDateFaits(LocalDate dateFaits) {
        this.dateFaits = dateFaits;
    }

    public LocalDate getDateSanction() {
        return dateSanction;
    }

    public void setDateSanction(LocalDate dateSanction) {
        this.dateSanction = dateSanction;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Integer getDureeJours() {
        return dureeJours;
    }

    public void setDureeJours(Integer dureeJours) {
        this.dureeJours = dureeJours;
    }

    public LocalDate getDateDebutEffet() {
        return dateDebutEffet;
    }

    public void setDateDebutEffet(LocalDate dateDebutEffet) {
        this.dateDebutEffet = dateDebutEffet;
    }

    public LocalDate getDateFinEffet() {
        return dateFinEffet;
    }

    public void setDateFinEffet(LocalDate dateFinEffet) {
        this.dateFinEffet = dateFinEffet;
    }

    public String getAutoriteDecision() {
        return autoriteDecision;
    }

    public void setAutoriteDecision(String autoriteDecision) {
        this.autoriteDecision = autoriteDecision;
    }

    public String getDocumentDecision() {
        return documentDecision;
    }

    public void setDocumentDecision(String documentDecision) {
        this.documentDecision = documentDecision;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getEnregistrePar() {
        return enregistrePar;
    }

    public void setEnregistrePar(Long enregistrePar) {
        this.enregistrePar = enregistrePar;
    }

    public Long getApprouvePar() {
        return approuvePar;
    }

    public void setApprouvePar(Long approuvePar) {
        this.approuvePar = approuvePar;
    }
}
