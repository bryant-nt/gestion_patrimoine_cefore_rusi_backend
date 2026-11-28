// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.FormationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.FormationPersonnelResponse;
import bi.cefore.rusi.rh.entity.FormationPersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour formations personnel.
 */
@Component
public class FormationPersonnelMapper implements EntityMapper<FormationPersonnel, FormationPersonnelRequest, FormationPersonnelResponse> {

    @Override
    public FormationPersonnel toEntity(FormationPersonnelRequest req) {
        FormationPersonnel e = new FormationPersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getIntituleFormation() != null) {
            e.setIntituleFormation(req.getIntituleFormation());
        }
        if (req.getDomaine() != null) {
            e.setDomaine(req.getDomaine());
        }
        if (req.getOrganismeFormateur() != null) {
            e.setOrganismeFormateur(req.getOrganismeFormateur());
        }
        if (req.getFormateur() != null) {
            e.setFormateur(req.getFormateur());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getDureeHeures() != null) {
            e.setDureeHeures(req.getDureeHeures());
        }
        if (req.getLieu() != null) {
            e.setLieu(req.getLieu());
        }
        if (req.getCoutFormation() != null) {
            e.setCoutFormation(req.getCoutFormation());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getResultat() != null) {
            e.setResultat(req.getResultat());
        }
        if (req.getCertificatObtenu() != null) {
            e.setCertificatObtenu(req.getCertificatObtenu());
        }
        if (req.getReferenceCertificat() != null) {
            e.setReferenceCertificat(req.getReferenceCertificat());
        }
        if (req.getDocumentCertificat() != null) {
            e.setDocumentCertificat(req.getDocumentCertificat());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(FormationPersonnel e, FormationPersonnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getIntituleFormation() != null) {
            e.setIntituleFormation(req.getIntituleFormation());
        }
        e.setDomaine(req.getDomaine());
        e.setOrganismeFormateur(req.getOrganismeFormateur());
        e.setFormateur(req.getFormateur());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        e.setDureeHeures(req.getDureeHeures());
        e.setLieu(req.getLieu());
        e.setCoutFormation(req.getCoutFormation());
        e.setDeviseId(req.getDeviseId());
        e.setResultat(req.getResultat());
        if (req.getCertificatObtenu() != null) {
            e.setCertificatObtenu(req.getCertificatObtenu());
        }
        e.setReferenceCertificat(req.getReferenceCertificat());
        e.setDocumentCertificat(req.getDocumentCertificat());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public FormationPersonnelResponse toResponse(FormationPersonnel e) {
        FormationPersonnelResponse r = new FormationPersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setIntituleFormation(e.getIntituleFormation());
        r.setDomaine(e.getDomaine());
        r.setOrganismeFormateur(e.getOrganismeFormateur());
        r.setFormateur(e.getFormateur());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setDureeHeures(e.getDureeHeures());
        r.setLieu(e.getLieu());
        r.setCoutFormation(e.getCoutFormation());
        r.setDeviseId(e.getDeviseId());
        r.setResultat(e.getResultat());
        r.setCertificatObtenu(e.getCertificatObtenu());
        r.setReferenceCertificat(e.getReferenceCertificat());
        r.setDocumentCertificat(e.getDocumentCertificat());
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
    public OptionResponse toOption(FormationPersonnel e) {
        return new OptionResponse(e.getId(), null, e.getIntituleFormation());
    }

    @Override
    public void applyDefaults(FormationPersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(FormationPersonnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(FormationPersonnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "PLANIFIEE";
    }

    @Override
    public Long entiteOf(FormationPersonnel e) {
        return e.getEntiteId();
    }
}
