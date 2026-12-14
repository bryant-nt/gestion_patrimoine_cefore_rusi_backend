package bi.cefore.rusi.comptabilite.service;

import java.time.LocalDate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Lance toutes les heures la clôture automatique des périodes comptables échues
 * (paramètre CLOTURE_AUTOMATIQUE_PERIODES_COMPTABLES = true).
 */
@Component
public class ClotureAutomatiquePeriodesJob {

    private static final Logger LOG = LoggerFactory.getLogger(ClotureAutomatiquePeriodesJob.class);

    private final ClotureExerciceService clotures;

    public ClotureAutomatiquePeriodesJob(ClotureExerciceService clotures) {
        this.clotures = clotures;
    }

    @Scheduled(fixedDelay = 3_600_000, initialDelay = 150_000)
    public void executer() {
        try {
            int n = clotures.cloturerPeriodesEchues(LocalDate.now());
            if (n > 0) {
                LOG.info("{} période(s) comptable(s) clôturée(s) automatiquement", n);
            }
        } catch (RuntimeException e) {
            LOG.warn("Clôture automatique des périodes comptables impossible : {}", e.getMessage());
        }
    }
}
