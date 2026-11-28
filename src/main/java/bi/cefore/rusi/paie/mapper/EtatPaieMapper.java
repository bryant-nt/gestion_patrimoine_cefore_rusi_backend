// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.EtatPaieRequest;
import bi.cefore.rusi.paie.dto.response.EtatPaieResponse;
import bi.cefore.rusi.paie.entity.EtatPaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour états paie.
 */
@Component
public class EtatPaieMapper implements EntityMapper<EtatPaie, EtatPaieRequest, EtatPaieResponse> {

    @Override
    public EtatPaie toEntity(EtatPaieRequest req) {
        EtatPaie e = new EtatPaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getPeriodePaieId() != null) {
            e.setPeriodePaieId(req.getPeriodePaieId());
        }
        if (req.getLotPaieId() != null) {
            e.setLotPaieId(req.getLotPaieId());
        }
        if (req.getCodeEtat() != null) {
            e.setCodeEtat(req.getCodeEtat());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeEtat() != null) {
            e.setTypeEtat(req.getTypeEtat());
        }
        if (req.getNombreEmployes() != null) {
            e.setNombreEmployes(req.getNombreEmployes());
        }
        if (req.getTotalBrut() != null) {
            e.setTotalBrut(req.getTotalBrut());
        }
        if (req.getTotalCotisations() != null) {
            e.setTotalCotisations(req.getTotalCotisations());
        }
        if (req.getTotalImpots() != null) {
            e.setTotalImpots(req.getTotalImpots());
        }
        if (req.getTotalNet() != null) {
            e.setTotalNet(req.getTotalNet());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getCheminFichier() != null) {
            e.setCheminFichier(req.getCheminFichier());
        }
        if (req.getFormatFichier() != null) {
            e.setFormatFichier(req.getFormatFichier());
        }
        if (req.getGenerePar() != null) {
            e.setGenerePar(req.getGenerePar());
        }
        if (req.getDateGeneration() != null) {
            e.setDateGeneration(req.getDateGeneration());
        }
        return e;
    }

    @Override
    public void updateEntity(EtatPaie e, EtatPaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getPeriodePaieId() != null) {
            e.setPeriodePaieId(req.getPeriodePaieId());
        }
        e.setLotPaieId(req.getLotPaieId());
        if (req.getCodeEtat() != null) {
            e.setCodeEtat(req.getCodeEtat());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeEtat() != null) {
            e.setTypeEtat(req.getTypeEtat());
        }
        if (req.getNombreEmployes() != null) {
            e.setNombreEmployes(req.getNombreEmployes());
        }
        if (req.getTotalBrut() != null) {
            e.setTotalBrut(req.getTotalBrut());
        }
        if (req.getTotalCotisations() != null) {
            e.setTotalCotisations(req.getTotalCotisations());
        }
        if (req.getTotalImpots() != null) {
            e.setTotalImpots(req.getTotalImpots());
        }
        if (req.getTotalNet() != null) {
            e.setTotalNet(req.getTotalNet());
        }
        e.setDeviseId(req.getDeviseId());
        e.setCheminFichier(req.getCheminFichier());
        e.setFormatFichier(req.getFormatFichier());
        e.setGenerePar(req.getGenerePar());
        if (req.getDateGeneration() != null) {
            e.setDateGeneration(req.getDateGeneration());
        }
    }

    @Override
    public EtatPaieResponse toResponse(EtatPaie e) {
        EtatPaieResponse r = new EtatPaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setPeriodePaieId(e.getPeriodePaieId());
        r.setLotPaieId(e.getLotPaieId());
        r.setCodeEtat(e.getCodeEtat());
        r.setLibelle(e.getLibelle());
        r.setTypeEtat(e.getTypeEtat());
        r.setNombreEmployes(e.getNombreEmployes());
        r.setTotalBrut(e.getTotalBrut());
        r.setTotalCotisations(e.getTotalCotisations());
        r.setTotalImpots(e.getTotalImpots());
        r.setTotalNet(e.getTotalNet());
        r.setDeviseId(e.getDeviseId());
        r.setCheminFichier(e.getCheminFichier());
        r.setFormatFichier(e.getFormatFichier());
        r.setGenerePar(e.getGenerePar());
        r.setDateGeneration(e.getDateGeneration());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(EtatPaie e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(EtatPaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getGenerePar() == null) {
            e.setGenerePar(ctx.utilisateurId());
        }
        if (e.getDateGeneration() == null) {
            e.setDateGeneration(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(EtatPaie e) {
        return e.getEntiteId();
    }
}
