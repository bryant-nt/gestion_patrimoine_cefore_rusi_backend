// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.service.impl;

import bi.cefore.rusi.analytique.dto.request.RepartitionCoutLigneRequest;
import bi.cefore.rusi.analytique.dto.response.RepartitionCoutLigneResponse;
import bi.cefore.rusi.analytique.entity.RepartitionCoutLigne;
import bi.cefore.rusi.analytique.mapper.RepartitionCoutLigneMapper;
import bi.cefore.rusi.analytique.repository.RepartitionCoutLigneRepository;
import bi.cefore.rusi.analytique.service.RepartitionCoutLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de répartitions coûts lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RepartitionCoutLigneServiceImpl extends AbstractCrudService<RepartitionCoutLigne, RepartitionCoutLigneRequest, RepartitionCoutLigneResponse> implements RepartitionCoutLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("repartitions_couts_lignes", "analytique", "REPARTITIONS_COUTS_LIGNES")
            .field("repartitionCoutId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("activiteProjetId", FieldType.LONG)
            .field("centreCoutId", FieldType.LONG)
            .field("axeAnalytiqueId", FieldType.LONG)
            .field("pourcentage", FieldType.DECIMAL)
            .field("montant", FieldType.DECIMAL)
            .field("description", FieldType.STRING)
            .build();

    public RepartitionCoutLigneServiceImpl(RepartitionCoutLigneRepository repository, RepartitionCoutLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
