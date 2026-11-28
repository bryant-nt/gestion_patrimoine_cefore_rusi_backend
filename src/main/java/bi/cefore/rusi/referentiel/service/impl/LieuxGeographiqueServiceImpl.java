// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.LieuxGeographiqueRequest;
import bi.cefore.rusi.referentiel.dto.response.LieuxGeographiqueResponse;
import bi.cefore.rusi.referentiel.entity.LieuxGeographique;
import bi.cefore.rusi.referentiel.mapper.LieuxGeographiqueMapper;
import bi.cefore.rusi.referentiel.repository.LieuxGeographiqueRepository;
import bi.cefore.rusi.referentiel.service.LieuxGeographiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de lieux géographiques (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class LieuxGeographiqueServiceImpl extends AbstractCrudService<LieuxGeographique, LieuxGeographiqueRequest, LieuxGeographiqueResponse> implements LieuxGeographiqueService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("lieux_geographiques", "referentiel", "LIEUX_GEOGRAPHIQUES")
            .search("code", "nom", "typeLieu", "pays", "statut")
            .field("lieuParentId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("typeLieu", FieldType.STRING)
            .field("pays", FieldType.STRING)
            .field("latitude", FieldType.DECIMAL)
            .field("longitude", FieldType.DECIMAL)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public LieuxGeographiqueServiceImpl(LieuxGeographiqueRepository repository, LieuxGeographiqueMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
