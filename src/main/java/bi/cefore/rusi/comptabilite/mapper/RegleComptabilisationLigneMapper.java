// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.RegleComptabilisationLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.RegleComptabilisationLigneResponse;
import bi.cefore.rusi.comptabilite.entity.RegleComptabilisationLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour règles comptabilisation lignes.
 */
@Component
public class RegleComptabilisationLigneMapper implements EntityMapper<RegleComptabilisationLigne, RegleComptabilisationLigneRequest, RegleComptabilisationLigneResponse> {

    @Override
    public RegleComptabilisationLigne toEntity(RegleComptabilisationLigneRequest req) {
        RegleComptabilisationLigne e = new RegleComptabilisationLigne();
        if (req.getRegleComptabilisationId() != null) {
            e.setRegleComptabilisationId(req.getRegleComptabilisationId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        if (req.getSourceMontant() != null) {
            e.setSourceMontant(req.getSourceMontant());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getUtiliseCompteTiers() != null) {
            e.setUtiliseCompteTiers(req.getUtiliseCompteTiers());
        }
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
        return e;
    }

    @Override
    public void updateEntity(RegleComptabilisationLigne e, RegleComptabilisationLigneRequest req) {
        if (req.getRegleComptabilisationId() != null) {
            e.setRegleComptabilisationId(req.getRegleComptabilisationId());
        }
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        if (req.getSourceMontant() != null) {
            e.setSourceMontant(req.getSourceMontant());
        }
        e.setLibelle(req.getLibelle());
        if (req.getUtiliseCompteTiers() != null) {
            e.setUtiliseCompteTiers(req.getUtiliseCompteTiers());
        }
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
    }

    @Override
    public RegleComptabilisationLigneResponse toResponse(RegleComptabilisationLigne e) {
        RegleComptabilisationLigneResponse r = new RegleComptabilisationLigneResponse();
        r.setId(e.getId());
        r.setRegleComptabilisationId(e.getRegleComptabilisationId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setSens(e.getSens());
        r.setSourceMontant(e.getSourceMontant());
        r.setLibelle(e.getLibelle());
        r.setUtiliseCompteTiers(e.getUtiliseCompteTiers());
        r.setOrdreLigne(e.getOrdreLigne());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RegleComptabilisationLigne e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(RegleComptabilisationLigne e, AutoFillContext ctx) {

    }
}
