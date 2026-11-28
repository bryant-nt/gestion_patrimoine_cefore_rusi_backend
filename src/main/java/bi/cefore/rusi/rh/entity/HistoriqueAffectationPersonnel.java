// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Historique affectations personnel — table `historique_affectations_personnel`.
 */
@Entity
@Table(name = "historique_affectations_personnel")
public class HistoriqueAffectationPersonnel extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "affectation_id", nullable = false)
    private Long affectationId;

    @Column(name = "ancien_service_id")
    private Long ancienServiceId;

    @Column(name = "nouveau_service_id")
    private Long nouveauServiceId;

    @Column(name = "ancien_poste_id")
    private Long ancienPosteId;

    @Column(name = "nouveau_poste_id")
    private Long nouveauPosteId;

    @Column(name = "date_changement", nullable = false)
    private LocalDateTime dateChangement;

    @Column(name = "motif")
    private String motif;

    @Column(name = "modifie_par")
    private Long modifiePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getAffectationId() {
        return affectationId;
    }

    public void setAffectationId(Long affectationId) {
        this.affectationId = affectationId;
    }

    public Long getAncienServiceId() {
        return ancienServiceId;
    }

    public void setAncienServiceId(Long ancienServiceId) {
        this.ancienServiceId = ancienServiceId;
    }

    public Long getNouveauServiceId() {
        return nouveauServiceId;
    }

    public void setNouveauServiceId(Long nouveauServiceId) {
        this.nouveauServiceId = nouveauServiceId;
    }

    public Long getAncienPosteId() {
        return ancienPosteId;
    }

    public void setAncienPosteId(Long ancienPosteId) {
        this.ancienPosteId = ancienPosteId;
    }

    public Long getNouveauPosteId() {
        return nouveauPosteId;
    }

    public void setNouveauPosteId(Long nouveauPosteId) {
        this.nouveauPosteId = nouveauPosteId;
    }

    public LocalDateTime getDateChangement() {
        return dateChangement;
    }

    public void setDateChangement(LocalDateTime dateChangement) {
        this.dateChangement = dateChangement;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Long getModifiePar() {
        return modifiePar;
    }

    public void setModifiePar(Long modifiePar) {
        this.modifiePar = modifiePar;
    }
}
