// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.service.impl;

import bi.cefore.rusi.declaration.dto.request.DeclarationSocialeRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationSocialeResponse;
import bi.cefore.rusi.declaration.entity.DeclarationSociale;
import bi.cefore.rusi.declaration.mapper.DeclarationSocialeMapper;
import bi.cefore.rusi.declaration.repository.DeclarationSocialeRepository;
import bi.cefore.rusi.declaration.service.DeclarationSocialeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de déclarations sociales (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DeclarationSocialeServiceImpl extends AbstractCrudService<DeclarationSociale, DeclarationSocialeRequest, DeclarationSocialeResponse> implements DeclarationSocialeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("declarations_sociales", "declaration", "DECLARATIONS_SOCIALES")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .search("codeDeclaration", "numeroDeclaration", "typeDeclaration", "statut", "referenceDepot", "fichierDeclaration", "preuveDepot")
            .field("entiteId", FieldType.LONG)
            .field("organismeId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("periodePaieId", FieldType.LONG)
            .field("codeDeclaration", FieldType.STRING)
            .field("numeroDeclaration", FieldType.STRING)
            .field("typeDeclaration", FieldType.STRING)
            .field("dateDeclaration", FieldType.DATE)
            .field("periodeDebut", FieldType.DATE)
            .field("periodeFin", FieldType.DATE)
            .field("dateEcheance", FieldType.DATE)
            .field("nombreEmployes", FieldType.INTEGER)
            .field("masseSalariale", FieldType.DECIMAL)
            .field("totalBaseCotisation", FieldType.DECIMAL)
            .field("totalPartSalariale", FieldType.DECIMAL)
            .field("totalPartPatronale", FieldType.DECIMAL)
            .field("totalPenalites", FieldType.DECIMAL)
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

    public DeclarationSocialeServiceImpl(DeclarationSocialeRepository repository, DeclarationSocialeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
