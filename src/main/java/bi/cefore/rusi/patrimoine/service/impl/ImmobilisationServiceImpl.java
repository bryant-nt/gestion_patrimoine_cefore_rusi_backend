// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.service.impl;

import bi.cefore.rusi.patrimoine.dto.request.ImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.ImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.Immobilisation;
import bi.cefore.rusi.patrimoine.mapper.ImmobilisationMapper;
import bi.cefore.rusi.patrimoine.repository.ImmobilisationRepository;
import bi.cefore.rusi.patrimoine.service.ImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.referentiel.service.CodeAnalytiqueService;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de immobilisations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ImmobilisationServiceImpl extends AbstractCrudService<Immobilisation, ImmobilisationRequest, ImmobilisationResponse> implements ImmobilisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("immobilisations", "patrimoine", "IMMOBILISATIONS")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .search("codeImmobilisation", "numeroInventaire", "designation", "numeroSerie", "marque", "modele", "methodeAmortissement", "etatBien")
            .field("entiteId", FieldType.LONG)
            .field("categorieImmobilisationId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("compteAmortissementId", FieldType.LONG)
            .field("compteDotationsId", FieldType.LONG)
            .field("codeImmobilisation", FieldType.STRING)
            .field("numeroInventaire", FieldType.STRING)
            .field("designation", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("numeroSerie", FieldType.STRING)
            .field("marque", FieldType.STRING)
            .field("modele", FieldType.STRING)
            .field("fournisseurId", FieldType.LONG)
            .field("factureFournisseurId", FieldType.LONG)
            .field("dateAcquisition", FieldType.DATE)
            .field("dateMiseService", FieldType.DATE)
            .field("dateDebutAmortissement", FieldType.DATE)
            .field("valeurAcquisition", FieldType.DECIMAL)
            .field("valeurResiduelle", FieldType.DECIMAL)
            .field("valeurComptableNette", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dureeAmortissement", FieldType.INTEGER)
            .field("methodeAmortissement", FieldType.STRING)
            .field("tauxAmortissement", FieldType.DECIMAL)
            .field("etatBien", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    private final CodeAnalytiqueService codes;

    public ImmobilisationServiceImpl(ImmobilisationRepository repository, ImmobilisationMapper mapper, CrudSupport support, CodeAnalytiqueService codes) {
        super(repository, mapper, support, DESCRIPTOR);
        this.codes = codes;
    }

    /** Code analytique d'inventaire [Catégorie]-[Sous-catégorie]-[N°] attribué selon la catégorie (ex. MAT-INF-001). */
    @Override
    protected void beforeCreate(Immobilisation e, ImmobilisationRequest req) {
        e.setNumeroInventaire(codes.pourImmobilisation(e.getEntiteId(), null, e.getCategorieImmobilisationId(), e.getNumeroInventaire()));
    }

    @Override
    protected void beforeUpdate(Immobilisation e, ImmobilisationRequest req) {
        e.setNumeroInventaire(codes.pourImmobilisation(e.getEntiteId(), e.getId(), e.getCategorieImmobilisationId(), e.getNumeroInventaire()));
    }
}
