// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.CorrespondanceCompteRubriqueRequest;
import bi.cefore.rusi.comptabilite.dto.response.CorrespondanceCompteRubriqueResponse;
import bi.cefore.rusi.comptabilite.entity.CorrespondanceCompteRubrique;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour correspondances comptes rubriques.
 */
@Component
public class CorrespondanceCompteRubriqueMapper implements EntityMapper<CorrespondanceCompteRubrique, CorrespondanceCompteRubriqueRequest, CorrespondanceCompteRubriqueResponse> {

    @Override
    public CorrespondanceCompteRubrique toEntity(CorrespondanceCompteRubriqueRequest req) {
        CorrespondanceCompteRubrique e = new CorrespondanceCompteRubrique();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getTypeRubrique() != null) {
            e.setTypeRubrique(req.getTypeRubrique());
        }
        if (req.getCodeRubrique() != null) {
            e.setCodeRubrique(req.getCodeRubrique());
        }
        if (req.getLibelleRubrique() != null) {
            e.setLibelleRubrique(req.getLibelleRubrique());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(CorrespondanceCompteRubrique e, CorrespondanceCompteRubriqueRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getTypeRubrique() != null) {
            e.setTypeRubrique(req.getTypeRubrique());
        }
        if (req.getCodeRubrique() != null) {
            e.setCodeRubrique(req.getCodeRubrique());
        }
        e.setLibelleRubrique(req.getLibelleRubrique());
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        e.setSens(req.getSens());
        e.setDateDebut(req.getDateDebut());
        e.setDateFin(req.getDateFin());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public CorrespondanceCompteRubriqueResponse toResponse(CorrespondanceCompteRubrique e) {
        CorrespondanceCompteRubriqueResponse r = new CorrespondanceCompteRubriqueResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setTypeRubrique(e.getTypeRubrique());
        r.setCodeRubrique(e.getCodeRubrique());
        r.setLibelleRubrique(e.getLibelleRubrique());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setSens(e.getSens());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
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
    public OptionResponse toOption(CorrespondanceCompteRubrique e) {
        return new OptionResponse(e.getId(), null, e.getTypeRubrique());
    }

    @Override
    public void applyDefaults(CorrespondanceCompteRubrique e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(CorrespondanceCompteRubrique e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(CorrespondanceCompteRubrique e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(CorrespondanceCompteRubrique e) {
        return e.getEntiteId();
    }
}
