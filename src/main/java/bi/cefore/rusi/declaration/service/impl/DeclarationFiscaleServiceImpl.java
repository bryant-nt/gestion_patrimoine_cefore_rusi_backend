// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.service.impl;

import bi.cefore.rusi.declaration.dto.request.DeclarationFiscaleRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationFiscaleResponse;
import bi.cefore.rusi.declaration.entity.DeclarationFiscale;
import bi.cefore.rusi.declaration.mapper.DeclarationFiscaleMapper;
import bi.cefore.rusi.declaration.repository.DeclarationFiscaleRepository;
import bi.cefore.rusi.declaration.service.DeclarationFiscaleService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de déclarations fiscales (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DeclarationFiscaleServiceImpl extends AbstractCrudService<DeclarationFiscale, DeclarationFiscaleRequest, DeclarationFiscaleResponse> implements DeclarationFiscaleService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("declarations_fiscales", "declaration", "DECLARATIONS_FISCALES")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .search("codeDeclaration", "numeroDeclaration", "typeDeclaration", "regimeFiscal", "statut", "referenceDepot", "fichierDeclaration", "preuveDepot")
            .field("entiteId", FieldType.LONG)
            .field("organismeId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("periodeComptableId", FieldType.LONG)
            .field("codeDeclaration", FieldType.STRING)
            .field("numeroDeclaration", FieldType.STRING)
            .field("typeDeclaration", FieldType.STRING)
            .field("regimeFiscal", FieldType.STRING)
            .field("dateDeclaration", FieldType.DATE)
            .field("periodeDebut", FieldType.DATE)
            .field("periodeFin", FieldType.DATE)
            .field("dateEcheance", FieldType.DATE)
            .field("montantBase", FieldType.DECIMAL)
            .field("montantBrut", FieldType.DECIMAL)
            .field("montantDeductions", FieldType.DECIMAL)
            .field("montantPenalites", FieldType.DECIMAL)
            .field("montantTotal", FieldType.DECIMAL)
            .field("montantPaye", FieldType.DECIMAL)
            .field("montantRestant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("referenceDepot", FieldType.STRING)
            .field("dateTransmission", FieldType.DATETIME)
            .field("fichierDeclaration", FieldType.STRING)
            .field("preuveDepot", FieldType.STRING)
            .field("prepareePar", FieldType.LONG)
            .field("valideePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("observations", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("VALIDEE", "PAYEE")
            .build();

    public DeclarationFiscaleServiceImpl(DeclarationFiscaleRepository repository, DeclarationFiscaleMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
