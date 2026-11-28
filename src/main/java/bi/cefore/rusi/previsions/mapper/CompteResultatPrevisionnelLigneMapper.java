// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.CompteResultatPrevisionnelLigneRequest;
import bi.cefore.rusi.previsions.dto.response.CompteResultatPrevisionnelLigneResponse;
import bi.cefore.rusi.previsions.entity.CompteResultatPrevisionnelLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour comptes résultat prévisionnels lignes.
 */
@Component
public class CompteResultatPrevisionnelLigneMapper implements EntityMapper<CompteResultatPrevisionnelLigne, CompteResultatPrevisionnelLigneRequest, CompteResultatPrevisionnelLigneResponse> {

    @Override
    public CompteResultatPrevisionnelLigne toEntity(CompteResultatPrevisionnelLigneRequest req) {
        CompteResultatPrevisionnelLigne e = new CompteResultatPrevisionnelLigne();
        if (req.getCompteResultatPrevisionnelId() != null) {
            e.setCompteResultatPrevisionnelId(req.getCompteResultatPrevisionnelId());
        }
        if (req.getRubriqueResultatId() != null) {
            e.setRubriqueResultatId(req.getRubriqueResultatId());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeLigne() != null) {
            e.setTypeLigne(req.getTypeLigne());
        }
        if (req.getMontantPrevisionnel() != null) {
            e.setMontantPrevisionnel(req.getMontantPrevisionnel());
        }
        if (req.getMontantRealise() != null) {
            e.setMontantRealise(req.getMontantRealise());
        }
        if (req.getEcart() != null) {
            e.setEcart(req.getEcart());
        }
        if (req.getPeriode() != null) {
            e.setPeriode(req.getPeriode());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        return e;
    }

    @Override
    public void updateEntity(CompteResultatPrevisionnelLigne e, CompteResultatPrevisionnelLigneRequest req) {
        if (req.getCompteResultatPrevisionnelId() != null) {
            e.setCompteResultatPrevisionnelId(req.getCompteResultatPrevisionnelId());
        }
        if (req.getRubriqueResultatId() != null) {
            e.setRubriqueResultatId(req.getRubriqueResultatId());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeLigne() != null) {
            e.setTypeLigne(req.getTypeLigne());
        }
        if (req.getMontantPrevisionnel() != null) {
            e.setMontantPrevisionnel(req.getMontantPrevisionnel());
        }
        if (req.getMontantRealise() != null) {
            e.setMontantRealise(req.getMontantRealise());
        }
        if (req.getEcart() != null) {
            e.setEcart(req.getEcart());
        }
        e.setPeriode(req.getPeriode());
        e.setObservation(req.getObservation());
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
    }

    @Override
    public CompteResultatPrevisionnelLigneResponse toResponse(CompteResultatPrevisionnelLigne e) {
        CompteResultatPrevisionnelLigneResponse r = new CompteResultatPrevisionnelLigneResponse();
        r.setId(e.getId());
        r.setCompteResultatPrevisionnelId(e.getCompteResultatPrevisionnelId());
        r.setRubriqueResultatId(e.getRubriqueResultatId());
        r.setLibelle(e.getLibelle());
        r.setTypeLigne(e.getTypeLigne());
        r.setMontantPrevisionnel(e.getMontantPrevisionnel());
        r.setMontantRealise(e.getMontantRealise());
        r.setEcart(e.getEcart());
        r.setPeriode(e.getPeriode());
        r.setObservation(e.getObservation());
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
    public OptionResponse toOption(CompteResultatPrevisionnelLigne e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(CompteResultatPrevisionnelLigne e, AutoFillContext ctx) {

    }
}
