package bi.cefore.rusi.comptabilite.repository;

import bi.cefore.rusi.comptabilite.entity.PieceComptableLigne;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Requêtes métier sur les lignes de pièces comptables.
 */
@Repository
public interface LignePieceRepository extends JpaRepository<PieceComptableLigne, Long> {

    List<PieceComptableLigne> findByPieceComptableIdOrderByOrdreLigneAsc(Long pieceComptableId);
}
