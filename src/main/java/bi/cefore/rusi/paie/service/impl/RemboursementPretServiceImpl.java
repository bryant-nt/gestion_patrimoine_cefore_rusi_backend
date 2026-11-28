// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.RemboursementPretRequest;
import bi.cefore.rusi.paie.dto.response.RemboursementPretResponse;
import bi.cefore.rusi.paie.entity.RemboursementPret;
import bi.cefore.rusi.paie.mapper.RemboursementPretMapper;
import bi.cefore.rusi.paie.repository.RemboursementPretRepository;
import bi.cefore.rusi.paie.service.RemboursementPretService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de remboursements prêts (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RemboursementPretServiceImpl extends AbstractCrudService<RemboursementPret, RemboursementPretRequest, RemboursementPretResponse> implements RemboursementPretService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("remboursements_prets", "paie", "REMBOURSEMENTS_PRETS")
            .entite("entiteId")
            .search("statut")
            .field("entiteId", FieldType.LONG)
            .field("pretId", FieldType.LONG)
            .field("periodePaieId", FieldType.LONG)
            .field("numeroEcheance", FieldType.INTEGER)
            .field("dateEcheance", FieldType.DATE)
            .field("montantCapital", FieldType.DECIMAL)
            .field("montantInteret", FieldType.DECIMAL)
            .field("montantPaye", FieldType.DECIMAL)
            .field("soldeRestant", FieldType.DECIMAL)
            .field("statut", FieldType.STRING)
            .field("datePaiement", FieldType.DATE)
            .field("paiementId", FieldType.LONG)
            .statutsVerrouilles("PAYE")
            .sensible()
            .build();

    public RemboursementPretServiceImpl(RemboursementPretRepository repository, RemboursementPretMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
