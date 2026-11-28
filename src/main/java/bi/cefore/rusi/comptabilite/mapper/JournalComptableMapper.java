// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.JournalComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.JournalComptableResponse;
import bi.cefore.rusi.comptabilite.entity.JournalComptable;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour journaux comptables.
 */
@Component
public class JournalComptableMapper implements EntityMapper<JournalComptable, JournalComptableRequest, JournalComptableResponse> {

    @Override
    public JournalComptable toEntity(JournalComptableRequest req) {
        JournalComptable e = new JournalComptable();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeJournal() != null) {
            e.setTypeJournal(req.getTypeJournal());
        }
        if (req.getCompteContrepartieId() != null) {
            e.setCompteContrepartieId(req.getCompteContrepartieId());
        }
        if (req.getNumerotationId() != null) {
            e.setNumerotationId(req.getNumerotationId());
        }
        if (req.getEstAutomatique() != null) {
            e.setEstAutomatique(req.getEstAutomatique());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(JournalComptable e, JournalComptableRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeJournal() != null) {
            e.setTypeJournal(req.getTypeJournal());
        }
        e.setCompteContrepartieId(req.getCompteContrepartieId());
        e.setNumerotationId(req.getNumerotationId());
        if (req.getEstAutomatique() != null) {
            e.setEstAutomatique(req.getEstAutomatique());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public JournalComptableResponse toResponse(JournalComptable e) {
        JournalComptableResponse r = new JournalComptableResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setTypeJournal(e.getTypeJournal());
        r.setCompteContrepartieId(e.getCompteContrepartieId());
        r.setNumerotationId(e.getNumerotationId());
        r.setEstAutomatique(e.getEstAutomatique());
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
    public OptionResponse toOption(JournalComptable e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(JournalComptable e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(JournalComptable e) {
        return e.getEntiteId();
    }
}
