// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TiersFournisseurRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersFournisseurResponse;
import bi.cefore.rusi.referentiel.entity.TiersFournisseur;
import bi.cefore.rusi.referentiel.mapper.TiersFournisseurMapper;
import bi.cefore.rusi.referentiel.repository.TiersFournisseurRepository;
import bi.cefore.rusi.referentiel.service.CompteAuxiliaireService;
import bi.cefore.rusi.referentiel.service.TiersFournisseurService;
import java.util.Objects;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de tiers fournisseurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TiersFournisseurServiceImpl extends AbstractCrudService<TiersFournisseur, TiersFournisseurRequest, TiersFournisseurResponse> implements TiersFournisseurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("tiers_fournisseurs", "referentiel", "TIERS_FOURNISSEURS")
            .search("compteAuxiliaire", "numeroAgrement", "domaineActivite", "statutFournisseur")
            .field("tiersId", FieldType.LONG)
            .field("compteCollectifId", FieldType.LONG)
            .field("compteAuxiliaire", FieldType.STRING)
            .field("numeroAgrement", FieldType.STRING)
            .field("domaineActivite", FieldType.STRING)
            .field("delaiPaiementJours", FieldType.INTEGER)
            .field("plafondCredit", FieldType.DECIMAL)
            .field("statutFournisseur", FieldType.STRING)
            .build();

    private final CompteAuxiliaireService auxiliaires;

    public TiersFournisseurServiceImpl(TiersFournisseurRepository repository, TiersFournisseurMapper mapper, CrudSupport support, CompteAuxiliaireService auxiliaires) {
        super(repository, mapper, support, DESCRIPTOR);
        this.auxiliaires = auxiliaires;
    }

    /** Numéro auxiliaire attribué par le logiciel : compte collectif + 0, 1, 2… (ex. 4110). */
    @Override
    protected void beforeCreate(TiersFournisseur e, TiersFournisseurRequest req) {
        CompteAuxiliaireService.Attribution a = auxiliaires.attribuer(CompteAuxiliaireService.Role.FOURNISSEUR, e.getTiersId(), e.getCompteCollectifId());
        e.setCompteCollectifId(a.compteCollectifId());
        e.setCompteAuxiliaire(a.compteAuxiliaire());
    }

    @Override
    protected void afterCreate(TiersFournisseur e, TiersFournisseurRequest req) {
        auxiliaires.rafraichirTiers(e.getTiersId());
    }

    /** Changement de compte collectif : nouveau numéro sous le nouveau collectif. */
    @Override
    protected void beforeUpdate(TiersFournisseur e, TiersFournisseurRequest req) {
        java.util.Map<String, Object> avant = auxiliaires.etatEnregistre(CompteAuxiliaireService.Role.FOURNISSEUR, e.getId());
        Long ancienTiers = avant.get("tiers_id") == null ? null : ((Number) avant.get("tiers_id")).longValue();
        Long ancienColl = avant.get("compte_collectif_id") == null ? null : ((Number) avant.get("compte_collectif_id")).longValue();
        if (e.getCompteCollectifId() == null) {
            e.setCompteCollectifId(ancienColl);
        }
        if (e.getCompteAuxiliaire() == null || !Objects.equals(ancienColl, e.getCompteCollectifId()) || !Objects.equals(ancienTiers, e.getTiersId())) {
            auxiliaires.retirer(ancienTiers, ancienColl);
            CompteAuxiliaireService.Attribution a = auxiliaires.attribuer(CompteAuxiliaireService.Role.FOURNISSEUR, e.getTiersId(), e.getCompteCollectifId());
            e.setCompteCollectifId(a.compteCollectifId());
            e.setCompteAuxiliaire(a.compteAuxiliaire());
            auxiliaires.rafraichirTiers(ancienTiers);
        }
    }

    @Override
    protected void afterUpdate(TiersFournisseur e, TiersFournisseurRequest req) {
        auxiliaires.rafraichirTiers(e.getTiersId());
    }

    /** Restauration depuis la corbeille : le tiers retrouve un numéro auxiliaire. */
    @Override
    @org.springframework.transaction.annotation.Transactional
    public TiersFournisseurResponse restore(Long id) {
        TiersFournisseurResponse r = super.restore(id);
        TiersFournisseur e = getEntity(id);
        CompteAuxiliaireService.Attribution a = auxiliaires.attribuer(CompteAuxiliaireService.Role.FOURNISSEUR, e.getTiersId(), e.getCompteCollectifId());
        e.setCompteCollectifId(a.compteCollectifId());
        e.setCompteAuxiliaire(a.compteAuxiliaire());
        sauvegarder(e);
        auxiliaires.rafraichirTiers(e.getTiersId());
        r.setCompteCollectifId(a.compteCollectifId());
        r.setCompteAuxiliaire(a.compteAuxiliaire());
        return r;
    }

    @Override
    protected void beforeDelete(TiersFournisseur e) {
        super.beforeDelete(e);
        auxiliaires.retirer(e.getTiersId(), e.getCompteCollectifId());
        auxiliaires.rafraichirTiers(e.getTiersId());
    }
}
