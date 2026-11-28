package bi.cefore.rusi.security.repository;

import bi.cefore.rusi.organisation.entity.Utilisateur;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Requêtes de sécurité sur les comptes utilisateurs.
 */
@Repository
public interface SecuriteUtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    Optional<Utilisateur> findFirstByNomUtilisateurIgnoreCaseAndDeletedAtIsNull(String nomUtilisateur);

    Optional<Utilisateur> findFirstByEmailIgnoreCaseAndDeletedAtIsNull(String email);

    Optional<Utilisateur> findFirstByJetonReinitialisationHash(String hash);
}
