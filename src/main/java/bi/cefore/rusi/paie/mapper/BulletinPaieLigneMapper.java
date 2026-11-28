// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.BulletinPaieLigneRequest;
import bi.cefore.rusi.paie.dto.response.BulletinPaieLigneResponse;
import bi.cefore.rusi.paie.entity.BulletinPaieLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour bulletins paie lignes.
 */
@Component
public class BulletinPaieLigneMapper implements EntityMapper<BulletinPaieLigne, BulletinPaieLigneRequest, BulletinPaieLigneResponse> {

    @Override
    public BulletinPaieLigne toEntity(BulletinPaieLigneRequest req) {
        BulletinPaieLigne e = new BulletinPaieLigne();
        if (req.getBulletinPaieId() != null) {
            e.setBulletinPaieId(req.getBulletinPaieId());
        }
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getCodeRubrique() != null) {
            e.setCodeRubrique(req.getCodeRubrique());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getNature() != null) {
            e.setNature(req.getNature());
        }
        if (req.getBaseCalcul() != null) {
            e.setBaseCalcul(req.getBaseCalcul());
        }
        if (req.getTaux() != null) {
            e.setTaux(req.getTaux());
        }
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        return e;
    }

    @Override
    public void updateEntity(BulletinPaieLigne e, BulletinPaieLigneRequest req) {
        if (req.getBulletinPaieId() != null) {
            e.setBulletinPaieId(req.getBulletinPaieId());
        }
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getCodeRubrique() != null) {
            e.setCodeRubrique(req.getCodeRubrique());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getNature() != null) {
            e.setNature(req.getNature());
        }
        if (req.getBaseCalcul() != null) {
            e.setBaseCalcul(req.getBaseCalcul());
        }
        e.setTaux(req.getTaux());
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
    }

    @Override
    public BulletinPaieLigneResponse toResponse(BulletinPaieLigne e) {
        BulletinPaieLigneResponse r = new BulletinPaieLigneResponse();
        r.setId(e.getId());
        r.setBulletinPaieId(e.getBulletinPaieId());
        r.setRubriqueId(e.getRubriqueId());
        r.setCodeRubrique(e.getCodeRubrique());
        r.setLibelle(e.getLibelle());
        r.setNature(e.getNature());
        r.setBaseCalcul(e.getBaseCalcul());
        r.setTaux(e.getTaux());
        r.setQuantite(e.getQuantite());
        r.setMontant(e.getMontant());
        r.setOrdreAffichage(e.getOrdreAffichage());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(BulletinPaieLigne e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(BulletinPaieLigne e, AutoFillContext ctx) {

    }
}
