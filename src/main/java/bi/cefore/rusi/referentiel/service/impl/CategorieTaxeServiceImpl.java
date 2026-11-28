// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.CategorieTaxeRequest;
import bi.cefore.rusi.referentiel.dto.response.CategorieTaxeResponse;
import bi.cefore.rusi.referentiel.entity.CategorieTaxe;
import bi.cefore.rusi.referentiel.mapper.CategorieTaxeMapper;
import bi.cefore.rusi.referentiel.repository.CategorieTaxeRepository;
import bi.cefore.rusi.referentiel.service.CategorieTaxeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de catégories taxes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CategorieTaxeServiceImpl extends AbstractCrudService<CategorieTaxe, CategorieTaxeRequest, CategorieTaxeResponse> implements CategorieTaxeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("categories_taxes", "referentiel", "CATEGORIES_TAXES")
            .search("code", "libelle", "statut")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public CategorieTaxeServiceImpl(CategorieTaxeRepository repository, CategorieTaxeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
