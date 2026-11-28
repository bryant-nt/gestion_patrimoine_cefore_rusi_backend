// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.UniteMesureRequest;
import bi.cefore.rusi.referentiel.dto.response.UniteMesureResponse;
import bi.cefore.rusi.referentiel.entity.UniteMesure;
import bi.cefore.rusi.referentiel.mapper.UniteMesureMapper;
import bi.cefore.rusi.referentiel.repository.UniteMesureRepository;
import bi.cefore.rusi.referentiel.service.UniteMesureService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de unités mesure (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class UniteMesureServiceImpl extends AbstractCrudService<UniteMesure, UniteMesureRequest, UniteMesureResponse> implements UniteMesureService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("unites_mesure", "referentiel", "UNITES_MESURE")
            .search("code", "libelle", "symbole", "typeUnite", "statut")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("symbole", FieldType.STRING)
            .field("typeUnite", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public UniteMesureServiceImpl(UniteMesureRepository repository, UniteMesureMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
