// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TaxeRequest;
import bi.cefore.rusi.referentiel.dto.response.TaxeResponse;
import bi.cefore.rusi.referentiel.entity.Taxe;
import bi.cefore.rusi.referentiel.mapper.TaxeMapper;
import bi.cefore.rusi.referentiel.repository.TaxeRepository;
import bi.cefore.rusi.referentiel.service.TaxeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de taxes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TaxeServiceImpl extends AbstractCrudService<Taxe, TaxeRequest, TaxeResponse> implements TaxeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("taxes", "referentiel", "TAXES")
            .search("code", "libelle", "baseCalcul", "statut")
            .field("categorieTaxeId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("taux", FieldType.DECIMAL)
            .field("baseCalcul", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("estInclusif", FieldType.BOOLEAN)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public TaxeServiceImpl(TaxeRepository repository, TaxeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
