// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.TypeAbsenceRequest;
import bi.cefore.rusi.rh.dto.response.TypeAbsenceResponse;
import bi.cefore.rusi.rh.entity.TypeAbsence;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour types absences.
 */
@Component
public class TypeAbsenceMapper implements EntityMapper<TypeAbsence, TypeAbsenceRequest, TypeAbsenceResponse> {

    @Override
    public TypeAbsence toEntity(TypeAbsenceRequest req) {
        TypeAbsence e = new TypeAbsence();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getJustificatifObligatoire() != null) {
            e.setJustificatifObligatoire(req.getJustificatifObligatoire());
        }
        if (req.getImpactePaie() != null) {
            e.setImpactePaie(req.getImpactePaie());
        }
        if (req.getEstRemuneree() != null) {
            e.setEstRemuneree(req.getEstRemuneree());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(TypeAbsence e, TypeAbsenceRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getJustificatifObligatoire() != null) {
            e.setJustificatifObligatoire(req.getJustificatifObligatoire());
        }
        if (req.getImpactePaie() != null) {
            e.setImpactePaie(req.getImpactePaie());
        }
        if (req.getEstRemuneree() != null) {
            e.setEstRemuneree(req.getEstRemuneree());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public TypeAbsenceResponse toResponse(TypeAbsence e) {
        TypeAbsenceResponse r = new TypeAbsenceResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setJustificatifObligatoire(e.getJustificatifObligatoire());
        r.setImpactePaie(e.getImpactePaie());
        r.setEstRemuneree(e.getEstRemuneree());
        r.setEstActif(e.getEstActif());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(TypeAbsence e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(TypeAbsence e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(TypeAbsence e) {
        return e.getEntiteId();
    }
}
