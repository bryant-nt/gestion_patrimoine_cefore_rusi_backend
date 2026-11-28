// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.RecetteRequest;
import bi.cefore.rusi.ventes.dto.response.RecetteResponse;
import bi.cefore.rusi.ventes.entity.Recette;
import bi.cefore.rusi.ventes.mapper.RecetteMapper;
import bi.cefore.rusi.ventes.repository.RecetteRepository;
import bi.cefore.rusi.ventes.service.RecetteService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de recettes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RecetteServiceImpl extends AbstractCrudService<Recette, RecetteRequest, RecetteResponse> implements RecetteService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("recettes", "ventes", "RECETTES")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .exercice("exerciceBudgetaireId", false)
            .search("numeroRecette", "natureRecette", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("clientId", FieldType.LONG)
            .field("factureClientId", FieldType.LONG)
            .field("encaissementClientId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("numeroRecette", FieldType.STRING)
            .field("dateRecette", FieldType.DATE)
            .field("natureRecette", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("montant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("saisiPar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public RecetteServiceImpl(RecetteRepository repository, RecetteMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
