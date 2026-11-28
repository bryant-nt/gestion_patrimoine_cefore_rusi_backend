// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.OrdrePaiementLigneRequest;
import bi.cefore.rusi.tresorerie.dto.response.OrdrePaiementLigneResponse;
import bi.cefore.rusi.tresorerie.entity.OrdrePaiementLigne;
import bi.cefore.rusi.tresorerie.mapper.OrdrePaiementLigneMapper;
import bi.cefore.rusi.tresorerie.repository.OrdrePaiementLigneRepository;
import bi.cefore.rusi.tresorerie.service.OrdrePaiementLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de ordres paiement lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class OrdrePaiementLigneServiceImpl extends AbstractCrudService<OrdrePaiementLigne, OrdrePaiementLigneRequest, OrdrePaiementLigneResponse> implements OrdrePaiementLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("ordres_paiement_lignes", "tresorerie", "ORDRES_PAIEMENT_LIGNES")
            .search("libelle", "reference")
            .field("ordrePaiementId", FieldType.LONG)
            .field("tiersId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("libelle", FieldType.STRING)
            .field("montant", FieldType.DECIMAL)
            .field("reference", FieldType.STRING)
            .field("ordreLigne", FieldType.INTEGER)
            .build();

    public OrdrePaiementLigneServiceImpl(OrdrePaiementLigneRepository repository, OrdrePaiementLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
