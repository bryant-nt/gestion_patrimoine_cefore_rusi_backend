// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.RubriquePaieRequest;
import bi.cefore.rusi.paie.dto.response.RubriquePaieResponse;
import bi.cefore.rusi.paie.entity.RubriquePaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour rubriques paie.
 */
@Component
public class RubriquePaieMapper implements EntityMapper<RubriquePaie, RubriquePaieRequest, RubriquePaieResponse> {

    @Override
    public RubriquePaie toEntity(RubriquePaieRequest req) {
        RubriquePaie e = new RubriquePaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getCategorieRubriqueId() != null) {
            e.setCategorieRubriqueId(req.getCategorieRubriqueId());
        }
        if (req.getModeCalculId() != null) {
            e.setModeCalculId(req.getModeCalculId());
        }
        if (req.getNature() != null) {
            e.setNature(req.getNature());
        }
        if (req.getFormuleCalcul() != null) {
            e.setFormuleCalcul(req.getFormuleCalcul());
        }
        if (req.getEstImposable() != null) {
            e.setEstImposable(req.getEstImposable());
        }
        if (req.getTauxImposable() != null) {
            e.setTauxImposable(req.getTauxImposable());
        }
        if (req.getEstCotisable() != null) {
            e.setEstCotisable(req.getEstCotisable());
        }
        if (req.getEntreDansBrut() != null) {
            e.setEntreDansBrut(req.getEntreDansBrut());
        }
        if (req.getEntreDansNet() != null) {
            e.setEntreDansNet(req.getEntreDansNet());
        }
        if (req.getEstRecurrente() != null) {
            e.setEstRecurrente(req.getEstRecurrente());
        }
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(RubriquePaie e, RubriquePaieRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getCategorieRubriqueId() != null) {
            e.setCategorieRubriqueId(req.getCategorieRubriqueId());
        }
        e.setModeCalculId(req.getModeCalculId());
        if (req.getNature() != null) {
            e.setNature(req.getNature());
        }
        e.setFormuleCalcul(req.getFormuleCalcul());
        if (req.getEstImposable() != null) {
            e.setEstImposable(req.getEstImposable());
        }
        e.setTauxImposable(req.getTauxImposable());
        if (req.getEstCotisable() != null) {
            e.setEstCotisable(req.getEstCotisable());
        }
        if (req.getEntreDansBrut() != null) {
            e.setEntreDansBrut(req.getEntreDansBrut());
        }
        if (req.getEntreDansNet() != null) {
            e.setEntreDansNet(req.getEntreDansNet());
        }
        if (req.getEstRecurrente() != null) {
            e.setEstRecurrente(req.getEstRecurrente());
        }
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public RubriquePaieResponse toResponse(RubriquePaie e) {
        RubriquePaieResponse r = new RubriquePaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setCategorieRubriqueId(e.getCategorieRubriqueId());
        r.setModeCalculId(e.getModeCalculId());
        r.setNature(e.getNature());
        r.setFormuleCalcul(e.getFormuleCalcul());
        r.setEstImposable(e.getEstImposable());
        r.setTauxImposable(e.getTauxImposable());
        r.setEstCotisable(e.getEstCotisable());
        r.setEntreDansBrut(e.getEntreDansBrut());
        r.setEntreDansNet(e.getEntreDansNet());
        r.setEstRecurrente(e.getEstRecurrente());
        r.setOrdreAffichage(e.getOrdreAffichage());
        r.setCompteComptableId(e.getCompteComptableId());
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
    public OptionResponse toOption(RubriquePaie e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(RubriquePaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(RubriquePaie e) {
        return e.getEntiteId();
    }
}
