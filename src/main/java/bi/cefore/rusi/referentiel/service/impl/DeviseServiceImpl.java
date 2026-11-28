// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.DeviseRequest;
import bi.cefore.rusi.referentiel.dto.response.DeviseResponse;
import bi.cefore.rusi.referentiel.entity.Devise;
import bi.cefore.rusi.referentiel.mapper.DeviseMapper;
import bi.cefore.rusi.referentiel.repository.DeviseRepository;
import bi.cefore.rusi.referentiel.service.DeviseService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de devises (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DeviseServiceImpl extends AbstractCrudService<Devise, DeviseRequest, DeviseResponse> implements DeviseService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("devises", "referentiel", "DEVISES")
            .search("code", "libelle", "symbole", "modeArrondi", "statut")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("symbole", FieldType.STRING)
            .field("nombreDecimales", FieldType.INTEGER)
            .field("modeArrondi", FieldType.STRING)
            .field("estDeviseBase", FieldType.BOOLEAN)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public DeviseServiceImpl(DeviseRepository repository, DeviseMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
