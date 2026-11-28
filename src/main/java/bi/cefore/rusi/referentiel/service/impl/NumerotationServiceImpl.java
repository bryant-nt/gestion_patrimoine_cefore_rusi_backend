// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.NumerotationRequest;
import bi.cefore.rusi.referentiel.dto.response.NumerotationResponse;
import bi.cefore.rusi.referentiel.entity.Numerotation;
import bi.cefore.rusi.referentiel.mapper.NumerotationMapper;
import bi.cefore.rusi.referentiel.repository.NumerotationRepository;
import bi.cefore.rusi.referentiel.service.NumerotationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de numérotations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class NumerotationServiceImpl extends AbstractCrudService<Numerotation, NumerotationRequest, NumerotationResponse> implements NumerotationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("numerotations", "referentiel", "NUMEROTATIONS")
            .entite("entiteId")
            .search("typeDocument", "prefixe", "suffixe", "formatNumero")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("journalId", FieldType.LONG)
            .field("typeDocument", FieldType.STRING)
            .field("prefixe", FieldType.STRING)
            .field("suffixe", FieldType.STRING)
            .field("dernierNumero", FieldType.LONG)
            .field("longueurNumero", FieldType.INTEGER)
            .field("formatNumero", FieldType.STRING)
            .field("actif", FieldType.BOOLEAN)
            .build();

    public NumerotationServiceImpl(NumerotationRepository repository, NumerotationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
