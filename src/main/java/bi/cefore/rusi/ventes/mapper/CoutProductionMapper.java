// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.CoutProductionRequest;
import bi.cefore.rusi.ventes.dto.response.CoutProductionResponse;
import bi.cefore.rusi.ventes.entity.CoutProduction;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour coûts production.
 */
@Component
public class CoutProductionMapper implements EntityMapper<CoutProduction, CoutProductionRequest, CoutProductionResponse> {

    @Override
    public CoutProduction toEntity(CoutProductionRequest req) {
        CoutProduction e = new CoutProduction();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getOrdreProductionId() != null) {
            e.setOrdreProductionId(req.getOrdreProductionId());
        }
        if (req.getCategorieCout() != null) {
            e.setCategorieCout(req.getCategorieCout());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDateCout() != null) {
            e.setDateCout(req.getDateCout());
        }
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getReferenceExterne() != null) {
            e.setReferenceExterne(req.getReferenceExterne());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(CoutProduction e, CoutProductionRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getOrdreProductionId() != null) {
            e.setOrdreProductionId(req.getOrdreProductionId());
        }
        if (req.getCategorieCout() != null) {
            e.setCategorieCout(req.getCategorieCout());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDateCout() != null) {
            e.setDateCout(req.getDateCout());
        }
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setCompteComptableId(req.getCompteComptableId());
        e.setPieceComptableId(req.getPieceComptableId());
        e.setReferenceExterne(req.getReferenceExterne());
        e.setObservation(req.getObservation());
    }

    @Override
    public CoutProductionResponse toResponse(CoutProduction e) {
        CoutProductionResponse r = new CoutProductionResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setOrdreProductionId(e.getOrdreProductionId());
        r.setCategorieCout(e.getCategorieCout());
        r.setLibelle(e.getLibelle());
        r.setDateCout(e.getDateCout());
        r.setQuantite(e.getQuantite());
        r.setCoutUnitaire(e.getCoutUnitaire());
        r.setMontant(e.getMontant());
        r.setDeviseId(e.getDeviseId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setReferenceExterne(e.getReferenceExterne());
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
    public OptionResponse toOption(CoutProduction e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(CoutProduction e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(CoutProduction e) {
        return e.getEntiteId();
    }
}
