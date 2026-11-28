// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour répartitions coûts.
 */
public class RepartitionCoutRequest {

    private Long entiteId;

    private Long exerciceComptableId;

    @Size(max = 50)
    private String numeroRepartition;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    @NotNull(message = "Date repartition est obligatoire")
    private LocalDate dateRepartition;

    @NotBlank(message = "Type cout est obligatoire")
    @Size(max = 50)
    private String typeCout;

    @NotNull(message = "Montant total est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTotal;

    private Long deviseId;

    @NotBlank(message = "Methode repartition est obligatoire")
    @Size(max = 50)
    private String methodeRepartition;

    @Size(max = 100)
    private String baseRepartition;

    @Size(max = 30)
    private String statut;

    private Long pieceComptableId;

    private Long creePar;

    private Long validePar;

    private LocalDateTime dateValidation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public String getNumeroRepartition() {
        return numeroRepartition;
    }

    public void setNumeroRepartition(String numeroRepartition) {
        this.numeroRepartition = numeroRepartition;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public LocalDate getDateRepartition() {
        return dateRepartition;
    }

    public void setDateRepartition(LocalDate dateRepartition) {
        this.dateRepartition = dateRepartition;
    }

    public String getTypeCout() {
        return typeCout;
    }

    public void setTypeCout(String typeCout) {
        this.typeCout = typeCout;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getMethodeRepartition() {
        return methodeRepartition;
    }

    public void setMethodeRepartition(String methodeRepartition) {
        this.methodeRepartition = methodeRepartition;
    }

    public String getBaseRepartition() {
        return baseRepartition;
    }

    public void setBaseRepartition(String baseRepartition) {
        this.baseRepartition = baseRepartition;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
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
