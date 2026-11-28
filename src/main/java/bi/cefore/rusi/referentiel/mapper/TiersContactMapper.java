// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.TiersContactRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersContactResponse;
import bi.cefore.rusi.referentiel.entity.TiersContact;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour tiers contacts.
 */
@Component
public class TiersContactMapper implements EntityMapper<TiersContact, TiersContactRequest, TiersContactResponse> {

    @Override
    public TiersContact toEntity(TiersContactRequest req) {
        TiersContact e = new TiersContact();
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getFonction() != null) {
            e.setFonction(req.getFonction());
        }
        if (req.getTelephone() != null) {
            e.setTelephone(req.getTelephone());
        }
        if (req.getEmail() != null) {
            e.setEmail(req.getEmail());
        }
        if (req.getEstPrincipal() != null) {
            e.setEstPrincipal(req.getEstPrincipal());
        }
        return e;
    }

    @Override
    public void updateEntity(TiersContact e, TiersContactRequest req) {
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        e.setFonction(req.getFonction());
        e.setTelephone(req.getTelephone());
        e.setEmail(req.getEmail());
        if (req.getEstPrincipal() != null) {
            e.setEstPrincipal(req.getEstPrincipal());
        }
    }

    @Override
    public TiersContactResponse toResponse(TiersContact e) {
        TiersContactResponse r = new TiersContactResponse();
        r.setId(e.getId());
        r.setTiersId(e.getTiersId());
        r.setNom(e.getNom());
        r.setFonction(e.getFonction());
        r.setTelephone(e.getTelephone());
        r.setEmail(e.getEmail());
        r.setEstPrincipal(e.getEstPrincipal());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(TiersContact e) {
        return new OptionResponse(e.getId(), null, e.getNom());
    }

    @Override
    public void applyDefaults(TiersContact e, AutoFillContext ctx) {

    }
}
