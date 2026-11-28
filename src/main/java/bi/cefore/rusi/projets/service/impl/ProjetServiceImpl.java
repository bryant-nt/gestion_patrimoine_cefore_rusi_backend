// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.service.impl;

import bi.cefore.rusi.projets.dto.request.ProjetRequest;
import bi.cefore.rusi.projets.dto.response.ProjetResponse;
import bi.cefore.rusi.projets.entity.Projet;
import bi.cefore.rusi.projets.mapper.ProjetMapper;
import bi.cefore.rusi.projets.repository.ProjetRepository;
import bi.cefore.rusi.projets.service.ProjetService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de projets (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ProjetServiceImpl extends AbstractCrudService<Projet, ProjetRequest, ProjetResponse> implements ProjetService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("projets", "projets", "PROJETS")
            .entite("entiteId")
            .search("code", "libelle", "typeProjet", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("objectifGeneral", FieldType.STRING)
            .field("objectifSpecifique", FieldType.STRING)
            .field("typeProjet", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFinPrevue", FieldType.DATE)
            .field("dateFinReelle", FieldType.DATE)
            .field("budgetInitial", FieldType.DECIMAL)
            .field("budgetRevise", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("bailleurPrincipalId", FieldType.LONG)
            .field("responsableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ProjetServiceImpl(ProjetRepository repository, ProjetMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
