// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.service.impl;

import bi.cefore.rusi.patrimoine.dto.request.MaintenanceImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.MaintenanceImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.MaintenanceImmobilisation;
import bi.cefore.rusi.patrimoine.mapper.MaintenanceImmobilisationMapper;
import bi.cefore.rusi.patrimoine.repository.MaintenanceImmobilisationRepository;
import bi.cefore.rusi.patrimoine.service.MaintenanceImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de maintenances immobilisations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class MaintenanceImmobilisationServiceImpl extends AbstractCrudService<MaintenanceImmobilisation, MaintenanceImmobilisationRequest, MaintenanceImmobilisationResponse> implements MaintenanceImmobilisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("maintenances_immobilisations", "patrimoine", "MAINTENANCES_IMMOBILISATIONS")
            .entite("entiteId")
            .search("numeroMaintenance", "typeMaintenance", "technicien", "statut")
            .field("entiteId", FieldType.LONG)
            .field("immobilisationId", FieldType.LONG)
            .field("fournisseurId", FieldType.LONG)
            .field("numeroMaintenance", FieldType.STRING)
            .field("typeMaintenance", FieldType.STRING)
            .field("dateDemande", FieldType.DATE)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("descriptionProbleme", FieldType.STRING)
            .field("travauxEffectues", FieldType.STRING)
            .field("coutMaintenance", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("responsableId", FieldType.LONG)
            .field("technicien", FieldType.STRING)
            .field("prochaineMaintenance", FieldType.DATE)
            .field("pieceComptableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public MaintenanceImmobilisationServiceImpl(MaintenanceImmobilisationRepository repository, MaintenanceImmobilisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
