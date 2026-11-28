package bi.cefore.rusi.security.repository;

import bi.cefore.rusi.organisation.entity.SessionUtilisateur;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Sessions de connexion.
 */
@Repository
public interface SessionRepository extends JpaRepository<SessionUtilisateur, Long> {

    List<SessionUtilisateur> findByUtilisateurIdAndStatutOrderByDateConnexionDesc(Long utilisateurId, String statut);
}
