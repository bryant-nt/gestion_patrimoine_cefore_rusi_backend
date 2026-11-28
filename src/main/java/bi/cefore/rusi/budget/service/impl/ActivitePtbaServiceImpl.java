// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.ActivitePtbaRequest;
import bi.cefore.rusi.budget.dto.response.ActivitePtbaResponse;
import bi.cefore.rusi.budget.entity.ActivitePtba;
import bi.cefore.rusi.budget.mapper.ActivitePtbaMapper;
import bi.cefore.rusi.budget.repository.ActivitePtbaRepository;
import bi.cefore.rusi.budget.service.ActivitePtbaService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de activités ptba (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ActivitePtbaServiceImpl extends AbstractCrudService<ActivitePtba, ActivitePtbaRequest, ActivitePtbaResponse> implements ActivitePtbaService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("activites_ptba", "budget", "ACTIVITES_PTBA")
            .entite("entiteId")
            .search("code", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("programmeBudgetaireId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("objectif", FieldType.STRING)
            .field("responsableId", FieldType.LONG)
            .field("dateDebutPrevue", FieldType.DATE)
            .field("dateFinPrevue", FieldType.DATE)
            .field("resultatAttendu", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ActivitePtbaServiceImpl(ActivitePtbaRepository repository, ActivitePtbaMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
