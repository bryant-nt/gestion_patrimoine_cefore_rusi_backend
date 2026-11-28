// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour pointages.
 */
public class PointageRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @NotNull(message = "Date pointage est obligatoire")
    private LocalDate datePointage;

    private LocalDateTime heureEntree;

    private LocalDateTime heureSortie;

    @NotBlank(message = "Source pointage est obligatoire")
    @Pattern(regexp = "MANUEL|BADGE|BIOMETRIQUE|APPLICATION", message = "Valeurs autorisées : MANUEL, BADGE, BIOMETRIQUE, APPLICATION")
    private String sourcePointage;

    @Size(max = 100)
    private String appareilReference;

    private Integer retardMinutes;

    private BigDecimal heuresEffectuees;

    @Pattern(regexp = "NORMAL|RETARD|ABSENT|INCOMPLET|A_VERIFIER", message = "Valeurs autorisées : NORMAL, RETARD, ABSENT, INCOMPLET, A_VERIFIER")
    private String statut;

    private String commentaire;

    private Long validePar;

    private LocalDateTime dateValidation;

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

    public LocalDate getDatePointage() {
        return datePointage;
    }

    public void setDatePointage(LocalDate datePointage) {
        this.datePointage = datePointage;
    }

    public LocalDateTime getHeureEntree() {
        return heureEntree;
    }

    public void setHeureEntree(LocalDateTime heureEntree) {
        this.heureEntree = heureEntree;
    }

    public LocalDateTime getHeureSortie() {
        return heureSortie;
    }

    public void setHeureSortie(LocalDateTime heureSortie) {
        this.heureSortie = heureSortie;
    }

    public String getSourcePointage() {
        return sourcePointage;
    }

    public void setSourcePointage(String sourcePointage) {
        this.sourcePointage = sourcePointage;
    }

    public String getAppareilReference() {
        return appareilReference;
    }

    public void setAppareilReference(String appareilReference) {
        this.appareilReference = appareilReference;
    }

    public Integer getRetardMinutes() {
        return retardMinutes;
    }

    public void setRetardMinutes(Integer retardMinutes) {
        this.retardMinutes = retardMinutes;
    }

    public BigDecimal getHeuresEffectuees() {
        return heuresEffectuees;
    }

    public void setHeuresEffectuees(BigDecimal heuresEffectuees) {
        this.heuresEffectuees = heuresEffectuees;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }
}
