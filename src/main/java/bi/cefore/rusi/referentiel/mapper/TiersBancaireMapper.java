// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.TiersBancaireRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersBancaireResponse;
import bi.cefore.rusi.referentiel.entity.TiersBancaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.MasqueUtils;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour tiers bancaires.
 */
@Component
public class TiersBancaireMapper implements EntityMapper<TiersBancaire, TiersBancaireRequest, TiersBancaireResponse> {

    @Override
    public TiersBancaire toEntity(TiersBancaireRequest req) {
        TiersBancaire e = new TiersBancaire();
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getBanqueId() != null) {
            e.setBanqueId(req.getBanqueId());
        }
        if (req.getNomTitulaire() != null) {
            e.setNomTitulaire(req.getNomTitulaire());
        }
        if (req.getNumeroCompte() != null && !MasqueUtils.estMasque(req.getNumeroCompte())) {
            e.setNumeroCompte(req.getNumeroCompte());
        }
        if (req.getIban() != null && !MasqueUtils.estMasque(req.getIban())) {
            e.setIban(req.getIban());
        }
        if (req.getSwiftBic() != null) {
            e.setSwiftBic(req.getSwiftBic());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getEstPrincipal() != null) {
            e.setEstPrincipal(req.getEstPrincipal());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getNumeroMasque() != null) {
            e.setNumeroMasque(req.getNumeroMasque());
        }
        return e;
    }

    @Override
    public void updateEntity(TiersBancaire e, TiersBancaireRequest req) {
        e.setTiersId(req.getTiersId());
        e.setBanqueId(req.getBanqueId());
        if (req.getNomTitulaire() != null) {
            e.setNomTitulaire(req.getNomTitulaire());
        }
        if (req.getNumeroCompte() != null && !MasqueUtils.estMasque(req.getNumeroCompte())) {
            e.setNumeroCompte(req.getNumeroCompte());
        }
        if (req.getIban() != null && !MasqueUtils.estMasque(req.getIban())) {
            e.setIban(req.getIban());
        }
        e.setSwiftBic(req.getSwiftBic());
        e.setDeviseId(req.getDeviseId());
        if (req.getEstPrincipal() != null) {
            e.setEstPrincipal(req.getEstPrincipal());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setNumeroMasque(req.getNumeroMasque());
    }

    @Override
    public TiersBancaireResponse toResponse(TiersBancaire e) {
        TiersBancaireResponse r = new TiersBancaireResponse();
        r.setId(e.getId());
        r.setTiersId(e.getTiersId());
        r.setBanqueId(e.getBanqueId());
        r.setNomTitulaire(e.getNomTitulaire());
        r.setNumeroCompte(MasqueUtils.masquer(e.getNumeroCompte()));
        r.setIban(MasqueUtils.masquer(e.getIban()));
        r.setSwiftBic(e.getSwiftBic());
        r.setDeviseId(e.getDeviseId());
        r.setEstPrincipal(e.getEstPrincipal());
        r.setStatut(e.getStatut());
        r.setNumeroMasque(e.getNumeroMasque());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(TiersBancaire e) {
        return new OptionResponse(e.getId(), e.getNumeroCompte(), e.getNumeroCompte());
    }

    @Override
    public void applyDefaults(TiersBancaire e, AutoFillContext ctx) {
        if (e.getNumeroCompte() == null || e.getNumeroCompte().isBlank()) {
            e.setNumeroCompte(ctx.prochainNumero("tiers_bancaires"));
        }
    }

    @Override
    public String statutOf(TiersBancaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(TiersBancaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
