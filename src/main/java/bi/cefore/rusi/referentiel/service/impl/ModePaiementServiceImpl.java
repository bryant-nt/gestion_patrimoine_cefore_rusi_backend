// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.ModePaiementRequest;
import bi.cefore.rusi.referentiel.dto.response.ModePaiementResponse;
import bi.cefore.rusi.referentiel.entity.ModePaiement;
import bi.cefore.rusi.referentiel.mapper.ModePaiementMapper;
import bi.cefore.rusi.referentiel.repository.ModePaiementRepository;
import bi.cefore.rusi.referentiel.service.ModePaiementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de modes paiement (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ModePaiementServiceImpl extends AbstractCrudService<ModePaiement, ModePaiementRequest, ModePaiementResponse> implements ModePaiementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("modes_paiement", "referentiel", "MODES_PAIEMENT")
            .search("code", "libelle", "statut")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("exigeReference", FieldType.BOOLEAN)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ModePaiementServiceImpl(ModePaiementRepository repository, ModePaiementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
