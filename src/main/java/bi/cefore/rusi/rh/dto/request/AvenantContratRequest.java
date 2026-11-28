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
 * Données reçues du frontend pour avenants contrats.
 */
public class AvenantContratRequest {

    private Long entiteId;

    @NotNull(message = "Contrat est obligatoire")
    private Long contratId;

    @Size(max = 50)
    private String numeroAvenant;

    private LocalDate dateSignature;

    @NotNull(message = "Date effet est obligatoire")
    private LocalDate dateEffet;

    @Size(max = 150)
    private String nouvelIntitulePoste;

    private BigDecimal nouveauSalaireBase;

    private LocalDate nouvelleDateFin;

    @NotBlank(message = "Motif est obligatoire")
    private String motif;

    @Size(max = 500)
    private String documentAvenant;

    @Pattern(regexp = "BROUILLON|APPROUVE|REJETE", message = "Valeurs autorisées : BROUILLON, APPROUVE, REJETE")
    private String statut;

    private Long approuvePar;

    private LocalDateTime dateApprobation;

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
}
