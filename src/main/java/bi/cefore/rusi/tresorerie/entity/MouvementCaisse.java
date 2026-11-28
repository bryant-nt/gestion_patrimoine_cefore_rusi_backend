// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Mouvements caisse — table `mouvements_caisse`.
 */
@Entity
@Table(name = "mouvements_caisse")
public class MouvementCaisse extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "caisse_id")
    private Long caisseId;

    @Column(name = "paiement_id")
    private Long paiementId;

    @Column(name = "ouverture_caisse_id")
    private Long ouvertureCaisseId;

    @Column(name = "numero_mouvement", nullable = false)
    private String numeroMouvement;

    @Column(name = "date_mouvement", nullable = false)
    private LocalDateTime dateMouvement;

    @Column(name = "type_mouvement", nullable = false)
    private String typeMouvement;

    @Column(name = "sens", nullable = false)
    private String sens;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "solde_avant")
    private BigDecimal soldeAvant;

    @Column(name = "solde_apres")
    private BigDecimal soldeApres;

    @Column(name = "reference")
    private String reference;

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "effectue_par")
    private Long effectuePar;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCaisseId() {
        return caisseId;
    }

    public void setCaisseId(Long caisseId) {
        this.caisseId = caisseId;
    }

    public Long getPaiementId() {
        return paiementId;
    }

    public void setPaiementId(Long paiementId) {
        this.paiementId = paiementId;
    }

    public Long getOuvertureCaisseId() {
        return ouvertureCaisseId;
    }

    public void setOuvertureCaisseId(Long ouvertureCaisseId) {
        this.ouvertureCaisseId = ouvertureCaisseId;
    }

    public String getNumeroMouvement() {
        return numeroMouvement;
    }

    public void setNumeroMouvement(String numeroMouvement) {
        this.numeroMouvement = numeroMouvement;
    }

    public LocalDateTime getDateMouvement() {
        return dateMouvement;
    }

    public void setDateMouvement(LocalDateTime dateMouvement) {
        this.dateMouvement = dateMouvement;
    }

    public String getTypeMouvement() {
        return typeMouvement;
    }

    public void setTypeMouvement(String typeMouvement) {
        this.typeMouvement = typeMouvement;
    }

    public String getSens() {
        return sens;
    }

    public void setSens(String sens) {
        this.sens = sens;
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

    public BigDecimal getSoldeAvant() {
        return soldeAvant;
    }

    public void setSoldeAvant(BigDecimal soldeAvant) {
        this.soldeAvant = soldeAvant;
    }

    public BigDecimal getSoldeApres() {
        return soldeApres;
    }

    public void setSoldeApres(BigDecimal soldeApres) {
        this.soldeApres = soldeApres;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public Long getEffectuePar() {
        return effectuePar;
    }

    public void setEffectuePar(Long effectuePar) {
        this.effectuePar = effectuePar;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
