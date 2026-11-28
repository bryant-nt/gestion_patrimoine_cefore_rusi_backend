// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.service.impl;

import bi.cefore.rusi.declaration.dto.request.DeclarationFiscaleLigneRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationFiscaleLigneResponse;
import bi.cefore.rusi.declaration.entity.DeclarationFiscaleLigne;
import bi.cefore.rusi.declaration.mapper.DeclarationFiscaleLigneMapper;
import bi.cefore.rusi.declaration.repository.DeclarationFiscaleLigneRepository;
import bi.cefore.rusi.declaration.service.DeclarationFiscaleLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de déclarations fiscales lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DeclarationFiscaleLigneServiceImpl extends AbstractCrudService<DeclarationFiscaleLigne, DeclarationFiscaleLigneRequest, DeclarationFiscaleLigneResponse> implements DeclarationFiscaleLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("declarations_fiscales_lignes", "declaration", "DECLARATIONS_FISCALES_LIGNES")
            .search("codeRubrique", "libelle", "referenceComptable")
            .field("declarationFiscaleId", FieldType.LONG)
            .field("codeRubrique", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("baseImposable", FieldType.DECIMAL)
            .field("tauxApplication", FieldType.DECIMAL)
            .field("montantBrut", FieldType.DECIMAL)
            .field("montantDeduction", FieldType.DECIMAL)
            .field("montantNet", FieldType.DECIMAL)
            .field("referenceComptable", FieldType.STRING)
            .field("compteComptableId", FieldType.LONG)
            .field("ordreAffichage", FieldType.INTEGER)
            .field("observations", FieldType.STRING)
            .build();

    public DeclarationFiscaleLigneServiceImpl(DeclarationFiscaleLigneRepository repository, DeclarationFiscaleLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
