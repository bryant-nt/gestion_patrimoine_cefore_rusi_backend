// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.TypeContratRequest;
import bi.cefore.rusi.rh.dto.response.TypeContratResponse;
import bi.cefore.rusi.rh.entity.TypeContrat;
import bi.cefore.rusi.rh.mapper.TypeContratMapper;
import bi.cefore.rusi.rh.repository.TypeContratRepository;
import bi.cefore.rusi.rh.service.TypeContratService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de types contrats (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TypeContratServiceImpl extends AbstractCrudService<TypeContrat, TypeContratRequest, TypeContratResponse> implements TypeContratService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("types_contrats", "rh", "TYPES_CONTRATS")
            .entite("entiteId")
            .search("code", "libelle")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("dureeDeterminable", FieldType.BOOLEAN)
            .field("dureeMaxMois", FieldType.INTEGER)
            .field("renouvelable", FieldType.BOOLEAN)
            .field("estActif", FieldType.BOOLEAN)
            .sensible()
            .build();

    public TypeContratServiceImpl(TypeContratRepository repository, TypeContratMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
