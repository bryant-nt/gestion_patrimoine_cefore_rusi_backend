// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.mapper;

import bi.cefore.rusi.ged.dto.request.CategorieDocumentRequest;
import bi.cefore.rusi.ged.dto.response.CategorieDocumentResponse;
import bi.cefore.rusi.ged.entity.CategorieDocument;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour catégories documents.
 */
@Component
public class CategorieDocumentMapper implements EntityMapper<CategorieDocument, CategorieDocumentRequest, CategorieDocumentResponse> {

    @Override
    public CategorieDocument toEntity(CategorieDocumentRequest req) {
        CategorieDocument e = new CategorieDocument();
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
        if (req.getCategorieParentId() != null) {
            e.setCategorieParentId(req.getCategorieParentId());
        }
        if (req.getDureeConservation() != null) {
            e.setDureeConservation(req.getDureeConservation());
        }
        if (req.getConfidentialiteDefaut() != null) {
            e.setConfidentialiteDefaut(req.getConfidentialiteDefaut());
        }
        if (req.getExtensionAutorisees() != null) {
            e.setExtensionAutorisees(req.getExtensionAutorisees());
        }
        if (req.getTailleMaximaleOctets() != null) {
            e.setTailleMaximaleOctets(req.getTailleMaximaleOctets());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        return e;
    }

    @Override
    public void updateEntity(CategorieDocument e, CategorieDocumentRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setCategorieParentId(req.getCategorieParentId());
        e.setDureeConservation(req.getDureeConservation());
        if (req.getConfidentialiteDefaut() != null) {
            e.setConfidentialiteDefaut(req.getConfidentialiteDefaut());
        }
        e.setExtensionAutorisees(req.getExtensionAutorisees());
        e.setTailleMaximaleOctets(req.getTailleMaximaleOctets());
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
    }

    @Override
    public CategorieDocumentResponse toResponse(CategorieDocument e) {
        CategorieDocumentResponse r = new CategorieDocumentResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setCategorieParentId(e.getCategorieParentId());
        r.setDureeConservation(e.getDureeConservation());
        r.setConfidentialiteDefaut(e.getConfidentialiteDefaut());
        r.setExtensionAutorisees(e.getExtensionAutorisees());
        r.setTailleMaximaleOctets(e.getTailleMaximaleOctets());
        r.setEstActive(e.getEstActive());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CategorieDocument e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CategorieDocument e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(CategorieDocument e) {
        return e.getEntiteId();
    }
}
