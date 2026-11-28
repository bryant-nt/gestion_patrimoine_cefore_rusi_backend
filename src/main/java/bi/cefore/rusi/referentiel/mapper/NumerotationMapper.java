// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.NumerotationRequest;
import bi.cefore.rusi.referentiel.dto.response.NumerotationResponse;
import bi.cefore.rusi.referentiel.entity.Numerotation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour numérotations.
 */
@Component
public class NumerotationMapper implements EntityMapper<Numerotation, NumerotationRequest, NumerotationResponse> {

    @Override
    public Numerotation toEntity(NumerotationRequest req) {
        Numerotation e = new Numerotation();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getJournalId() != null) {
            e.setJournalId(req.getJournalId());
        }
        if (req.getTypeDocument() != null) {
            e.setTypeDocument(req.getTypeDocument());
        }
        if (req.getPrefixe() != null) {
            e.setPrefixe(req.getPrefixe());
        }
        if (req.getSuffixe() != null) {
            e.setSuffixe(req.getSuffixe());
        }
        if (req.getDernierNumero() != null) {
            e.setDernierNumero(req.getDernierNumero());
        }
        if (req.getLongueurNumero() != null) {
            e.setLongueurNumero(req.getLongueurNumero());
        }
        if (req.getFormatNumero() != null) {
            e.setFormatNumero(req.getFormatNumero());
        }
        if (req.getActif() != null) {
            e.setActif(req.getActif());
        }
        return e;
    }

    @Override
    public void updateEntity(Numerotation e, NumerotationRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setExerciceComptableId(req.getExerciceComptableId());
        e.setJournalId(req.getJournalId());
        if (req.getTypeDocument() != null) {
            e.setTypeDocument(req.getTypeDocument());
        }
        e.setPrefixe(req.getPrefixe());
        e.setSuffixe(req.getSuffixe());
        if (req.getDernierNumero() != null) {
            e.setDernierNumero(req.getDernierNumero());
        }
        if (req.getLongueurNumero() != null) {
            e.setLongueurNumero(req.getLongueurNumero());
        }
        e.setFormatNumero(req.getFormatNumero());
        if (req.getActif() != null) {
            e.setActif(req.getActif());
        }
    }

    @Override
    public NumerotationResponse toResponse(Numerotation e) {
        NumerotationResponse r = new NumerotationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setJournalId(e.getJournalId());
        r.setTypeDocument(e.getTypeDocument());
        r.setPrefixe(e.getPrefixe());
        r.setSuffixe(e.getSuffixe());
        r.setDernierNumero(e.getDernierNumero());
        r.setLongueurNumero(e.getLongueurNumero());
        r.setFormatNumero(e.getFormatNumero());
        r.setActif(e.getActif());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Numerotation e) {
        return new OptionResponse(e.getId(), null, e.getTypeDocument());
    }

    @Override
    public void applyDefaults(Numerotation e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
    }

    @Override
    public Long entiteOf(Numerotation e) {
        return e.getEntiteId();
    }
}
