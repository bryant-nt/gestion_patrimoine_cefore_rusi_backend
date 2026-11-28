// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Retenues paie — table `retenues_paie`.
 */
@Entity
@Table(name = "retenues_paie")
public class RetenuePaie extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "bulletin_paie_id", nullable = false)
    private Long bulletinPaieId;

    @Column(name = "rubrique_id", nullable = false)
    private Long rubriqueId;

    @Column(name = "avance_salaire_id")
    private Long avanceSalaireId;

    @Column(name = "remboursement_pret_id")
    private Long remboursementPretId;

    @Column(name = "type_retenue", nullable = false)
    private String typeRetenue;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "statut", nullable = false)
    private String statut = "CALCULEE";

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
