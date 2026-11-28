// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Inventaires stock — table `inventaires_stock`.
 */
@Entity
@Table(name = "inventaires_stock")
public class InventaireStock extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "entrepot_id", nullable = false)
    private Long entrepotId;

    @Column(name = "numero_inventaire", nullable = false)
    private String numeroInventaire;

    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;

    @Column(name = "date_fin")
    private LocalDateTime dateFin;

    @Column(name = "type_inventaire", nullable = false)
    private String typeInventaire;

    @Column(name = "date_reference_stock", nullable = false)
    private LocalDateTime dateReferenceStock;

    @Column(name = "responsable_id", nullable = false)
    private Long responsableId;

    @Column(name = "controleur_id")
    private Long controleurId;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "total_ecarts_positifs", nullable = false)
    private BigDecimal totalEcartsPositifs = BigDecimal.ZERO;

    @Column(name = "total_ecarts_negatifs", nullable = false)
    private BigDecimal totalEcartsNegatifs = BigDecimal.ZERO;

    @Column(name = "observation")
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
