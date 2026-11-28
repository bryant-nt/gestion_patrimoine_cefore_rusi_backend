// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.DemandeCongeRequest;
import bi.cefore.rusi.rh.dto.response.DemandeCongeResponse;
import bi.cefore.rusi.rh.entity.DemandeConge;
import bi.cefore.rusi.rh.mapper.DemandeCongeMapper;
import bi.cefore.rusi.rh.repository.DemandeCongeRepository;
import bi.cefore.rusi.rh.service.DemandeCongeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de demandes congés (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DemandeCongeServiceImpl extends AbstractCrudService<DemandeConge, DemandeCongeRequest, DemandeCongeResponse> implements DemandeCongeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("demandes_conges", "rh", "DEMANDES_CONGES")
            .entite("entiteId")
            .search("numeroDemande", "typeConge", "adressePendantConge", "telephoneContact", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("congeId", FieldType.LONG)
            .field("numeroDemande", FieldType.STRING)
            .field("typeConge", FieldType.STRING)
            .field("dateDemande", FieldType.DATE)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("nombreJours", FieldType.DECIMAL)
            .field("motif", FieldType.STRING)
            .field("adressePendantConge", FieldType.STRING)
            .field("telephoneContact", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("soumisLe", FieldType.DATETIME)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .field("motifRejet", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("APPROUVEE")
            .sensible()
            .build();

    public DemandeCongeServiceImpl(DemandeCongeRepository repository, DemandeCongeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
