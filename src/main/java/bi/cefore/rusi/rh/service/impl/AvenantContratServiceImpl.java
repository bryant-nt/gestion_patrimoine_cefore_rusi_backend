// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.AvenantContratRequest;
import bi.cefore.rusi.rh.dto.response.AvenantContratResponse;
import bi.cefore.rusi.rh.entity.AvenantContrat;
import bi.cefore.rusi.rh.mapper.AvenantContratMapper;
import bi.cefore.rusi.rh.repository.AvenantContratRepository;
import bi.cefore.rusi.rh.service.AvenantContratService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de avenants contrats (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AvenantContratServiceImpl extends AbstractCrudService<AvenantContrat, AvenantContratRequest, AvenantContratResponse> implements AvenantContratService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("avenants_contrats", "rh", "AVENANTS_CONTRATS")
            .entite("entiteId")
            .search("numeroAvenant", "nouvelIntitulePoste", "documentAvenant", "statut")
            .field("entiteId", FieldType.LONG)
            .field("contratId", FieldType.LONG)
            .field("numeroAvenant", FieldType.STRING)
            .field("dateSignature", FieldType.DATE)
            .field("dateEffet", FieldType.DATE)
            .field("nouvelIntitulePoste", FieldType.STRING)
            .field("nouveauSalaireBase", FieldType.DECIMAL)
            .field("nouvelleDateFin", FieldType.DATE)
            .field("motif", FieldType.STRING)
            .field("documentAvenant", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .statutsVerrouilles("APPROUVE")
            .sensible()
            .build();

    public AvenantContratServiceImpl(AvenantContratRepository repository, AvenantContratMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
