// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour avenants contrats.
 */
public class AvenantContratResponse {

    private Long id;
    private Long entiteId;
    private Long contratId;
    private String numeroAvenant;
    private LocalDate dateSignature;
    private LocalDate dateEffet;
    private String nouvelIntitulePoste;
    private BigDecimal nouveauSalaireBase;
    private LocalDate nouvelleDateFin;
    private String motif;
    private String documentAvenant;
    private String statut;
    private Long approuvePar;
    private LocalDateTime dateApprobation;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Long version;
    private LocalDateTime deletedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getContratId() {
        return contratId;
    }

    public void setContratId(Long contratId) {
        this.contratId = contratId;
    }

    public String getNumeroAvenant() {
        return numeroAvenant;
    }

    public void setNumeroAvenant(String numeroAvenant) {
        this.numeroAvenant = numeroAvenant;
    }

    public LocalDate getDateSignature() {
        return dateSignature;
    }

    public void setDateSignature(LocalDate dateSignature) {
        this.dateSignature = dateSignature;
    }

    public LocalDate getDateEffet() {
        return dateEffet;
    }

    public void setDateEffet(LocalDate dateEffet) {
        this.dateEffet = dateEffet;
    }

    public String getNouvelIntitulePoste() {
        return nouvelIntitulePoste;
    }

    public void setNouvelIntitulePoste(String nouvelIntitulePoste) {
        this.nouvelIntitulePoste = nouvelIntitulePoste;
    }

    public BigDecimal getNouveauSalaireBase() {
        return nouveauSalaireBase;
    }

    public void setNouveauSalaireBase(BigDecimal nouveauSalaireBase) {
        this.nouveauSalaireBase = nouveauSalaireBase;
    }

    public LocalDate getNouvelleDateFin() {
        return nouvelleDateFin;
    }

    public void setNouvelleDateFin(LocalDate nouvelleDateFin) {
        this.nouvelleDateFin = nouvelleDateFin;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getDocumentAvenant() {
        return documentAvenant;
    }

    public void setDocumentAvenant(String documentAvenant) {
        this.documentAvenant = documentAvenant;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getApprouvePar() {
        return approuvePar;
    }

    public void setApprouvePar(Long approuvePar) {
        this.approuvePar = approuvePar;
    }

    public LocalDateTime getDateApprobation() {
        return dateApprobation;
    }

    public void setDateApprobation(LocalDateTime dateApprobation) {
        this.dateApprobation = dateApprobation;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }
}
