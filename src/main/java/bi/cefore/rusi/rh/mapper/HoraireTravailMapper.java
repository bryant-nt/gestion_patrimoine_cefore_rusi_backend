// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.HoraireTravailRequest;
import bi.cefore.rusi.rh.dto.response.HoraireTravailResponse;
import bi.cefore.rusi.rh.entity.HoraireTravail;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour horaires travail.
 */
@Component
public class HoraireTravailMapper implements EntityMapper<HoraireTravail, HoraireTravailRequest, HoraireTravailResponse> {

    @Override
    public HoraireTravail toEntity(HoraireTravailRequest req) {
        HoraireTravail e = new HoraireTravail();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getHeureDebutMatin() != null) {
            e.setHeureDebutMatin(req.getHeureDebutMatin());
        }
        if (req.getHeureFinMatin() != null) {
            e.setHeureFinMatin(req.getHeureFinMatin());
        }
        if (req.getHeureDebutApresMidi() != null) {
            e.setHeureDebutApresMidi(req.getHeureDebutApresMidi());
        }
        if (req.getHeureFinApresMidi() != null) {
            e.setHeureFinApresMidi(req.getHeureFinApresMidi());
        }
        if (req.getDureeJournaliere() != null) {
            e.setDureeJournaliere(req.getDureeJournaliere());
        }
        if (req.getEstFlexible() != null) {
            e.setEstFlexible(req.getEstFlexible());
        }
        if (req.getDateDebutValidite() != null) {
            e.setDateDebutValidite(req.getDateDebutValidite());
        }
        if (req.getDateFinValidite() != null) {
            e.setDateFinValidite(req.getDateFinValidite());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(HoraireTravail e, HoraireTravailRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setHeureDebutMatin(req.getHeureDebutMatin());
        e.setHeureFinMatin(req.getHeureFinMatin());
        e.setHeureDebutApresMidi(req.getHeureDebutApresMidi());
        e.setHeureFinApresMidi(req.getHeureFinApresMidi());
        e.setDureeJournaliere(req.getDureeJournaliere());
        if (req.getEstFlexible() != null) {
            e.setEstFlexible(req.getEstFlexible());
        }
        e.setDateDebutValidite(req.getDateDebutValidite());
        e.setDateFinValidite(req.getDateFinValidite());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public HoraireTravailResponse toResponse(HoraireTravail e) {
        HoraireTravailResponse r = new HoraireTravailResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setHeureDebutMatin(e.getHeureDebutMatin());
        r.setHeureFinMatin(e.getHeureFinMatin());
        r.setHeureDebutApresMidi(e.getHeureDebutApresMidi());
        r.setHeureFinApresMidi(e.getHeureFinApresMidi());
        r.setDureeJournaliere(e.getDureeJournaliere());
        r.setEstFlexible(e.getEstFlexible());
        r.setDateDebutValidite(e.getDateDebutValidite());
        r.setDateFinValidite(e.getDateFinValidite());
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
    public OptionResponse toOption(HoraireTravail e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(HoraireTravail e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(HoraireTravail e) {
        return e.getEntiteId();
    }
}
