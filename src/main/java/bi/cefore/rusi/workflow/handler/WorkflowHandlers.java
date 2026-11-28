package bi.cefore.rusi.workflow.handler;

import bi.cefore.rusi.achats.service.AchatOperationService;
import bi.cefore.rusi.budget.service.ChaineDepenseService;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService;
import bi.cefore.rusi.paie.service.MoteurPaieService;
import bi.cefore.rusi.rh.service.RhOperationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Raccordement des circuits de validation aux opérations métier de chaque module.
 */
@Configuration
public class WorkflowHandlers {

    private static WorkflowObjetHandler handler(String table, java.util.function.Consumer<Long> ok, java.util.function.BiConsumer<Long, String> ko) {
        return new WorkflowObjetHandler() {
            @Override
            public String table() {
                return table;
            }

            @Override
            public void approuver(Long id) {
                ok.accept(id);
            }

            @Override
            public void rejeter(Long id, String motif) {
                ko.accept(id, motif);
            }
        };
    }

    @Bean
    public WorkflowObjetHandler workflowPieces(ComptabilisationService s) {
        return handler("pieces_comptables", s::approuver, s::rejeter);
    }

    @Bean
    public WorkflowObjetHandler workflowEngagements(ChaineDepenseService s) {
        return handler("engagements_budgetaires", s::validerEngagement, s::annulerEngagement);
    }

    @Bean
    public WorkflowObjetHandler workflowConges(RhOperationService s) {
        return handler("demandes_conges", s::approuverConge, s::rejeterConge);
    }

    @Bean
    public WorkflowObjetHandler workflowAchats(AchatOperationService s) {
        return handler("demandes_achat", s::approuverDemande, s::rejeterDemande);
    }

    @Bean
    public WorkflowObjetHandler workflowPaie(MoteurPaieService s, JdbcTemplate jdbc) {
        return handler("lots_paie", s::validerLot,
                (id, motif) -> jdbc.update("UPDATE lots_paie SET statut = 'BROUILLON', updated_at = NOW() WHERE id = ?", id));
    }
}
