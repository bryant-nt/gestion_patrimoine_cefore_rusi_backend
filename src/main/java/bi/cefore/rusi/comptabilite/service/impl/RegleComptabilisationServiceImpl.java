// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.RegleComptabilisationRequest;
import bi.cefore.rusi.comptabilite.dto.response.RegleComptabilisationResponse;
import bi.cefore.rusi.comptabilite.entity.RegleComptabilisation;
import bi.cefore.rusi.comptabilite.mapper.RegleComptabilisationMapper;
import bi.cefore.rusi.comptabilite.repository.RegleComptabilisationRepository;
import bi.cefore.rusi.comptabilite.service.RegleComptabilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de règles comptabilisation (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RegleComptabilisationServiceImpl extends AbstractCrudService<RegleComptabilisation, RegleComptabilisationRequest, RegleComptabilisationResponse> implements RegleComptabilisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("regles_comptabilisation", "comptabilite", "REGLES_COMPTABILISATION")
            .entite("entiteId")
            .search("code", "libelle", "sourceModule", "typeOperation", "statut")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("sourceModule", FieldType.STRING)
            .field("typeOperation", FieldType.STRING)
            .field("journalId", FieldType.LONG)
            .field("description", FieldType.STRING)
            .field("comptabilisationAutomatique", FieldType.BOOLEAN)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public RegleComptabilisationServiceImpl(RegleComptabilisationRepository repository, RegleComptabilisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
