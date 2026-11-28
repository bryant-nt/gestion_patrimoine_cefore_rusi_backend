// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.OperationBancaireRequest;
import bi.cefore.rusi.tresorerie.dto.response.OperationBancaireResponse;
import bi.cefore.rusi.tresorerie.entity.OperationBancaire;
import bi.cefore.rusi.tresorerie.mapper.OperationBancaireMapper;
import bi.cefore.rusi.tresorerie.repository.OperationBancaireRepository;
import bi.cefore.rusi.tresorerie.service.OperationBancaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de opérations bancaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class OperationBancaireServiceImpl extends AbstractCrudService<OperationBancaire, OperationBancaireRequest, OperationBancaireResponse> implements OperationBancaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("operations_bancaires", "tresorerie", "OPERATIONS_BANCAIRES")
            .entite("entiteId")
            .search("referenceBanque", "libelle", "typeOperation", "sens", "statutRapprochement")
            .field("entiteId", FieldType.LONG)
            .field("compteBancaireId", FieldType.LONG)
            .field("releveBancaireLigneId", FieldType.LONG)
            .field("paiementId", FieldType.LONG)
            .field("dateOperation", FieldType.DATE)
            .field("dateValeur", FieldType.DATE)
            .field("referenceBanque", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeOperation", FieldType.STRING)
            .field("sens", FieldType.STRING)
            .field("montant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("fraisBancaires", FieldType.DECIMAL)
            .field("statutRapprochement", FieldType.STRING)
            .field("pieceComptableId", FieldType.LONG)
            .build();

    public OperationBancaireServiceImpl(OperationBancaireRepository repository, OperationBancaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
