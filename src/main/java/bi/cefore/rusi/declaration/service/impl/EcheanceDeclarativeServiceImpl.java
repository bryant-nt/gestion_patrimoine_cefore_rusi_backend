// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.service.impl;

import bi.cefore.rusi.declaration.dto.request.EcheanceDeclarativeRequest;
import bi.cefore.rusi.declaration.dto.response.EcheanceDeclarativeResponse;
import bi.cefore.rusi.declaration.entity.EcheanceDeclarative;
import bi.cefore.rusi.declaration.mapper.EcheanceDeclarativeMapper;
import bi.cefore.rusi.declaration.repository.EcheanceDeclarativeRepository;
import bi.cefore.rusi.declaration.service.EcheanceDeclarativeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de échéances déclaratives (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EcheanceDeclarativeServiceImpl extends AbstractCrudService<EcheanceDeclarative, EcheanceDeclarativeRequest, EcheanceDeclarativeResponse> implements EcheanceDeclarativeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("echeances_declaratives", "declaration", "ECHEANCES_DECLARATIVES")
            .entite("entiteId")
            .search("codeObligation", "libelle", "typeDeclaration", "periodicite", "statut")
            .field("entiteId", FieldType.LONG)
            .field("organismeId", FieldType.LONG)
            .field("declarationFiscaleId", FieldType.LONG)
            .field("declarationSocialeId", FieldType.LONG)
            .field("codeObligation", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeDeclaration", FieldType.STRING)
            .field("periodicite", FieldType.STRING)
            .field("periodeDebut", FieldType.DATE)
            .field("periodeFin", FieldType.DATE)
            .field("dateEcheance", FieldType.DATE)
            .field("dateRealisation", FieldType.DATETIME)
            .field("statut", FieldType.STRING)
            .field("rappelActive", FieldType.BOOLEAN)
            .field("joursAvantRappel", FieldType.INTEGER)
            .field("responsableId", FieldType.LONG)
            .field("observations", FieldType.STRING)
            .statutsVerrouilles()
            .build();

    public EcheanceDeclarativeServiceImpl(EcheanceDeclarativeRepository repository, EcheanceDeclarativeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
