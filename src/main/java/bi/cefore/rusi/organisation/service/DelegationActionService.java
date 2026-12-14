package bi.cefore.rusi.organisation.service;

import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Cycle de vie des délégations : EN_ATTENTE → ACTIVE (approbation) → EXPIREE (date de fin passée),
 * ou ANNULEE à tout moment avant expiration.
 */
@Service
public class DelegationActionService {

    private final JdbcTemplate jdbc;

    public DelegationActionService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public void approuver(Long id) {
        Map<String, Object> d = charger(id);
        if (!"EN_ATTENTE".equals(d.get("statut"))) {
            throw new BusinessException("DELEGATION", "Seule une délégation en attente peut être approuvée.");
        }
        Long moi = SecurityUtils.utilisateurIdCourant();
        if (Objects.equals(moi, ((Number) d.get("delegataire_id")).longValue())) {
            throw new BusinessException("DELEGATION", "Le délégataire ne peut pas approuver sa propre délégation.");
        }
        int n = jdbc.update("UPDATE delegations SET statut = IF(date_fin < NOW(), 'EXPIREE', 'ACTIVE'), approuve_par = ?, updated_at = NOW() WHERE id = ?", moi, id);
        if (n == 0) {
            throw new BusinessException("DELEGATION", "Délégation introuvable.");
        }
    }

    @Transactional
    public void annuler(Long id) {
        Map<String, Object> d = charger(id);
        String s = (String) d.get("statut");
        if (!"EN_ATTENTE".equals(s) && !"ACTIVE".equals(s)) {
            throw new BusinessException("DELEGATION", "Cette délégation est déjà " + s.toLowerCase() + ".");
        }
        jdbc.update("UPDATE delegations SET statut = 'ANNULEE', updated_at = NOW() WHERE id = ?", id);
    }

    /** Passe en EXPIREE les délégations actives dont la date de fin est dépassée (toutes les 15 minutes). */
    @Scheduled(fixedDelay = 900_000, initialDelay = 60_000)
    @Transactional
    public void expirer() {
        jdbc.update("UPDATE delegations SET statut = 'EXPIREE', updated_at = NOW() WHERE statut = 'ACTIVE' AND date_fin < NOW() AND deleted_at IS NULL");
    }

    private Map<String, Object> charger(Long id) {
        List<Map<String, Object>> l = jdbc.queryForList("SELECT statut, delegataire_id FROM delegations WHERE id = ? AND deleted_at IS NULL", id);
        if (l.isEmpty()) {
            throw new BusinessException("DELEGATION", "Délégation introuvable.");
        }
        return l.get(0);
    }
}
