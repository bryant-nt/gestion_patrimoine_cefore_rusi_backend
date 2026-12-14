// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TiersClientRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersClientResponse;
import bi.cefore.rusi.referentiel.entity.TiersClient;
import bi.cefore.rusi.referentiel.mapper.TiersClientMapper;
import bi.cefore.rusi.referentiel.repository.TiersClientRepository;
import bi.cefore.rusi.referentiel.service.CompteAuxiliaireService;
import bi.cefore.rusi.referentiel.service.TiersClientService;
import java.util.Objects;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de tiers clients (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TiersClientServiceImpl extends AbstractCrudService<TiersClient, TiersClientRequest, TiersClientResponse> implements TiersClientService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("tiers_clients", "referentiel", "TIERS_CLIENTS")
            .search("compteAuxiliaire", "codeClient", "conditionsPaiement", "statutClient")
            .field("tiersId", FieldType.LONG)
            .field("compteCollectifId", FieldType.LONG)
            .field("compteAuxiliaire", FieldType.STRING)
            .field("codeClient", FieldType.STRING)
            .field("limiteCredit", FieldType.DECIMAL)
            .field("conditionsPaiement", FieldType.STRING)
            .field("soldeInitial", FieldType.DECIMAL)
            .field("statutClient", FieldType.STRING)
            .build();

    private final CompteAuxiliaireService auxiliaires;

    public TiersClientServiceImpl(TiersClientRepository repository, TiersClientMapper mapper, CrudSupport support, CompteAuxiliaireService auxiliaires) {
        super(repository, mapper, support, DESCRIPTOR);
        this.auxiliaires = auxiliaires;
    }

    /** Numéro auxiliaire attribué par le logiciel : compte collectif + 0, 1, 2… (ex. 4110). */
    @Override
    protected void beforeCreate(TiersClient e, TiersClientRequest req) {
        CompteAuxiliaireService.Attribution a = auxiliaires.attribuer(CompteAuxiliaireService.Role.CLIENT, e.getTiersId(), e.getCompteCollectifId());
        e.setCompteCollectifId(a.compteCollectifId());
        e.setCompteAuxiliaire(a.compteAuxiliaire());
    }

    @Override
    protected void afterCreate(TiersClient e, TiersClientRequest req) {
        auxiliaires.rafraichirTiers(e.getTiersId());
    }

    /** Changement de compte collectif : nouveau numéro sous le nouveau collectif. */
    @Override
    protected void beforeUpdate(TiersClient e, TiersClientRequest req) {
        java.util.Map<String, Object> avant = auxiliaires.etatEnregistre(CompteAuxiliaireService.Role.CLIENT, e.getId());
        Long ancienTiers = avant.get("tiers_id") == null ? null : ((Number) avant.get("tiers_id")).longValue();
        Long ancienColl = avant.get("compte_collectif_id") == null ? null : ((Number) avant.get("compte_collectif_id")).longValue();
        if (e.getCompteCollectifId() == null) {
            e.setCompteCollectifId(ancienColl);
        }
        if (e.getCompteAuxiliaire() == null || !Objects.equals(ancienColl, e.getCompteCollectifId()) || !Objects.equals(ancienTiers, e.getTiersId())) {
            auxiliaires.retirer(ancienTiers, ancienColl);
            CompteAuxiliaireService.Attribution a = auxiliaires.attribuer(CompteAuxiliaireService.Role.CLIENT, e.getTiersId(), e.getCompteCollectifId());
            e.setCompteCollectifId(a.compteCollectifId());
            e.setCompteAuxiliaire(a.compteAuxiliaire());
            auxiliaires.rafraichirTiers(ancienTiers);
        }
    }

    @Override
    protected void afterUpdate(TiersClient e, TiersClientRequest req) {
        auxiliaires.rafraichirTiers(e.getTiersId());
    }

    /** Restauration depuis la corbeille : le tiers retrouve un numéro auxiliaire. */
    @Override
    @org.springframework.transaction.annotation.Transactional
    public TiersClientResponse restore(Long id) {
        TiersClientResponse r = super.restore(id);
        TiersClient e = getEntity(id);
        CompteAuxiliaireService.Attribution a = auxiliaires.attribuer(CompteAuxiliaireService.Role.CLIENT, e.getTiersId(), e.getCompteCollectifId());
        e.setCompteCollectifId(a.compteCollectifId());
        e.setCompteAuxiliaire(a.compteAuxiliaire());
        sauvegarder(e);
        auxiliaires.rafraichirTiers(e.getTiersId());
        r.setCompteCollectifId(a.compteCollectifId());
        r.setCompteAuxiliaire(a.compteAuxiliaire());
        return r;
    }

    @Override
    protected void beforeDelete(TiersClient e) {
        super.beforeDelete(e);
        auxiliaires.retirer(e.getTiersId(), e.getCompteCollectifId());
        auxiliaires.rafraichirTiers(e.getTiersId());
    }
}
