// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.PlanTresoreriePrevisionnelLigneRequest;
import bi.cefore.rusi.previsions.dto.response.PlanTresoreriePrevisionnelLigneResponse;
import bi.cefore.rusi.previsions.entity.PlanTresoreriePrevisionnelLigne;
import bi.cefore.rusi.previsions.mapper.PlanTresoreriePrevisionnelLigneMapper;
import bi.cefore.rusi.previsions.repository.PlanTresoreriePrevisionnelLigneRepository;
import bi.cefore.rusi.previsions.service.PlanTresoreriePrevisionnelLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de plans trésorerie prévisionnels lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PlanTresoreriePrevisionnelLigneServiceImpl extends AbstractCrudService<PlanTresoreriePrevisionnelLigne, PlanTresoreriePrevisionnelLigneRequest, PlanTresoreriePrevisionnelLigneResponse> implements PlanTresoreriePrevisionnelLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("plans_tresorerie_previsionnels_lignes", "previsions", "PLANS_TRESORERIE_PREVISIONNELS_LIGNES")
            .search("typeMouvement", "libelle", "referenceOperation")
            .field("planTresorerieId", FieldType.LONG)
            .field("rubriqueTresorerieId", FieldType.LONG)
            .field("datePrevue", FieldType.DATE)
            .field("typeMouvement", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("montantPrevu", FieldType.DECIMAL)
            .field("montantRealise", FieldType.DECIMAL)
            .field("ecart", FieldType.DECIMAL)
            .field("referenceOperation", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .field("ordreAffichage", FieldType.INTEGER)
            .build();

    public PlanTresoreriePrevisionnelLigneServiceImpl(PlanTresoreriePrevisionnelLigneRepository repository, PlanTresoreriePrevisionnelLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
