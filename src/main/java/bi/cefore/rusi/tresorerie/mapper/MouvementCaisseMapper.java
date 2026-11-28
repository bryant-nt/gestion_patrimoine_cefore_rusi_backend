// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.MouvementCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.MouvementCaisseResponse;
import bi.cefore.rusi.tresorerie.entity.MouvementCaisse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour mouvements caisse.
 */
@Component
public class MouvementCaisseMapper implements EntityMapper<MouvementCaisse, MouvementCaisseRequest, MouvementCaisseResponse> {

    @Override
    public MouvementCaisse toEntity(MouvementCaisseRequest req) {
        MouvementCaisse e = new MouvementCaisse();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCaisseId() != null) {
            e.setCaisseId(req.getCaisseId());
        }
        if (req.getPaiementId() != null) {
            e.setPaiementId(req.getPaiementId());
        }
        if (req.getOuvertureCaisseId() != null) {
            e.setOuvertureCaisseId(req.getOuvertureCaisseId());
        }
        if (req.getNumeroMouvement() != null) {
            e.setNumeroMouvement(req.getNumeroMouvement());
        }
        if (req.getDateMouvement() != null) {
            e.setDateMouvement(req.getDateMouvement());
        }
        if (req.getTypeMouvement() != null) {
            e.setTypeMouvement(req.getTypeMouvement());
        }
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getSoldeAvant() != null) {
            e.setSoldeAvant(req.getSoldeAvant());
        }
        if (req.getSoldeApres() != null) {
            e.setSoldeApres(req.getSoldeApres());
        }
        if (req.getReference() != null) {
            e.setReference(req.getReference());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getEffectuePar() != null) {
            e.setEffectuePar(req.getEffectuePar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(MouvementCaisse e, MouvementCaisseRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setCaisseId(req.getCaisseId());
        e.setPaiementId(req.getPaiementId());
        e.setOuvertureCaisseId(req.getOuvertureCaisseId());
        if (req.getNumeroMouvement() != null) {
            e.setNumeroMouvement(req.getNumeroMouvement());
        }
        if (req.getDateMouvement() != null) {
            e.setDateMouvement(req.getDateMouvement());
        }
        if (req.getTypeMouvement() != null) {
            e.setTypeMouvement(req.getTypeMouvement());
        }
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        e.setSoldeAvant(req.getSoldeAvant());
        e.setSoldeApres(req.getSoldeApres());
        e.setReference(req.getReference());
        e.setPieceComptableId(req.getPieceComptableId());
        e.setEffectuePar(req.getEffectuePar());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public MouvementCaisseResponse toResponse(MouvementCaisse e) {
        MouvementCaisseResponse r = new MouvementCaisseResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCaisseId(e.getCaisseId());
        r.setPaiementId(e.getPaiementId());
        r.setOuvertureCaisseId(e.getOuvertureCaisseId());
        r.setNumeroMouvement(e.getNumeroMouvement());
        r.setDateMouvement(e.getDateMouvement());
        r.setTypeMouvement(e.getTypeMouvement());
        r.setSens(e.getSens());
        r.setLibelle(e.getLibelle());
        r.setMontant(e.getMontant());
        r.setSoldeAvant(e.getSoldeAvant());
        r.setSoldeApres(e.getSoldeApres());
        r.setReference(e.getReference());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setEffectuePar(e.getEffectuePar());
        r.setStatut(e.getStatut());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(MouvementCaisse e) {
        return new OptionResponse(e.getId(), e.getReference(), e.getLibelle());
    }

    @Override
    public void applyDefaults(MouvementCaisse e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateMouvement() == null) {
            e.setDateMouvement(LocalDateTime.now());
        }
        if (e.getEffectuePar() == null) {
            e.setEffectuePar(ctx.utilisateurId());
        }
        if (e.getNumeroMouvement() == null || e.getNumeroMouvement().isBlank()) {
            e.setNumeroMouvement(ctx.prochainNumero("mouvements_caisse"));
        }
    }

    @Override
    public String statutOf(MouvementCaisse e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(MouvementCaisse e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(MouvementCaisse e) {
        return e.getEntiteId();
    }
}
