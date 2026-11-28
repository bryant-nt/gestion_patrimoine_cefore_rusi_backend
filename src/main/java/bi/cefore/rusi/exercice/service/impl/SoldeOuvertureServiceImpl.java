// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.service.impl;

import bi.cefore.rusi.exercice.dto.request.SoldeOuvertureRequest;
import bi.cefore.rusi.exercice.dto.response.SoldeOuvertureResponse;
import bi.cefore.rusi.exercice.entity.SoldeOuverture;
import bi.cefore.rusi.exercice.mapper.SoldeOuvertureMapper;
import bi.cefore.rusi.exercice.repository.SoldeOuvertureRepository;
import bi.cefore.rusi.exercice.service.SoldeOuvertureService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de soldes ouverture (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class SoldeOuvertureServiceImpl extends AbstractCrudService<SoldeOuverture, SoldeOuvertureRequest, SoldeOuvertureResponse> implements SoldeOuvertureService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("soldes_ouverture", "exercice", "SOLDES_OUVERTURE")
            .entite("entiteId")
            .search("referenceOrigine", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("deviseId", FieldType.LONG)
            .field("tiersId", FieldType.LONG)
            .field("debit", FieldType.DECIMAL)
            .field("credit", FieldType.DECIMAL)
            .field("montantDeviseOrigine", FieldType.DECIMAL)
            .field("referenceOrigine", FieldType.STRING)
            .field("pieceComptableId", FieldType.LONG)
            .field("dateGeneration", FieldType.DATETIME)
            .field("generePar", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public SoldeOuvertureServiceImpl(SoldeOuvertureRepository repository, SoldeOuvertureMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
