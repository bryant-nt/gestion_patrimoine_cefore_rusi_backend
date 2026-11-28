// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.AvanceRequest;
import bi.cefore.rusi.tresorerie.dto.response.AvanceResponse;
import bi.cefore.rusi.tresorerie.entity.Avance;
import bi.cefore.rusi.tresorerie.mapper.AvanceMapper;
import bi.cefore.rusi.tresorerie.repository.AvanceRepository;
import bi.cefore.rusi.tresorerie.service.AvanceService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de avances (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AvanceServiceImpl extends AbstractCrudService<Avance, AvanceRequest, AvanceResponse> implements AvanceService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("avances", "tresorerie", "AVANCES")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroAvance", "objet", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("beneficiaireId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("numeroAvance", FieldType.STRING)
            .field("dateAvance", FieldType.DATE)
            .field("dateEcheanceJustification", FieldType.DATE)
            .field("objet", FieldType.STRING)
            .field("montantAccorde", FieldType.DECIMAL)
            .field("montantJustifie", FieldType.DECIMAL)
            .field("montantRembourse", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("modePaiementId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("accordePar", FieldType.LONG)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public AvanceServiceImpl(AvanceRepository repository, AvanceMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
