// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.ModePaiementRequest;
import bi.cefore.rusi.referentiel.dto.response.ModePaiementResponse;
import bi.cefore.rusi.referentiel.entity.ModePaiement;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour modes paiement.
 */
@Component
public class ModePaiementMapper implements EntityMapper<ModePaiement, ModePaiementRequest, ModePaiementResponse> {

    @Override
    public ModePaiement toEntity(ModePaiementRequest req) {
        ModePaiement e = new ModePaiement();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getExigeReference() != null) {
            e.setExigeReference(req.getExigeReference());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(ModePaiement e, ModePaiementRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getExigeReference() != null) {
            e.setExigeReference(req.getExigeReference());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public ModePaiementResponse toResponse(ModePaiement e) {
        ModePaiementResponse r = new ModePaiementResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setExigeReference(e.getExigeReference());
        r.setStatut(e.getStatut());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ModePaiement e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ModePaiement e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(ModePaiement e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ModePaiement e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
