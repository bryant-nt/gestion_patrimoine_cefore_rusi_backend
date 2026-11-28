// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Préférences utilisateurs — table `preferences_utilisateurs`.
 */
@Entity
@Table(name = "preferences_utilisateurs")
public class PreferenceUtilisateur extends BaseEntity {

    @Column(name = "utilisateur_id", nullable = false)
    private Long utilisateurId;

    @Column(name = "exercice_budgetaire_id")
    private Long exerciceBudgetaireId;

    @Column(name = "exercice_comptable_id")
    private Long exerciceComptableId;

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "theme")
    private String theme = "clair";

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getExerciceBudgetaireId() {
        return exerciceBudgetaireId;
    }

    public void setExerciceBudgetaireId(Long exerciceBudgetaireId) {
        this.exerciceBudgetaireId = exerciceBudgetaireId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }
}
