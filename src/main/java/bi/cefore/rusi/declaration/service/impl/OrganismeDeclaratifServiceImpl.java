// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.service.impl;

import bi.cefore.rusi.declaration.dto.request.OrganismeDeclaratifRequest;
import bi.cefore.rusi.declaration.dto.response.OrganismeDeclaratifResponse;
import bi.cefore.rusi.declaration.entity.OrganismeDeclaratif;
import bi.cefore.rusi.declaration.mapper.OrganismeDeclaratifMapper;
import bi.cefore.rusi.declaration.repository.OrganismeDeclaratifRepository;
import bi.cefore.rusi.declaration.service.OrganismeDeclaratifService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de organismes declaratifs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class OrganismeDeclaratifServiceImpl extends AbstractCrudService<OrganismeDeclaratif, OrganismeDeclaratifRequest, OrganismeDeclaratifResponse> implements OrganismeDeclaratifService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("organismes_declaratifs", "declaration", "ORGANISMES_DECLARATIFS")
            .entite("entiteId")
            .search("code", "nom", "typeOrganisme", "numeroIdentification", "adresse", "ville", "pays", "telephone")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("typeOrganisme", FieldType.STRING)
            .field("numeroIdentification", FieldType.STRING)
            .field("adresse", FieldType.STRING)
            .field("ville", FieldType.STRING)
            .field("pays", FieldType.STRING)
            .field("telephone", FieldType.STRING)
            .field("email", FieldType.STRING)
            .field("siteWeb", FieldType.STRING)
            .field("personneContact", FieldType.STRING)
            .field("observations", FieldType.STRING)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    public OrganismeDeclaratifServiceImpl(OrganismeDeclaratifRepository repository, OrganismeDeclaratifMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
