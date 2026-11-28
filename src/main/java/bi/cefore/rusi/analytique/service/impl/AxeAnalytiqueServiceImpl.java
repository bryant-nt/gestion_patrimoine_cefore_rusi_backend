// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.service.impl;

import bi.cefore.rusi.analytique.dto.request.AxeAnalytiqueRequest;
import bi.cefore.rusi.analytique.dto.response.AxeAnalytiqueResponse;
import bi.cefore.rusi.analytique.entity.AxeAnalytique;
import bi.cefore.rusi.analytique.mapper.AxeAnalytiqueMapper;
import bi.cefore.rusi.analytique.repository.AxeAnalytiqueRepository;
import bi.cefore.rusi.analytique.service.AxeAnalytiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de axes analytiques (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AxeAnalytiqueServiceImpl extends AbstractCrudService<AxeAnalytique, AxeAnalytiqueRequest, AxeAnalytiqueResponse> implements AxeAnalytiqueService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("axes_analytiques", "analytique", "AXES_ANALYTIQUES")
            .entite("entiteId")
            .search("code", "libelle", "typeAxe")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeAxe", FieldType.STRING)
            .field("axeParentId", FieldType.LONG)
            .field("niveau", FieldType.INTEGER)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    public AxeAnalytiqueServiceImpl(AxeAnalytiqueRepository repository, AxeAnalytiqueMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
