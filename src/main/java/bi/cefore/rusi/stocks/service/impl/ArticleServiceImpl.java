// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.ArticleRequest;
import bi.cefore.rusi.stocks.dto.response.ArticleResponse;
import bi.cefore.rusi.stocks.entity.Article;
import bi.cefore.rusi.stocks.mapper.ArticleMapper;
import bi.cefore.rusi.stocks.repository.ArticleRepository;
import bi.cefore.rusi.stocks.service.ArticleService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.referentiel.service.CodeAnalytiqueService;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de articles (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ArticleServiceImpl extends AbstractCrudService<Article, ArticleRequest, ArticleResponse> implements ArticleService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("articles", "stocks", "ARTICLES")
            .entite("entiteId")
            .search("code", "designation", "referenceFabricant", "codeBarres")
            .field("entiteId", FieldType.LONG)
            .field("categorieArticleId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("codeAnalytique", FieldType.STRING)
            .field("designation", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("referenceFabricant", FieldType.STRING)
            .field("codeBarres", FieldType.STRING)
            .field("uniteMesureId", FieldType.LONG)
            .field("prixAchatReference", FieldType.DECIMAL)
            .field("prixVenteReference", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("stockMinimum", FieldType.DECIMAL)
            .field("stockMaximum", FieldType.DECIMAL)
            .field("stockSecurite", FieldType.DECIMAL)
            .field("estStockable", FieldType.BOOLEAN)
            .field("estPerissable", FieldType.BOOLEAN)
            .field("gestionParLot", FieldType.BOOLEAN)
            .field("gestionParSerie", FieldType.BOOLEAN)
            .field("compteStockId", FieldType.LONG)
            .field("compteChargeId", FieldType.LONG)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    private final CodeAnalytiqueService codes;

    public ArticleServiceImpl(ArticleRepository repository, ArticleMapper mapper, CrudSupport support, CodeAnalytiqueService codes) {
        super(repository, mapper, support, DESCRIPTOR);
        this.codes = codes;
    }

    /** Code analytique d'inventaire [Catégorie]-[Sous-catégorie]-[N°] attribué selon la catégorie (ex. MAT-INF-001). */
    @Override
    protected void beforeCreate(Article e, ArticleRequest req) {
        e.setCodeAnalytique(codes.pourArticle(e.getEntiteId(), null, e.getCategorieArticleId(), e.getCodeAnalytique()));
    }

    @Override
    protected void beforeUpdate(Article e, ArticleRequest req) {
        e.setCodeAnalytique(codes.pourArticle(e.getEntiteId(), e.getId(), e.getCategorieArticleId(), e.getCodeAnalytique()));
    }
}
