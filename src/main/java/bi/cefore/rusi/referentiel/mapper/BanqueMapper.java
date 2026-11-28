// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.BanqueRequest;
import bi.cefore.rusi.referentiel.dto.response.BanqueResponse;
import bi.cefore.rusi.referentiel.entity.Banque;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour banques.
 */
@Component
public class BanqueMapper implements EntityMapper<Banque, BanqueRequest, BanqueResponse> {

    @Override
    public Banque toEntity(BanqueRequest req) {
        Banque e = new Banque();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getPays() != null) {
            e.setPays(req.getPays());
        }
        if (req.getAdresse() != null) {
            e.setAdresse(req.getAdresse());
        }
        if (req.getTelephone() != null) {
            e.setTelephone(req.getTelephone());
        }
        if (req.getEmail() != null) {
            e.setEmail(req.getEmail());
        }
        if (req.getSwiftBic() != null) {
            e.setSwiftBic(req.getSwiftBic());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(Banque e, BanqueRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        e.setPays(req.getPays());
        e.setAdresse(req.getAdresse());
        e.setTelephone(req.getTelephone());
        e.setEmail(req.getEmail());
        e.setSwiftBic(req.getSwiftBic());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public BanqueResponse toResponse(Banque e) {
        BanqueResponse r = new BanqueResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setNom(e.getNom());
        r.setPays(e.getPays());
        r.setAdresse(e.getAdresse());
        r.setTelephone(e.getTelephone());
        r.setEmail(e.getEmail());
        r.setSwiftBic(e.getSwiftBic());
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
    public OptionResponse toOption(Banque e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getNom());
    }

    @Override
    public void applyDefaults(Banque e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(Banque e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Banque e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
