package bi.cefore.rusi.exercice.service;

import bi.cefore.rusi.shared.exception.BusinessException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Génère les périodes trimestrielles d'un exercice budgétaire (ex. 01/07/2026 → 30/06/2027 :
 * T1 juillet-septembre, T2 octobre-décembre, T3 janvier-mars, T4 avril-juin).
 * Les périodes existantes de l'exercice sont remplacées.
 */
@Service
public class PeriodeBudgetaireGenerationService {

    private final JdbcTemplate jdbc;

    public PeriodeBudgetaireGenerationService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public int genererTrimestres(Long exerciceBudgetaireId) {
        List<Map<String, Object>> ex = jdbc.queryForList(
                "SELECT date_debut, date_fin, statut FROM exercices_budgetaires WHERE id = ? AND deleted_at IS NULL", exerciceBudgetaireId);
        if (ex.isEmpty()) {
            throw new BusinessException("EXERCICE", "Exercice budgétaire introuvable.");
        }
        LocalDate debut = ((Date) ex.get(0).get("date_debut")).toLocalDate();
        LocalDate fin = ((Date) ex.get(0).get("date_fin")).toLocalDate();
        if (!fin.isAfter(debut)) {
            throw new BusinessException("EXERCICE", "Les dates de l'exercice sont incohérentes.");
        }
        String annees = debut.getYear() == fin.getYear() ? String.valueOf(debut.getYear()) : debut.getYear() + "-" + fin.getYear();

        jdbc.update("DELETE FROM periodes_budgetaires WHERE exercice_budgetaire_id = ?", exerciceBudgetaireId);
        int n = 0;
        LocalDate d = debut;
        while (!d.isAfter(fin)) {
            n++;
            LocalDate f = d.plusMonths(3).minusDays(1);
            if (f.isAfter(fin)) {
                f = fin;
            }
            jdbc.update("INSERT INTO periodes_budgetaires (exercice_budgetaire_id, numero, libelle, date_debut, date_fin, statut, created_at) "
                    + "VALUES (?, ?, ?, ?, ?, 'OUVERTE', NOW())", exerciceBudgetaireId, n, "T" + n + " " + annees, d, f);
            d = f.plusDays(1);
        }
        return n;
    }
}
