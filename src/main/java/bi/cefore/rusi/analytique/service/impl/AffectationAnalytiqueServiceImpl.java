// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.service.impl;

import bi.cefore.rusi.analytique.dto.request.AffectationAnalytiqueRequest;
import bi.cefore.rusi.analytique.dto.response.AffectationAnalytiqueResponse;
import bi.cefore.rusi.analytique.entity.AffectationAnalytique;
import bi.cefore.rusi.analytique.mapper.AffectationAnalytiqueMapper;
import bi.cefore.rusi.analytique.repository.AffectationAnalytiqueRepository;
import bi.cefore.rusi.analytique.service.AffectationAnalytiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de affectations analytiques (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AffectationAnalytiqueServiceImpl extends AbstractCrudService<AffectationAnalytique, AffectationAnalytiqueRequest, AffectationAnalytiqueResponse> implements AffectationAnalytiqueService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("affectations_analytiques", "analytique", "AFFECTATIONS_ANALYTIQUES")
            .entite("entiteId")
            .search("typeOperation", "referenceOperation")
            .field("entiteId", FieldType.LONG)
            .field("axeAnalytiqueId", FieldType.LONG)
            .field("centreCoutId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("activiteProjetId", FieldType.LONG)
            .field("pieceComptableLigneId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("typeOperation", FieldType.STRING)
            .field("referenceOperation", FieldType.STRING)
            .field("montantAffecte", FieldType.DECIMAL)
            .field("pourcentageAffectation", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateAffectation", FieldType.DATE)
            .field("commentaire", FieldType.STRING)
            .field("affectePar", FieldType.LONG)
            .build();

    public AffectationAnalytiqueServiceImpl(AffectationAnalytiqueRepository repository, AffectationAnalytiqueMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
