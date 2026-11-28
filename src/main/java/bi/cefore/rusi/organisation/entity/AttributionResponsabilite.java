// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Attributions responsabilités — table `attributions_responsabilites`.
 */
@Entity
@Table(name = "attributions_responsabilites")
public class AttributionResponsabilite extends BaseEntity {

    @Column(name = "responsabilite_id", nullable = false)
    private Long responsabiliteId;

    @Column(name = "utilisateur_id", nullable = false)
    private Long utilisateurId;

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "attribue_par")
    private Long attribuePar;

    @Column(name = "statut")
    private String statut = "ACTIVE";

    public Long getResponsabiliteId() {
        return responsabiliteId;
    }

    public void setResponsabiliteId(Long responsabiliteId) {
        this.responsabiliteId = responsabiliteId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public Long getAttribuePar() {
        return attribuePar;
    }

    public void setAttribuePar(Long attribuePar) {
        this.attribuePar = attribuePar;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
