// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * États paie — table `etats_paie`.
 */
@Entity
@Table(name = "etats_paie")
public class EtatPaie extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "periode_paie_id", nullable = false)
    private Long periodePaieId;

    @Column(name = "lot_paie_id")
    private Long lotPaieId;

    @Column(name = "code_etat", nullable = false)
    private String codeEtat;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_etat", nullable = false)
    private String typeEtat;

    @Column(name = "nombre_employes", nullable = false)
    private Integer nombreEmployes = Integer.valueOf(0);

    @Column(name = "total_brut", nullable = false)
    private BigDecimal totalBrut = BigDecimal.ZERO;

    @Column(name = "total_cotisations", nullable = false)
    private BigDecimal totalCotisations = BigDecimal.ZERO;

    @Column(name = "total_impots", nullable = false)
    private BigDecimal totalImpots = BigDecimal.ZERO;

    @Column(name = "total_net", nullable = false)
    private BigDecimal totalNet = BigDecimal.ZERO;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "chemin_fichier")
    private String cheminFichier;

    @Column(name = "format_fichier")
    private String formatFichier;

    @Column(name = "genere_par")
    private Long generePar;

    @Column(name = "date_generation", nullable = false)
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
