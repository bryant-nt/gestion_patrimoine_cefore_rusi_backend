// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour coûts production.
 */
public class CoutProductionRequest {

    private Long entiteId;

    @NotNull(message = "Ordre production est obligatoire")
    private Long ordreProductionId;

    @NotBlank(message = "Catégorie cout est obligatoire")
    @Size(max = 100)
    private String categorieCout;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 255)
    private String libelle;

    @NotNull(message = "Date cout est obligatoire")
    private LocalDate dateCout;

    private BigDecimal quantite;

    @NotNull(message = "Cout unitaire est obligatoire")
    private BigDecimal coutUnitaire;

    @NotNull(message = "Montant est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montant;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private Long compteComptableId;

    private Long pieceComptableId;

    @Size(max = 100)
    private String referenceExterne;

    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getOrdreProductionId() {
        return ordreProductionId;
    }

    public void setOrdreProductionId(Long ordreProductionId) {
        this.ordreProductionId = ordreProductionId;
    }

    public String getCategorieCout() {
        return categorieCout;
    }

    public void setCategorieCout(String categorieCout) {
        this.categorieCout = categorieCout;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public LocalDate getDateCout() {
        return dateCout;
    }

    public void setDateCout(LocalDate dateCout) {
        this.dateCout = dateCout;
    }

    public BigDecimal getQuantite() {
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getCoutUnitaire() {
        return coutUnitaire;
    }

    public void setCoutUnitaire(BigDecimal coutUnitaire) {
        this.coutUnitaire = coutUnitaire;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public String getReferenceExterne() {
        return referenceExterne;
    }

    public void setReferenceExterne(String referenceExterne) {
        this.referenceExterne = referenceExterne;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
