// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.BilanPrevisionnelLigneRequest;
import bi.cefore.rusi.previsions.dto.response.BilanPrevisionnelLigneResponse;
import bi.cefore.rusi.previsions.entity.BilanPrevisionnelLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour bilans prévisionnels lignes.
 */
@Component
public class BilanPrevisionnelLigneMapper implements EntityMapper<BilanPrevisionnelLigne, BilanPrevisionnelLigneRequest, BilanPrevisionnelLigneResponse> {

    @Override
    public BilanPrevisionnelLigne toEntity(BilanPrevisionnelLigneRequest req) {
        BilanPrevisionnelLigne e = new BilanPrevisionnelLigne();
        if (req.getBilanPrevisionnelId() != null) {
            e.setBilanPrevisionnelId(req.getBilanPrevisionnelId());
        }
        if (req.getRubriqueBilanId() != null) {
            e.setRubriqueBilanId(req.getRubriqueBilanId());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypePoste() != null) {
            e.setTypePoste(req.getTypePoste());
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
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        return e;
    }

    @Override
    public void updateEntity(BilanPrevisionnelLigne e, BilanPrevisionnelLigneRequest req) {
        if (req.getBilanPrevisionnelId() != null) {
            e.setBilanPrevisionnelId(req.getBilanPrevisionnelId());
        }
        if (req.getRubriqueBilanId() != null) {
            e.setRubriqueBilanId(req.getRubriqueBilanId());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypePoste() != null) {
            e.setTypePoste(req.getTypePoste());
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
        e.setObservation(req.getObservation());
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
    }

    @Override
    public BilanPrevisionnelLigneResponse toResponse(BilanPrevisionnelLigne e) {
        BilanPrevisionnelLigneResponse r = new BilanPrevisionnelLigneResponse();
        r.setId(e.getId());
        r.setBilanPrevisionnelId(e.getBilanPrevisionnelId());
        r.setRubriqueBilanId(e.getRubriqueBilanId());
        r.setLibelle(e.getLibelle());
        r.setTypePoste(e.getTypePoste());
        r.setMontantPrevisionnel(e.getMontantPrevisionnel());
        r.setMontantRealise(e.getMontantRealise());
        r.setEcart(e.getEcart());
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
    public OptionResponse toOption(BilanPrevisionnelLigne e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(BilanPrevisionnelLigne e, AutoFillContext ctx) {

    }
}
