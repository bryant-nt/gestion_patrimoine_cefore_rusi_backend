// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.mapper;

import bi.cefore.rusi.ged.dto.request.DocumentGedRequest;
import bi.cefore.rusi.ged.dto.response.DocumentGedResponse;
import bi.cefore.rusi.ged.entity.DocumentGed;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour documents.
 */
@Component
public class DocumentGedMapper implements EntityMapper<DocumentGed, DocumentGedRequest, DocumentGedResponse> {

    @Override
    public DocumentGed toEntity(DocumentGedRequest req) {
        DocumentGed e = new DocumentGed();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCategorieDocumentId() != null) {
            e.setCategorieDocumentId(req.getCategorieDocumentId());
        }
        if (req.getCodeDocument() != null) {
            e.setCodeDocument(req.getCodeDocument());
        }
        if (req.getTitre() != null) {
            e.setTitre(req.getTitre());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getNomFichier() != null) {
            e.setNomFichier(req.getNomFichier());
        }
        if (req.getNomFichierStocke() != null) {
            e.setNomFichierStocke(req.getNomFichierStocke());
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
        if (req.getCheminStockage() != null) {
            e.setCheminStockage(req.getCheminStockage());
        }
        if (req.getEmpreinteSha256() != null) {
            e.setEmpreinteSha256(req.getEmpreinteSha256());
        }
        if (req.getNumeroDocument() != null) {
            e.setNumeroDocument(req.getNumeroDocument());
        }
        if (req.getDateDocument() != null) {
            e.setDateDocument(req.getDateDocument());
        }
        if (req.getDateReception() != null) {
            e.setDateReception(req.getDateReception());
        }
        if (req.getDateExpiration() != null) {
            e.setDateExpiration(req.getDateExpiration());
        }
        if (req.getConfidentialite() != null) {
            e.setConfidentialite(req.getConfidentialite());
        }
        if (req.getVersionCourante() != null) {
            e.setVersionCourante(req.getVersionCourante());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        return e;
    }

    @Override
    public void updateEntity(DocumentGed e, DocumentGedRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setCategorieDocumentId(req.getCategorieDocumentId());
        if (req.getCodeDocument() != null) {
            e.setCodeDocument(req.getCodeDocument());
        }
        if (req.getTitre() != null) {
            e.setTitre(req.getTitre());
        }
        e.setDescription(req.getDescription());
        if (req.getNomFichier() != null) {
            e.setNomFichier(req.getNomFichier());
        }
        if (req.getNomFichierStocke() != null) {
            e.setNomFichierStocke(req.getNomFichierStocke());
        }
        e.setExtension(req.getExtension());
        e.setTypeMime(req.getTypeMime());
        e.setTailleOctets(req.getTailleOctets());
        if (req.getCheminStockage() != null) {
            e.setCheminStockage(req.getCheminStockage());
        }
        e.setEmpreinteSha256(req.getEmpreinteSha256());
        e.setNumeroDocument(req.getNumeroDocument());
        e.setDateDocument(req.getDateDocument());
        e.setDateReception(req.getDateReception());
        e.setDateExpiration(req.getDateExpiration());
        if (req.getConfidentialite() != null) {
            e.setConfidentialite(req.getConfidentialite());
        }
        if (req.getVersionCourante() != null) {
            e.setVersionCourante(req.getVersionCourante());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
    }

    @Override
    public DocumentGedResponse toResponse(DocumentGed e) {
        DocumentGedResponse r = new DocumentGedResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCategorieDocumentId(e.getCategorieDocumentId());
        r.setCodeDocument(e.getCodeDocument());
        r.setTitre(e.getTitre());
        r.setDescription(e.getDescription());
        r.setNomFichier(e.getNomFichier());
        r.setNomFichierStocke(e.getNomFichierStocke());
        r.setExtension(e.getExtension());
        r.setTypeMime(e.getTypeMime());
        r.setTailleOctets(e.getTailleOctets());
        r.setCheminStockage(e.getCheminStockage());
        r.setEmpreinteSha256(e.getEmpreinteSha256());
        r.setNumeroDocument(e.getNumeroDocument());
        r.setDateDocument(e.getDateDocument());
        r.setDateReception(e.getDateReception());
        r.setDateExpiration(e.getDateExpiration());
        r.setConfidentialite(e.getConfidentialite());
        r.setVersionCourante(e.getVersionCourante());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(DocumentGed e) {
        return new OptionResponse(e.getId(), e.getCodeDocument(), e.getTitre());
    }

    @Override
    public void applyDefaults(DocumentGed e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(DocumentGed e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(DocumentGed e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(DocumentGed e) {
        return e.getEntiteId();
    }
}
