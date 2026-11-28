// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.mapper;

import bi.cefore.rusi.ged.dto.request.DocumentLiaisonRequest;
import bi.cefore.rusi.ged.dto.response.DocumentLiaisonResponse;
import bi.cefore.rusi.ged.entity.DocumentLiaison;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour documents liaisons.
 */
@Component
public class DocumentLiaisonMapper implements EntityMapper<DocumentLiaison, DocumentLiaisonRequest, DocumentLiaisonResponse> {

    @Override
    public DocumentLiaison toEntity(DocumentLiaisonRequest req) {
        DocumentLiaison e = new DocumentLiaison();
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getModuleSource() != null) {
            e.setModuleSource(req.getModuleSource());
        }
        if (req.getTableSource() != null) {
            e.setTableSource(req.getTableSource());
        }
        if (req.getEnregistrementId() != null) {
            e.setEnregistrementId(req.getEnregistrementId());
        }
        if (req.getTypeLiaison() != null) {
            e.setTypeLiaison(req.getTypeLiaison());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getLiePar() != null) {
            e.setLiePar(req.getLiePar());
        }
        return e;
    }

    @Override
    public void updateEntity(DocumentLiaison e, DocumentLiaisonRequest req) {
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getModuleSource() != null) {
            e.setModuleSource(req.getModuleSource());
        }
        if (req.getTableSource() != null) {
            e.setTableSource(req.getTableSource());
        }
        if (req.getEnregistrementId() != null) {
            e.setEnregistrementId(req.getEnregistrementId());
        }
        e.setTypeLiaison(req.getTypeLiaison());
        e.setDescription(req.getDescription());
        e.setLiePar(req.getLiePar());
    }

    @Override
    public DocumentLiaisonResponse toResponse(DocumentLiaison e) {
        DocumentLiaisonResponse r = new DocumentLiaisonResponse();
        r.setId(e.getId());
        r.setDocumentId(e.getDocumentId());
        r.setModuleSource(e.getModuleSource());
        r.setTableSource(e.getTableSource());
        r.setEnregistrementId(e.getEnregistrementId());
        r.setTypeLiaison(e.getTypeLiaison());
        r.setDescription(e.getDescription());
        r.setLiePar(e.getLiePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(DocumentLiaison e) {
        return new OptionResponse(e.getId(), null, e.getModuleSource());
    }

    @Override
    public void applyDefaults(DocumentLiaison e, AutoFillContext ctx) {
        if (e.getLiePar() == null) {
            e.setLiePar(ctx.utilisateurId());
        }
    }
}
