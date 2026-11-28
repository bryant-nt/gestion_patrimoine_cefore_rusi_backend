// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.service.impl;

import bi.cefore.rusi.projets.dto.request.ActiviteProjetRequest;
import bi.cefore.rusi.projets.dto.response.ActiviteProjetResponse;
import bi.cefore.rusi.projets.entity.ActiviteProjet;
import bi.cefore.rusi.projets.mapper.ActiviteProjetMapper;
import bi.cefore.rusi.projets.repository.ActiviteProjetRepository;
import bi.cefore.rusi.projets.service.ActiviteProjetService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de activités projet (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ActiviteProjetServiceImpl extends AbstractCrudService<ActiviteProjet, ActiviteProjetRequest, ActiviteProjetResponse> implements ActiviteProjetService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("activites_projet", "projets", "ACTIVITES_PROJET")
            .entite("entiteId")
            .search("code", "libelle", "indicateur", "statut")
            .field("entiteId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("resultatAttendu", FieldType.STRING)
            .field("indicateur", FieldType.STRING)
            .field("cible", FieldType.DECIMAL)
            .field("realisation", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("dateDebutPrevue", FieldType.DATE)
            .field("dateFinPrevue", FieldType.DATE)
            .field("dateDebutReelle", FieldType.DATE)
            .field("dateFinReelle", FieldType.DATE)
            .field("budgetPrevu", FieldType.DECIMAL)
            .field("budgetExecute", FieldType.DECIMAL)
            .field("responsableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ActiviteProjetServiceImpl(ActiviteProjetRepository repository, ActiviteProjetMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
