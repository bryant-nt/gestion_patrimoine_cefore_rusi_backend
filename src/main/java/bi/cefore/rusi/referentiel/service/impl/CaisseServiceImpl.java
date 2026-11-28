// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.CaisseRequest;
import bi.cefore.rusi.referentiel.dto.response.CaisseResponse;
import bi.cefore.rusi.referentiel.entity.Caisse;
import bi.cefore.rusi.referentiel.mapper.CaisseMapper;
import bi.cefore.rusi.referentiel.repository.CaisseRepository;
import bi.cefore.rusi.referentiel.service.CaisseService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de caisses (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CaisseServiceImpl extends AbstractCrudService<Caisse, CaisseRequest, CaisseResponse> implements CaisseService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("caisses", "referentiel", "CAISSES")
            .entite("entiteId")
            .search("code", "libelle", "lieu", "statut")
            .field("entiteId", FieldType.LONG)
            .field("deviseId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("lieu", FieldType.STRING)
            .field("soldeInitial", FieldType.DECIMAL)
            .field("plafond", FieldType.DECIMAL)
            .field("responsableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public CaisseServiceImpl(CaisseRepository repository, CaisseMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
