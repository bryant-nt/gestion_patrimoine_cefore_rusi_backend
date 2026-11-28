// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.ProjetPrevisionRequest;
import bi.cefore.rusi.previsions.dto.response.ProjetPrevisionResponse;
import bi.cefore.rusi.previsions.entity.ProjetPrevision;
import bi.cefore.rusi.previsions.mapper.ProjetPrevisionMapper;
import bi.cefore.rusi.previsions.repository.ProjetPrevisionRepository;
import bi.cefore.rusi.previsions.service.ProjetPrevisionService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de projets prévisions (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ProjetPrevisionServiceImpl extends AbstractCrudService<ProjetPrevision, ProjetPrevisionRequest, ProjetPrevisionResponse> implements ProjetPrevisionService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("projets_previsions", "previsions", "PROJETS_PREVISIONS")
            .entite("entiteId")
            .search("code", "libelle", "secteurActivite", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("secteurActivite", FieldType.STRING)
            .field("objectifGeneral", FieldType.STRING)
            .field("dateDebutPrevue", FieldType.DATE)
            .field("dateFinPrevue", FieldType.DATE)
            .field("coutTotalEstime", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("responsableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ProjetPrevisionServiceImpl(ProjetPrevisionRepository repository, ProjetPrevisionMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
