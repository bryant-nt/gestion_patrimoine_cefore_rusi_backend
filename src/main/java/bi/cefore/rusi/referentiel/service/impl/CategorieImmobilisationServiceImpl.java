// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.CategorieImmobilisationRequest;
import bi.cefore.rusi.referentiel.dto.response.CategorieImmobilisationResponse;
import bi.cefore.rusi.referentiel.entity.CategorieImmobilisation;
import bi.cefore.rusi.referentiel.mapper.CategorieImmobilisationMapper;
import bi.cefore.rusi.referentiel.repository.CategorieImmobilisationRepository;
import bi.cefore.rusi.referentiel.service.CategorieImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de catégories immobilisations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CategorieImmobilisationServiceImpl extends AbstractCrudService<CategorieImmobilisation, CategorieImmobilisationRequest, CategorieImmobilisationResponse> implements CategorieImmobilisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("categories_immobilisations", "referentiel", "CATEGORIES_IMMOBILISATIONS")
            .search("code", "libelle", "methodeAmortissement", "statut")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dureeAmortissementMois", FieldType.INTEGER)
            .field("methodeAmortissement", FieldType.STRING)
            .field("compteImmobilisationId", FieldType.LONG)
            .field("compteAmortissementId", FieldType.LONG)
            .field("compteChargeId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public CategorieImmobilisationServiceImpl(CategorieImmobilisationRepository repository, CategorieImmobilisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
