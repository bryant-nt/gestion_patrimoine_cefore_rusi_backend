package bi.cefore.rusi.referentiel.repository;

import bi.cefore.rusi.referentiel.entity.TypeTiers;
import bi.cefore.rusi.shared.crud.BaseRepository;
import org.springframework.stereotype.Repository;

/**
 * Accès aux données de la table `types_tiers`.
 */
@Repository
public interface TypeTiersRepository extends BaseRepository<TypeTiers> {
}

