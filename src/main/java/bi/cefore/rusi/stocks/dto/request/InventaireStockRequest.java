// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour inventaires stock.
 */
public class InventaireStockRequest {

    private Long entiteId;

    @NotNull(message = "Entrepot est obligatoire")
    private Long entrepotId;

    @Size(max = 50)
    private String numeroInventaire;

    private LocalDateTime dateDebut;

    private LocalDateTime dateFin;

    @NotBlank(message = "Type inventaire est obligatoire")
    @Size(max = 50)
    private String typeInventaire;

    private LocalDateTime dateReferenceStock;

    @NotNull(message = "Responsable est obligatoire")
    private Long responsableId;

    private Long controleurId;

    @Size(max = 30)
    private String statut;

    private BigDecimal totalEcartsPositifs;

    private BigDecimal totalEcartsNegatifs;

    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getEntrepotId() {
        return entrepotId;
    }

    public void setEntrepotId(Long entrepotId) {
        this.entrepotId = entrepotId;
    }

    public String getNumeroInventaire() {
        return numeroInventaire;
    }

    public void setNumeroInventaire(String numeroInventaire) {
        this.numeroInventaire = numeroInventaire;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }

    public String getTypeInventaire() {
        return typeInventaire;
    }

    public void setTypeInventaire(String typeInventaire) {
        this.typeInventaire = typeInventaire;
    }

    public LocalDateTime getDateReferenceStock() {
        return dateReferenceStock;
    }

    public void setDateReferenceStock(LocalDateTime dateReferenceStock) {
        this.dateReferenceStock = dateReferenceStock;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public Long getControleurId() {
        return controleurId;
    }

    public void setControleurId(Long controleurId) {
        this.controleurId = controleurId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public BigDecimal getTotalEcartsPositifs() {
        return totalEcartsPositifs;
    }

    public void setTotalEcartsPositifs(BigDecimal totalEcartsPositifs) {
        this.totalEcartsPositifs = totalEcartsPositifs;
    }

    public BigDecimal getTotalEcartsNegatifs() {
        return totalEcartsNegatifs;
    }

    public void setTotalEcartsNegatifs(BigDecimal totalEcartsNegatifs) {
        this.totalEcartsNegatifs = totalEcartsNegatifs;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
