// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.AuxiliaireComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.AuxiliaireComptableResponse;
import bi.cefore.rusi.comptabilite.entity.AuxiliaireComptable;
import bi.cefore.rusi.comptabilite.mapper.AuxiliaireComptableMapper;
import bi.cefore.rusi.comptabilite.repository.AuxiliaireComptableRepository;
import bi.cefore.rusi.comptabilite.service.AuxiliaireComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de auxiliaires comptables (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AuxiliaireComptableServiceImpl extends AbstractCrudService<AuxiliaireComptable, AuxiliaireComptableRequest, AuxiliaireComptableResponse> implements AuxiliaireComptableService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("auxiliaires_comptables", "comptabilite", "AUXILIAIRES_COMPTABLES")
            // pas de filtre par entité : les numéros auxiliaires suivent les tiers, communs à toutes les entités
            .search("codeAuxiliaire", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("compteCollectifId", FieldType.LONG)
            .field("tiersId", FieldType.LONG)
            .field("codeAuxiliaire", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dateEcheanceJours", FieldType.INTEGER)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public AuxiliaireComptableServiceImpl(AuxiliaireComptableRepository repository, AuxiliaireComptableMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
