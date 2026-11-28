// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.service.impl;

import bi.cefore.rusi.exercice.dto.request.ClotureComptableRequest;
import bi.cefore.rusi.exercice.dto.response.ClotureComptableResponse;
import bi.cefore.rusi.exercice.entity.ClotureComptable;
import bi.cefore.rusi.exercice.mapper.ClotureComptableMapper;
import bi.cefore.rusi.exercice.repository.ClotureComptableRepository;
import bi.cefore.rusi.exercice.service.ClotureComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de clôtures comptables (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ClotureComptableServiceImpl extends AbstractCrudService<ClotureComptable, ClotureComptableRequest, ClotureComptableResponse> implements ClotureComptableService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("clotures_comptables", "exercice", "CLOTURES_COMPTABLES")
            .entite("entiteId")
            .search("typeCloture", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("periodeComptableId", FieldType.LONG)
            .field("typeCloture", FieldType.STRING)
            .field("dateCloture", FieldType.DATETIME)
            .field("cloturePar", FieldType.LONG)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .field("statut", FieldType.STRING)
            .field("motif", FieldType.STRING)
            .field("observations", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ClotureComptableServiceImpl(ClotureComptableRepository repository, ClotureComptableMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
