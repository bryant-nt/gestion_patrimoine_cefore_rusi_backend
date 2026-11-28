// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.ContratTravailRequest;
import bi.cefore.rusi.rh.dto.response.ContratTravailResponse;
import bi.cefore.rusi.rh.entity.ContratTravail;
import bi.cefore.rusi.rh.mapper.ContratTravailMapper;
import bi.cefore.rusi.rh.repository.ContratTravailRepository;
import bi.cefore.rusi.rh.service.ContratTravailService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de contrats travail (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ContratTravailServiceImpl extends AbstractCrudService<ContratTravail, ContratTravailRequest, ContratTravailResponse> implements ContratTravailService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("contrats_travail", "rh", "CONTRATS_TRAVAIL")
            .entite("entiteId")
            .search("numeroContrat", "lieuTravail", "statut", "fichierContrat")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("typeContratId", FieldType.LONG)
            .field("numeroContrat", FieldType.STRING)
            .field("dateSignature", FieldType.DATE)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("dureeMois", FieldType.INTEGER)
            .field("deviseId", FieldType.LONG)
            .field("objetContrat", FieldType.STRING)
            .field("lieuTravail", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("fichierContrat", FieldType.STRING)
            .field("signeParEmployeur", FieldType.BOOLEAN)
            .field("signeParEmploye", FieldType.BOOLEAN)
            .field("creePar", FieldType.LONG)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .statutsVerrouilles("TERMINE")
            .sensible()
            .build();

    public ContratTravailServiceImpl(ContratTravailRepository repository, ContratTravailMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
