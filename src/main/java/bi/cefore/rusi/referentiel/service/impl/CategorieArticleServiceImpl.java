// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.CategorieArticleRequest;
import bi.cefore.rusi.referentiel.dto.response.CategorieArticleResponse;
import bi.cefore.rusi.referentiel.entity.CategorieArticle;
import bi.cefore.rusi.referentiel.mapper.CategorieArticleMapper;
import bi.cefore.rusi.referentiel.repository.CategorieArticleRepository;
import bi.cefore.rusi.referentiel.service.CategorieArticleService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de catégories articles (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CategorieArticleServiceImpl extends AbstractCrudService<CategorieArticle, CategorieArticleRequest, CategorieArticleResponse> implements CategorieArticleService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("categories_articles", "referentiel", "CATEGORIES_ARTICLES")
            .search("code", "libelle", "statut")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("categorieParentId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public CategorieArticleServiceImpl(CategorieArticleRepository repository, CategorieArticleMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
