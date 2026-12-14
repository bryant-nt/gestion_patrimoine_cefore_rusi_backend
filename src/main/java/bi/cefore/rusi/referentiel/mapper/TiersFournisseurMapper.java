// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.TiersFournisseurRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersFournisseurResponse;
import bi.cefore.rusi.referentiel.entity.TiersFournisseur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour tiers fournisseurs.
 */
@Component
public class TiersFournisseurMapper implements EntityMapper<TiersFournisseur, TiersFournisseurRequest, TiersFournisseurResponse> {

    @Override
    public TiersFournisseur toEntity(TiersFournisseurRequest req) {
        TiersFournisseur e = new TiersFournisseur();
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getCompteCollectifId() != null) {
            e.setCompteCollectifId(req.getCompteCollectifId());
        }
        if (req.getNumeroAgrement() != null) {
            e.setNumeroAgrement(req.getNumeroAgrement());
        }
        if (req.getDomaineActivite() != null) {
            e.setDomaineActivite(req.getDomaineActivite());
        }
        if (req.getDelaiPaiementJours() != null) {
            e.setDelaiPaiementJours(req.getDelaiPaiementJours());
        }
        if (req.getPlafondCredit() != null) {
            e.setPlafondCredit(req.getPlafondCredit());
        }
        if (req.getStatutFournisseur() != null) {
            e.setStatutFournisseur(req.getStatutFournisseur());
        }
        return e;
    }

    @Override
    public void updateEntity(TiersFournisseur e, TiersFournisseurRequest req) {
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getCompteCollectifId() != null) {
            e.setCompteCollectifId(req.getCompteCollectifId());
        }
        e.setNumeroAgrement(req.getNumeroAgrement());
        e.setDomaineActivite(req.getDomaineActivite());
        if (req.getDelaiPaiementJours() != null) {
            e.setDelaiPaiementJours(req.getDelaiPaiementJours());
        }
        e.setPlafondCredit(req.getPlafondCredit());
        if (req.getStatutFournisseur() != null) {
            e.setStatutFournisseur(req.getStatutFournisseur());
        }
    }

    @Override
    public TiersFournisseurResponse toResponse(TiersFournisseur e) {
        TiersFournisseurResponse r = new TiersFournisseurResponse();
        r.setId(e.getId());
        r.setTiersId(e.getTiersId());
        r.setCompteCollectifId(e.getCompteCollectifId());
        r.setCompteAuxiliaire(e.getCompteAuxiliaire());
        r.setNumeroAgrement(e.getNumeroAgrement());
        r.setDomaineActivite(e.getDomaineActivite());
        r.setDelaiPaiementJours(e.getDelaiPaiementJours());
        r.setPlafondCredit(e.getPlafondCredit());
        r.setStatutFournisseur(e.getStatutFournisseur());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(TiersFournisseur e) {
        return new OptionResponse(e.getId(), e.getNumeroAgrement(), e.getNumeroAgrement());
    }

    @Override
    public void applyDefaults(TiersFournisseur e, AutoFillContext ctx) {

    }
}
