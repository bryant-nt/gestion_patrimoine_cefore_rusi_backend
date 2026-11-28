// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.PlanTresoreriePrevisionnelRequest;
import bi.cefore.rusi.previsions.dto.response.PlanTresoreriePrevisionnelResponse;
import bi.cefore.rusi.previsions.entity.PlanTresoreriePrevisionnel;
import bi.cefore.rusi.previsions.mapper.PlanTresoreriePrevisionnelMapper;
import bi.cefore.rusi.previsions.repository.PlanTresoreriePrevisionnelRepository;
import bi.cefore.rusi.previsions.service.PlanTresoreriePrevisionnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de plans trésorerie prévisionnels (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PlanTresoreriePrevisionnelServiceImpl extends AbstractCrudService<PlanTresoreriePrevisionnel, PlanTresoreriePrevisionnelRequest, PlanTresoreriePrevisionnelResponse> implements PlanTresoreriePrevisionnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("plans_tresorerie_previsionnels", "previsions", "PLANS_TRESORERIE_PREVISIONNELS")
            .entite("entiteId")
            .search("code", "libelle", "periodicite", "statut")
            .field("entiteId", FieldType.LONG)
            .field("projetPrevisionId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("periodicite", FieldType.STRING)
            .field("soldeInitial", FieldType.DECIMAL)
            .field("totalEncaissements", FieldType.DECIMAL)
            .field("totalDecaissements", FieldType.DECIMAL)
            .field("soldeFinalPrevisionnel", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("numeroVersion", FieldType.INTEGER)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public PlanTresoreriePrevisionnelServiceImpl(PlanTresoreriePrevisionnelRepository repository, PlanTresoreriePrevisionnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
