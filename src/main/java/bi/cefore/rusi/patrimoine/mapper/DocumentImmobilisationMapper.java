// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.mapper;

import bi.cefore.rusi.patrimoine.dto.request.DocumentImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.DocumentImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.DocumentImmobilisation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour documents immobilisations.
 */
@Component
public class DocumentImmobilisationMapper implements EntityMapper<DocumentImmobilisation, DocumentImmobilisationRequest, DocumentImmobilisationResponse> {

    @Override
    public DocumentImmobilisation toEntity(DocumentImmobilisationRequest req) {
        DocumentImmobilisation e = new DocumentImmobilisation();
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getCategorieDocumentId() != null) {
            e.setCategorieDocumentId(req.getCategorieDocumentId());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getTypeDocument() != null) {
            e.setTypeDocument(req.getTypeDocument());
        }
        if (req.getNumeroDocument() != null) {
            e.setNumeroDocument(req.getNumeroDocument());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDateDocument() != null) {
            e.setDateDocument(req.getDateDocument());
        }
        if (req.getCheminFichier() != null) {
            e.setCheminFichier(req.getCheminFichier());
        }
        if (req.getNomFichier() != null) {
            e.setNomFichier(req.getNomFichier());
        }
        if (req.getFormatFichier() != null) {
            e.setFormatFichier(req.getFormatFichier());
        }
        if (req.getTailleFichier() != null) {
            e.setTailleFichier(req.getTailleFichier());
        }
        if (req.getAjoutePar() != null) {
            e.setAjoutePar(req.getAjoutePar());
        }
        if (req.getDateAjout() != null) {
            e.setDateAjout(req.getDateAjout());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(DocumentImmobilisation e, DocumentImmobilisationRequest req) {
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        e.setCategorieDocumentId(req.getCategorieDocumentId());
        e.setDocumentId(req.getDocumentId());
        if (req.getTypeDocument() != null) {
            e.setTypeDocument(req.getTypeDocument());
        }
        e.setNumeroDocument(req.getNumeroDocument());
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDateDocument(req.getDateDocument());
        e.setCheminFichier(req.getCheminFichier());
        e.setNomFichier(req.getNomFichier());
        e.setFormatFichier(req.getFormatFichier());
        e.setTailleFichier(req.getTailleFichier());
        if (req.getAjoutePar() != null) {
            e.setAjoutePar(req.getAjoutePar());
        }
        if (req.getDateAjout() != null) {
            e.setDateAjout(req.getDateAjout());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public DocumentImmobilisationResponse toResponse(DocumentImmobilisation e) {
        DocumentImmobilisationResponse r = new DocumentImmobilisationResponse();
        r.setId(e.getId());
        r.setImmobilisationId(e.getImmobilisationId());
        r.setCategorieDocumentId(e.getCategorieDocumentId());
        r.setDocumentId(e.getDocumentId());
        r.setTypeDocument(e.getTypeDocument());
        r.setNumeroDocument(e.getNumeroDocument());
        r.setLibelle(e.getLibelle());
        r.setDateDocument(e.getDateDocument());
        r.setCheminFichier(e.getCheminFichier());
        r.setNomFichier(e.getNomFichier());
        r.setFormatFichier(e.getFormatFichier());
        r.setTailleFichier(e.getTailleFichier());
        r.setAjoutePar(e.getAjoutePar());
        r.setDateAjout(e.getDateAjout());
        r.setObservation(e.getObservation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(DocumentImmobilisation e) {
        return new OptionResponse(e.getId(), e.getNumeroDocument(), e.getLibelle());
    }

    @Override
    public void applyDefaults(DocumentImmobilisation e, AutoFillContext ctx) {
        if (e.getAjoutePar() == null) {
            e.setAjoutePar(ctx.utilisateurId());
        }
    }
}
