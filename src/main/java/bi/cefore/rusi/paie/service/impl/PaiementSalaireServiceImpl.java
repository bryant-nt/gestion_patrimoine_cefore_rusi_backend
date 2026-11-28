// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.PaiementSalaireRequest;
import bi.cefore.rusi.paie.dto.response.PaiementSalaireResponse;
import bi.cefore.rusi.paie.entity.PaiementSalaire;
import bi.cefore.rusi.paie.mapper.PaiementSalaireMapper;
import bi.cefore.rusi.paie.repository.PaiementSalaireRepository;
import bi.cefore.rusi.paie.service.PaiementSalaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de paiements salaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PaiementSalaireServiceImpl extends AbstractCrudService<PaiementSalaire, PaiementSalaireRequest, PaiementSalaireResponse> implements PaiementSalaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("paiements_salaires", "paie", "PAIEMENTS_SALAIRES")
            .entite("entiteId")
            .search("numeroPaiement", "referenceTransaction", "statut")
            .field("entiteId", FieldType.LONG)
            .field("bulletinPaieId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("numeroPaiement", FieldType.STRING)
            .field("datePaiement", FieldType.DATE)
            .field("montantAPayer", FieldType.DECIMAL)
            .field("montantPaye", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("modePaiementId", FieldType.LONG)
            .field("compteBancaireId", FieldType.LONG)
            .field("referenceTransaction", FieldType.STRING)
            .field("paiementTresorerieId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("executePar", FieldType.LONG)
            .field("confirmePar", FieldType.LONG)
            .field("dateConfirmation", FieldType.DATETIME)
            .statutsVerrouilles("PAYE")
            .sensible()
            .build();

    public PaiementSalaireServiceImpl(PaiementSalaireRepository repository, PaiementSalaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
