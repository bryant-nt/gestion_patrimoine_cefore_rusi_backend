package bi.cefore.rusi.security.repository;

import bi.cefore.rusi.organisation.entity.JetonRafraichissement;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Jetons de rafraîchissement (seule l'empreinte SHA-256 est stockée).
 */
@Repository
public interface JetonRepository extends JpaRepository<JetonRafraichissement, Long> {

    Optional<JetonRafraichissement> findFirstByJetonHash(String jetonHash);

    List<JetonRafraichissement> findBySessionUtilisateurIdAndDateRevocationIsNull(Long sessionId);
}
