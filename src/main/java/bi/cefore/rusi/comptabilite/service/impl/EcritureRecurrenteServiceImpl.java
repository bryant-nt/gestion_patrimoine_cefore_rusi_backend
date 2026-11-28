// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.EcritureRecurrenteRequest;
import bi.cefore.rusi.comptabilite.dto.response.EcritureRecurrenteResponse;
import bi.cefore.rusi.comptabilite.entity.EcritureRecurrente;
import bi.cefore.rusi.comptabilite.mapper.EcritureRecurrenteMapper;
import bi.cefore.rusi.comptabilite.repository.EcritureRecurrenteRepository;
import bi.cefore.rusi.comptabilite.service.EcritureRecurrenteService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de écritures récurrentes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EcritureRecurrenteServiceImpl extends AbstractCrudService<EcritureRecurrente, EcritureRecurrenteRequest, EcritureRecurrenteResponse> implements EcritureRecurrenteService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("ecritures_recurrentes", "comptabilite", "ECRITURES_RECURRENTES")
            .entite("entiteId")
            .search("code", "libelle", "periodicite", "statut")
            .field("entiteId", FieldType.LONG)
            .field("modeleEcritureId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("periodicite", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("prochaineExecution", FieldType.DATE)
            .field("derniereExecution", FieldType.DATETIME)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public EcritureRecurrenteServiceImpl(EcritureRecurrenteRepository repository, EcritureRecurrenteMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
