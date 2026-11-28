// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour calculs paie.
 */
public class CalculPaieRequest {

    private Long entiteId;

    @NotNull(message = "Lot paie est obligatoire")
    private Long lotPaieId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    private Long bulletinPaieId;

    private Integer versionCalcul;

    private LocalDateTime dateCalcul;

    private String donneesEntree;

    private String detailsCalcul;

    private BigDecimal totalGains;

    private BigDecimal totalRetenues;

    private BigDecimal netCalcule;

    @NotBlank(message = "Résultat est obligatoire")
    @Pattern(regexp = "REUSSI|ERREUR|AVERTISSEMENT", message = "Valeurs autorisées : REUSSI, ERREUR, AVERTISSEMENT")
    private String resultat;

    private String messageErreur;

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
