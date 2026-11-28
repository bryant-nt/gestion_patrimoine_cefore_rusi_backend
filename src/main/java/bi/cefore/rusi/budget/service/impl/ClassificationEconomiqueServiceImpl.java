// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.ClassificationEconomiqueRequest;
import bi.cefore.rusi.budget.dto.response.ClassificationEconomiqueResponse;
import bi.cefore.rusi.budget.entity.ClassificationEconomique;
import bi.cefore.rusi.budget.mapper.ClassificationEconomiqueMapper;
import bi.cefore.rusi.budget.repository.ClassificationEconomiqueRepository;
import bi.cefore.rusi.budget.service.ClassificationEconomiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de classifications économiques (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ClassificationEconomiqueServiceImpl extends AbstractCrudService<ClassificationEconomique, ClassificationEconomiqueRequest, ClassificationEconomiqueResponse> implements ClassificationEconomiqueService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("classifications_economiques", "budget", "CLASSIFICATIONS_ECONOMIQUES")
            .search("code", "libelle", "typeClassification", "statut")
            .field("classificationParentId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("niveau", FieldType.INTEGER)
            .field("typeClassification", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("compteComptableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ClassificationEconomiqueServiceImpl(ClassificationEconomiqueRepository repository, ClassificationEconomiqueMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
