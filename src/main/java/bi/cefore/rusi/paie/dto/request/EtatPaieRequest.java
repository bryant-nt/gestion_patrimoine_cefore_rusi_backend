// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour états paie.
 */
public class EtatPaieRequest {

    private Long entiteId;

    @NotNull(message = "Période paie est obligatoire")
    private Long periodePaieId;

    private Long lotPaieId;

    @NotBlank(message = "Code etat est obligatoire")
    @Size(max = 50)
    private String codeEtat;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    @NotBlank(message = "Type etat est obligatoire")
    @Pattern(regexp = "RECAPITULATIF|BRUT|NET|COTISATIONS|RETENUES|PAIEMENTS|AUTRE", message = "Valeurs autorisées : RECAPITULATIF, BRUT, NET, COTISATIONS, RETENUES, PAIEMENTS, AUTRE")
    private String typeEtat;

    private Integer nombreEmployes;

    private BigDecimal totalBrut;

    private BigDecimal totalCotisations;

    private BigDecimal totalImpots;

    private BigDecimal totalNet;

    private Long deviseId;

    @Size(max = 500)
    private String cheminFichier;

    @Pattern(regexp = "PDF|XLSX|CSV", message = "Valeurs autorisées : PDF, XLSX, CSV")
    private String formatFichier;

    private Long generePar;

    private LocalDateTime dateGeneration;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getPeriodePaieId() {
        return periodePaieId;
    }

    public void setPeriodePaieId(Long periodePaieId) {
        this.periodePaieId = periodePaieId;
    }

    public Long getLotPaieId() {
        return lotPaieId;
    }

    public void setLotPaieId(Long lotPaieId) {
        this.lotPaieId = lotPaieId;
    }

    public String getCodeEtat() {
        return codeEtat;
    }

    public void setCodeEtat(String codeEtat) {
        this.codeEtat = codeEtat;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeEtat() {
        return typeEtat;
    }

    public void setTypeEtat(String typeEtat) {
        this.typeEtat = typeEtat;
    }

    public Integer getNombreEmployes() {
        return nombreEmployes;
    }

    public void setNombreEmployes(Integer nombreEmployes) {
        this.nombreEmployes = nombreEmployes;
    }

    public BigDecimal getTotalBrut() {
        return totalBrut;
    }

    public void setTotalBrut(BigDecimal totalBrut) {
        this.totalBrut = totalBrut;
    }

    public BigDecimal getTotalCotisations() {
        return totalCotisations;
    }

    public void setTotalCotisations(BigDecimal totalCotisations) {
        this.totalCotisations = totalCotisations;
    }

    public BigDecimal getTotalImpots() {
        return totalImpots;
    }

    public void setTotalImpots(BigDecimal totalImpots) {
        this.totalImpots = totalImpots;
    }

    public BigDecimal getTotalNet() {
        return totalNet;
    }

    public void setTotalNet(BigDecimal totalNet) {
        this.totalNet = totalNet;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getCheminFichier() {
        return cheminFichier;
    }

    public void setCheminFichier(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }

    public String getFormatFichier() {
        return formatFichier;
    }

    public void setFormatFichier(String formatFichier) {
        this.formatFichier = formatFichier;
    }

    public Long getGenerePar() {
        return generePar;
    }

    public void setGenerePar(Long generePar) {
        this.generePar = generePar;
    }

    public LocalDateTime getDateGeneration() {
        return dateGeneration;
    }

    public void setDateGeneration(LocalDateTime dateGeneration) {
        this.dateGeneration = dateGeneration;
    }
}
