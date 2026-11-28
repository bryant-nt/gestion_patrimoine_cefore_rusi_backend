// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.ReleveBancaireLigneRequest;
import bi.cefore.rusi.tresorerie.dto.response.ReleveBancaireLigneResponse;
import bi.cefore.rusi.tresorerie.entity.ReleveBancaireLigne;
import bi.cefore.rusi.tresorerie.mapper.ReleveBancaireLigneMapper;
import bi.cefore.rusi.tresorerie.repository.ReleveBancaireLigneRepository;
import bi.cefore.rusi.tresorerie.service.ReleveBancaireLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de relevés bancaires lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ReleveBancaireLigneServiceImpl extends AbstractCrudService<ReleveBancaireLigne, ReleveBancaireLigneRequest, ReleveBancaireLigneResponse> implements ReleveBancaireLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("releves_bancaires_lignes", "tresorerie", "RELEVES_BANCAIRES_LIGNES")
            .search("referenceBanque", "libelle", "empreinteOperation", "statutRapprochement")
            .field("releveBancaireId", FieldType.LONG)
            .field("numeroLigne", FieldType.INTEGER)
            .field("dateOperation", FieldType.DATE)
            .field("dateValeur", FieldType.DATE)
            .field("referenceBanque", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("debit", FieldType.DECIMAL)
            .field("credit", FieldType.DECIMAL)
            .field("solde", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("empreinteOperation", FieldType.STRING)
            .field("statutRapprochement", FieldType.STRING)
            .build();

    public ReleveBancaireLigneServiceImpl(ReleveBancaireLigneRepository repository, ReleveBancaireLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
