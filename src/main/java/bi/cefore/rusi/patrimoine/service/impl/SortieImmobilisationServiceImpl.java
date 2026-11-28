// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.service.impl;

import bi.cefore.rusi.patrimoine.dto.request.SortieImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.SortieImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.SortieImmobilisation;
import bi.cefore.rusi.patrimoine.mapper.SortieImmobilisationMapper;
import bi.cefore.rusi.patrimoine.repository.SortieImmobilisationRepository;
import bi.cefore.rusi.patrimoine.service.SortieImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de sorties immobilisations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class SortieImmobilisationServiceImpl extends AbstractCrudService<SortieImmobilisation, SortieImmobilisationRequest, SortieImmobilisationResponse> implements SortieImmobilisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("sorties_immobilisations", "patrimoine", "SORTIES_IMMOBILISATIONS")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .search("numeroSortie", "motifSortie", "statut", "documentJustificatif")
            .field("entiteId", FieldType.LONG)
            .field("immobilisationId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("numeroSortie", FieldType.STRING)
            .field("dateSortie", FieldType.DATE)
            .field("motifSortie", FieldType.STRING)
            .field("descriptionMotif", FieldType.STRING)
            .field("valeurAcquisition", FieldType.DECIMAL)
            .field("cumulAmortissements", FieldType.DECIMAL)
            .field("valeurComptableNette", FieldType.DECIMAL)
            .field("prixCession", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("acquereurId", FieldType.LONG)
            .field("pieceComptableId", FieldType.LONG)
            .field("autorisePar", FieldType.LONG)
            .field("dateAutorisation", FieldType.DATETIME)
            .field("executePar", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("documentJustificatif", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public SortieImmobilisationServiceImpl(SortieImmobilisationRepository repository, SortieImmobilisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
