// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.DossierPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.DossierPersonnelResponse;
import bi.cefore.rusi.rh.entity.DossierPersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour dossiers personnel.
 */
@Component
public class DossierPersonnelMapper implements EntityMapper<DossierPersonnel, DossierPersonnelRequest, DossierPersonnelResponse> {

    @Override
    public DossierPersonnel toEntity(DossierPersonnelRequest req) {
        DossierPersonnel e = new DossierPersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getNumeroDossier() != null) {
            e.setNumeroDossier(req.getNumeroDossier());
        }
        if (req.getDateOuverture() != null) {
            e.setDateOuverture(req.getDateOuverture());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getEmplacementPhysique() != null) {
            e.setEmplacementPhysique(req.getEmplacementPhysique());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        return e;
    }

    @Override
    public void updateEntity(DossierPersonnel e, DossierPersonnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getNumeroDossier() != null) {
            e.setNumeroDossier(req.getNumeroDossier());
        }
        if (req.getDateOuverture() != null) {
            e.setDateOuverture(req.getDateOuverture());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setEmplacementPhysique(req.getEmplacementPhysique());
        e.setObservations(req.getObservations());
        e.setResponsableId(req.getResponsableId());
    }

    @Override
    public DossierPersonnelResponse toResponse(DossierPersonnel e) {
        DossierPersonnelResponse r = new DossierPersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setNumeroDossier(e.getNumeroDossier());
        r.setDateOuverture(e.getDateOuverture());
        r.setStatut(e.getStatut());
        r.setEmplacementPhysique(e.getEmplacementPhysique());
        r.setObservations(e.getObservations());
        r.setResponsableId(e.getResponsableId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(DossierPersonnel e) {
        return new OptionResponse(e.getId(), e.getNumeroDossier(), e.getNumeroDossier());
    }

    @Override
    public void applyDefaults(DossierPersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getNumeroDossier() == null || e.getNumeroDossier().isBlank()) {
            e.setNumeroDossier(ctx.prochainNumero("dossiers_personnel"));
        }
    }

    @Override
    public String statutOf(DossierPersonnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(DossierPersonnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "OUVERT";
    }

    @Override
    public Long entiteOf(DossierPersonnel e) {
        return e.getEntiteId();
    }
}
