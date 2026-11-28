// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.DocumentPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.DocumentPersonnelResponse;
import bi.cefore.rusi.rh.entity.DocumentPersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour documents personnel.
 */
@Component
public class DocumentPersonnelMapper implements EntityMapper<DocumentPersonnel, DocumentPersonnelRequest, DocumentPersonnelResponse> {

    @Override
    public DocumentPersonnel toEntity(DocumentPersonnelRequest req) {
        DocumentPersonnel e = new DocumentPersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getCategorieDocument() != null) {
            e.setCategorieDocument(req.getCategorieDocument());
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
        if (req.getDateExpiration() != null) {
            e.setDateExpiration(req.getDateExpiration());
        }
        if (req.getCheminFichier() != null) {
            e.setCheminFichier(req.getCheminFichier());
        }
        if (req.getNomFichier() != null) {
            e.setNomFichier(req.getNomFichier());
        }
        if (req.getTypeMime() != null) {
            e.setTypeMime(req.getTypeMime());
        }
        if (req.getTailleFichier() != null) {
            e.setTailleFichier(req.getTailleFichier());
        }
        if (req.getEmpreinteFichier() != null) {
            e.setEmpreinteFichier(req.getEmpreinteFichier());
        }
        if (req.getConfidentialite() != null) {
            e.setConfidentialite(req.getConfidentialite());
        }
        if (req.getAjoutePar() != null) {
            e.setAjoutePar(req.getAjoutePar());
        }
        if (req.getDateAjout() != null) {
            e.setDateAjout(req.getDateAjout());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        return e;
    }

    @Override
    public void updateEntity(DocumentPersonnel e, DocumentPersonnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getCategorieDocument() != null) {
            e.setCategorieDocument(req.getCategorieDocument());
        }
        e.setTypeDocument(req.getTypeDocument());
        e.setNumeroDocument(req.getNumeroDocument());
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDateDocument(req.getDateDocument());
        e.setDateExpiration(req.getDateExpiration());
        if (req.getCheminFichier() != null) {
            e.setCheminFichier(req.getCheminFichier());
        }
        e.setNomFichier(req.getNomFichier());
        e.setTypeMime(req.getTypeMime());
        e.setTailleFichier(req.getTailleFichier());
        e.setEmpreinteFichier(req.getEmpreinteFichier());
        if (req.getConfidentialite() != null) {
            e.setConfidentialite(req.getConfidentialite());
        }
        e.setAjoutePar(req.getAjoutePar());
        if (req.getDateAjout() != null) {
            e.setDateAjout(req.getDateAjout());
        }
        e.setObservations(req.getObservations());
    }

    @Override
    public DocumentPersonnelResponse toResponse(DocumentPersonnel e) {
        DocumentPersonnelResponse r = new DocumentPersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setCategorieDocument(e.getCategorieDocument());
        r.setTypeDocument(e.getTypeDocument());
        r.setNumeroDocument(e.getNumeroDocument());
        r.setLibelle(e.getLibelle());
        r.setDateDocument(e.getDateDocument());
        r.setDateExpiration(e.getDateExpiration());
        r.setCheminFichier(e.getCheminFichier());
        r.setNomFichier(e.getNomFichier());
        r.setTypeMime(e.getTypeMime());
        r.setTailleFichier(e.getTailleFichier());
        r.setEmpreinteFichier(e.getEmpreinteFichier());
        r.setConfidentialite(e.getConfidentialite());
        r.setAjoutePar(e.getAjoutePar());
        r.setDateAjout(e.getDateAjout());
        r.setObservations(e.getObservations());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(DocumentPersonnel e) {
        return new OptionResponse(e.getId(), e.getNumeroDocument(), e.getLibelle());
    }

    @Override
    public void applyDefaults(DocumentPersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getAjoutePar() == null) {
            e.setAjoutePar(ctx.utilisateurId());
        }
        if (e.getDateAjout() == null) {
            e.setDateAjout(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(DocumentPersonnel e) {
        return e.getEntiteId();
    }
}
