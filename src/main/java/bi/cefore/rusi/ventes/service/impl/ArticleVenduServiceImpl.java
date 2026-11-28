// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.ArticleVenduRequest;
import bi.cefore.rusi.ventes.dto.response.ArticleVenduResponse;
import bi.cefore.rusi.ventes.entity.ArticleVendu;
import bi.cefore.rusi.ventes.mapper.ArticleVenduMapper;
import bi.cefore.rusi.ventes.repository.ArticleVenduRepository;
import bi.cefore.rusi.ventes.service.ArticleVenduService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de articles vendus (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ArticleVenduServiceImpl extends AbstractCrudService<ArticleVendu, ArticleVenduRequest, ArticleVenduResponse> implements ArticleVenduService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("articles_vendus", "ventes", "ARTICLES_VENDUS")
            .entite("entiteId")
            .search("code", "designation", "categorie")
            .field("entiteId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("designation", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("categorie", FieldType.STRING)
            .field("prixVente", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("uniteMesureId", FieldType.LONG)
            .field("tauxTaxeId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    public ArticleVenduServiceImpl(ArticleVenduRepository repository, ArticleVenduMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
