// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.PieceComptableLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.PieceComptableLigneResponse;
import bi.cefore.rusi.comptabilite.entity.PieceComptableLigne;
import bi.cefore.rusi.comptabilite.mapper.PieceComptableLigneMapper;
import bi.cefore.rusi.comptabilite.repository.PieceComptableLigneRepository;
import bi.cefore.rusi.comptabilite.service.PieceComptableLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de pièces comptables lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PieceComptableLigneServiceImpl extends AbstractCrudService<PieceComptableLigne, PieceComptableLigneRequest, PieceComptableLigneResponse> implements PieceComptableLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("pieces_comptables_lignes", "comptabilite", "PIECES_COMPTABLES_LIGNES")
            .entite("entiteId")
            .search("libelle", "reference", "codeLettrage")
            .field("pieceComptableId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("tiersId", FieldType.LONG)
            .field("deviseId", FieldType.LONG)
            .field("axeAnalytiqueId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("centreCoutId", FieldType.LONG)
            .field("libelle", FieldType.STRING)
            .field("debit", FieldType.DECIMAL)
            .field("credit", FieldType.DECIMAL)
            .field("montantDeviseOrigine", FieldType.DECIMAL)
            .field("tauxChange", FieldType.DECIMAL)
            .field("reference", FieldType.STRING)
            .field("ordreLigne", FieldType.INTEGER)
            .field("codeLettrage", FieldType.STRING)
            .field("dateEcheance", FieldType.DATE)
            .field("quantite", FieldType.DECIMAL)
            .field("entiteId", FieldType.LONG)
            .build();

    public PieceComptableLigneServiceImpl(PieceComptableLigneRepository repository, PieceComptableLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
