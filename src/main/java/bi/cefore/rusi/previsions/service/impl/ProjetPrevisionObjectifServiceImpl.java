// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.ProjetPrevisionObjectifRequest;
import bi.cefore.rusi.previsions.dto.response.ProjetPrevisionObjectifResponse;
import bi.cefore.rusi.previsions.entity.ProjetPrevisionObjectif;
import bi.cefore.rusi.previsions.mapper.ProjetPrevisionObjectifMapper;
import bi.cefore.rusi.previsions.repository.ProjetPrevisionObjectifRepository;
import bi.cefore.rusi.previsions.service.ProjetPrevisionObjectifService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de projets prévisions objectifs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ProjetPrevisionObjectifServiceImpl extends AbstractCrudService<ProjetPrevisionObjectif, ProjetPrevisionObjectifRequest, ProjetPrevisionObjectifResponse> implements ProjetPrevisionObjectifService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("projets_previsions_objectifs", "previsions", "PROJETS_PREVISIONS_OBJECTIFS")
            .search("code", "libelle", "typeObjectif", "indicateur", "statut")
            .field("projetPrevisionId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeObjectif", FieldType.STRING)
            .field("indicateur", FieldType.STRING)
            .field("valeurInitiale", FieldType.DECIMAL)
            .field("valeurCible", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("dateEcheance", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ProjetPrevisionObjectifServiceImpl(ProjetPrevisionObjectifRepository repository, ProjetPrevisionObjectifMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
