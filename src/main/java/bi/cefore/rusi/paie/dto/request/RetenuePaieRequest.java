// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour retenues paie.
 */
public class RetenuePaieRequest {

    private Long entiteId;

    @NotNull(message = "Bulletin paie est obligatoire")
    private Long bulletinPaieId;

    @NotNull(message = "Rubrique est obligatoire")
    private Long rubriqueId;

    private Long avanceSalaireId;

    private Long remboursementPretId;

    @NotBlank(message = "Type retenue est obligatoire")
    @Pattern(regexp = "FISCALE|SOCIALE|AVANCE|PRET|AUTRE", message = "Valeurs autorisées : FISCALE, SOCIALE, AVANCE, PRET, AUTRE")
    private String typeRetenue;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    @NotNull(message = "Montant est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montant;

    private Long deviseId;

    @Pattern(regexp = "CALCULEE|VALIDEE|ANNULEE", message = "Valeurs autorisées : CALCULEE, VALIDEE, ANNULEE")
    private String statut;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getBulletinPaieId() {
        return bulletinPaieId;
    }

    public void setBulletinPaieId(Long bulletinPaieId) {
        this.bulletinPaieId = bulletinPaieId;
    }

    public Long getRubriqueId() {
        return rubriqueId;
    }

    public void setRubriqueId(Long rubriqueId) {
        this.rubriqueId = rubriqueId;
    }

    public Long getAvanceSalaireId() {
        return avanceSalaireId;
    }

    public void setAvanceSalaireId(Long avanceSalaireId) {
        this.avanceSalaireId = avanceSalaireId;
    }

    public Long getRemboursementPretId() {
        return remboursementPretId;
    }

    public void setRemboursementPretId(Long remboursementPretId) {
        this.remboursementPretId = remboursementPretId;
    }

    public String getTypeRetenue() {
        return typeRetenue;
    }

    public void setTypeRetenue(String typeRetenue) {
        this.typeRetenue = typeRetenue;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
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

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
