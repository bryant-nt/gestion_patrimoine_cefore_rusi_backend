// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Calculs paie — table `calculs_paie`.
 */
@Entity
@Table(name = "calculs_paie")
public class CalculPaie extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "lot_paie_id", nullable = false)
    private Long lotPaieId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "bulletin_paie_id")
    private Long bulletinPaieId;

    @Column(name = "version_calcul", nullable = false)
    private Integer versionCalcul = Integer.valueOf(1);

    @Column(name = "date_calcul", nullable = false)
    private LocalDateTime dateCalcul;

    @Column(name = "donnees_entree", columnDefinition = "json")
    private String donneesEntree;

    @Column(name = "details_calcul", columnDefinition = "json")
    private String detailsCalcul;

    @Column(name = "total_gains", nullable = false)
    private BigDecimal totalGains = BigDecimal.ZERO;

    @Column(name = "total_retenues", nullable = false)
    private BigDecimal totalRetenues = BigDecimal.ZERO;

    @Column(name = "net_calcule", nullable = false)
    private BigDecimal netCalcule = BigDecimal.ZERO;

    @Column(name = "resultat", nullable = false)
    private String resultat;

    @Column(name = "message_erreur")
    private String messageErreur;

    @Column(name = "calcule_par")
    private Long calculePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getLotPaieId() {
        return lotPaieId;
    }

    public void setLotPaieId(Long lotPaieId) {
        this.lotPaieId = lotPaieId;
    }

    public Long getEmployeId() {
        return employeId;
    }

    public void setEmployeId(Long employeId) {
        this.employeId = employeId;
    }

    public Long getBulletinPaieId() {
        return bulletinPaieId;
    }

    public void setBulletinPaieId(Long bulletinPaieId) {
        this.bulletinPaieId = bulletinPaieId;
    }

    public Integer getVersionCalcul() {
        return versionCalcul;
    }

    public void setVersionCalcul(Integer versionCalcul) {
        this.versionCalcul = versionCalcul;
    }

    public LocalDateTime getDateCalcul() {
        return dateCalcul;
    }

    public void setDateCalcul(LocalDateTime dateCalcul) {
        this.dateCalcul = dateCalcul;
    }

    public String getDonneesEntree() {
        return donneesEntree;
    }

    public void setDonneesEntree(String donneesEntree) {
        this.donneesEntree = donneesEntree;
    }

    public String getDetailsCalcul() {
        return detailsCalcul;
    }

    public void setDetailsCalcul(String detailsCalcul) {
        this.detailsCalcul = detailsCalcul;
    }

    public BigDecimal getTotalGains() {
        return totalGains;
    }

    public void setTotalGains(BigDecimal totalGains) {
        this.totalGains = totalGains;
    }

    public BigDecimal getTotalRetenues() {
        return totalRetenues;
    }

    public void setTotalRetenues(BigDecimal totalRetenues) {
        this.totalRetenues = totalRetenues;
    }

    public BigDecimal getNetCalcule() {
        return netCalcule;
    }

    public void setNetCalcule(BigDecimal netCalcule) {
        this.netCalcule = netCalcule;
    }

    public String getResultat() {
        return resultat;
    }

    public void setResultat(String resultat) {
        this.resultat = resultat;
    }

    public String getMessageErreur() {
        return messageErreur;
    }

    public void setMessageErreur(String messageErreur) {
        this.messageErreur = messageErreur;
    }

    public Long getCalculePar() {
        return calculePar;
    }

    public void setCalculePar(Long calculePar) {
        this.calculePar = calculePar;
    }
}
