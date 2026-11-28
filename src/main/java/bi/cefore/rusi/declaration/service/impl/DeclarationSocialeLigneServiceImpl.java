// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.service.impl;

import bi.cefore.rusi.declaration.dto.request.DeclarationSocialeLigneRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationSocialeLigneResponse;
import bi.cefore.rusi.declaration.entity.DeclarationSocialeLigne;
import bi.cefore.rusi.declaration.mapper.DeclarationSocialeLigneMapper;
import bi.cefore.rusi.declaration.repository.DeclarationSocialeLigneRepository;
import bi.cefore.rusi.declaration.service.DeclarationSocialeLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de déclarations sociales lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DeclarationSocialeLigneServiceImpl extends AbstractCrudService<DeclarationSocialeLigne, DeclarationSocialeLigneRequest, DeclarationSocialeLigneResponse> implements DeclarationSocialeLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("declarations_sociales_lignes", "declaration", "DECLARATIONS_SOCIALES_LIGNES")
            .search("codeRubrique", "libelle")
            .field("declarationSocialeId", FieldType.LONG)
            .field("codeRubrique", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("nombreEmployes", FieldType.INTEGER)
            .field("baseCotisation", FieldType.DECIMAL)
            .field("tauxSalarial", FieldType.DECIMAL)
            .field("montantSalarial", FieldType.DECIMAL)
            .field("tauxPatronal", FieldType.DECIMAL)
            .field("montantPatronal", FieldType.DECIMAL)
            .field("montantTotal", FieldType.DECIMAL)
            .field("ordreAffichage", FieldType.INTEGER)
            .field("observations", FieldType.STRING)
            .build();

    public DeclarationSocialeLigneServiceImpl(DeclarationSocialeLigneRepository repository, DeclarationSocialeLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
