// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Utilisateur périmètres — table `utilisateur_perimetres`.
 */
@Entity
@Table(name = "utilisateur_perimetres")
public class UtilisateurPerimetre extends BaseEntity {

    @Column(name = "utilisateur_id", nullable = false)
    private Long utilisateurId;

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "projet_id")
    private Long projetId;

    @Column(name = "exercice_comptable_id")
    private Long exerciceComptableId;

    @Column(name = "exercice_budgetaire_id")
    private Long exerciceBudgetaireId;

    @Column(name = "type_perimetre", nullable = false)
    private String typePerimetre;

    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;

    @Column(name = "date_fin")
    private LocalDateTime dateFin;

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

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getExerciceBudgetaireId() {
        return exerciceBudgetaireId;
    }

    public void setExerciceBudgetaireId(Long exerciceBudgetaireId) {
        this.exerciceBudgetaireId = exerciceBudgetaireId;
    }

    public String getTypePerimetre() {
        return typePerimetre;
    }

    public void setTypePerimetre(String typePerimetre) {
        this.typePerimetre = typePerimetre;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }
}
