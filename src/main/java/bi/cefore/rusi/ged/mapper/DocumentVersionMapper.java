// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.mapper;

import bi.cefore.rusi.ged.dto.request.DocumentVersionRequest;
import bi.cefore.rusi.ged.dto.response.DocumentVersionResponse;
import bi.cefore.rusi.ged.entity.DocumentVersion;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour documents versions.
 */
@Component
public class DocumentVersionMapper implements EntityMapper<DocumentVersion, DocumentVersionRequest, DocumentVersionResponse> {

    @Override
    public DocumentVersion toEntity(DocumentVersionRequest req) {
        DocumentVersion e = new DocumentVersion();
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
        if (req.getNomFichier() != null) {
            e.setNomFichier(req.getNomFichier());
        }
        if (req.getNomFichierStocke() != null) {
            e.setNomFichierStocke(req.getNomFichierStocke());
        }
        if (req.getCheminStockage() != null) {
            e.setCheminStockage(req.getCheminStockage());
        }
        if (req.getExtension() != null) {
            e.setExtension(req.getExtension());
        }
        if (req.getTypeMime() != null) {
            e.setTypeMime(req.getTypeMime());
        }
        if (req.getTailleOctets() != null) {
            e.setTailleOctets(req.getTailleOctets());
        }
        if (req.getEmpreinteSha256() != null) {
            e.setEmpreinteSha256(req.getEmpreinteSha256());
        }
        if (req.getMotifModification() != null) {
            e.setMotifModification(req.getMotifModification());
        }
        if (req.getEstVersionCourante() != null) {
            e.setEstVersionCourante(req.getEstVersionCourante());
        }
        if (req.getAjoutePar() != null) {
            e.setAjoutePar(req.getAjoutePar());
        }
        return e;
    }

    @Override
    public void updateEntity(DocumentVersion e, DocumentVersionRequest req) {
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
        if (req.getNomFichier() != null) {
            e.setNomFichier(req.getNomFichier());
        }
        if (req.getNomFichierStocke() != null) {
            e.setNomFichierStocke(req.getNomFichierStocke());
        }
        if (req.getCheminStockage() != null) {
            e.setCheminStockage(req.getCheminStockage());
        }
        e.setExtension(req.getExtension());
        e.setTypeMime(req.getTypeMime());
        e.setTailleOctets(req.getTailleOctets());
        if (req.getEmpreinteSha256() != null) {
            e.setEmpreinteSha256(req.getEmpreinteSha256());
        }
        e.setMotifModification(req.getMotifModification());
        if (req.getEstVersionCourante() != null) {
            e.setEstVersionCourante(req.getEstVersionCourante());
        }
        if (req.getAjoutePar() != null) {
            e.setAjoutePar(req.getAjoutePar());
        }
    }

    @Override
    public DocumentVersionResponse toResponse(DocumentVersion e) {
        DocumentVersionResponse r = new DocumentVersionResponse();
        r.setId(e.getId());
        r.setDocumentId(e.getDocumentId());
        r.setNumeroVersion(e.getNumeroVersion());
        r.setNomFichier(e.getNomFichier());
        r.setNomFichierStocke(e.getNomFichierStocke());
        r.setCheminStockage(e.getCheminStockage());
        r.setExtension(e.getExtension());
        r.setTypeMime(e.getTypeMime());
        r.setTailleOctets(e.getTailleOctets());
        r.setEmpreinteSha256(e.getEmpreinteSha256());
        r.setMotifModification(e.getMotifModification());
        r.setEstVersionCourante(e.getEstVersionCourante());
        r.setAjoutePar(e.getAjoutePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(DocumentVersion e) {
        return new OptionResponse(e.getId(), null, e.getNomFichier());
    }

    @Override
    public void applyDefaults(DocumentVersion e, AutoFillContext ctx) {
        if (e.getAjoutePar() == null) {
            e.setAjoutePar(ctx.utilisateurId());
        }
    }
}
