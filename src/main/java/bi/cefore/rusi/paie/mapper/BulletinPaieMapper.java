// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.BulletinPaieRequest;
import bi.cefore.rusi.paie.dto.response.BulletinPaieResponse;
import bi.cefore.rusi.paie.entity.BulletinPaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour bulletins paie.
 */
@Component
public class BulletinPaieMapper implements EntityMapper<BulletinPaie, BulletinPaieRequest, BulletinPaieResponse> {

    @Override
    public BulletinPaie toEntity(BulletinPaieRequest req) {
        BulletinPaie e = new BulletinPaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getPeriodePaieId() != null) {
            e.setPeriodePaieId(req.getPeriodePaieId());
        }
        if (req.getLotPaieId() != null) {
            e.setLotPaieId(req.getLotPaieId());
        }
        if (req.getContratId() != null) {
            e.setContratId(req.getContratId());
        }
        if (req.getNumeroBulletin() != null) {
            e.setNumeroBulletin(req.getNumeroBulletin());
        }
        if (req.getDateCalcul() != null) {
            e.setDateCalcul(req.getDateCalcul());
        }
        if (req.getSalaireBase() != null) {
            e.setSalaireBase(req.getSalaireBase());
        }
        if (req.getTotalPrimes() != null) {
            e.setTotalPrimes(req.getTotalPrimes());
        }
        if (req.getTotalIndemnites() != null) {
            e.setTotalIndemnites(req.getTotalIndemnites());
        }
        if (req.getTotalAvantages() != null) {
            e.setTotalAvantages(req.getTotalAvantages());
        }
        if (req.getSalaireBrut() != null) {
            e.setSalaireBrut(req.getSalaireBrut());
        }
        if (req.getTotalCotisationsSalariales() != null) {
            e.setTotalCotisationsSalariales(req.getTotalCotisationsSalariales());
        }
        if (req.getTotalImpots() != null) {
            e.setTotalImpots(req.getTotalImpots());
        }
        if (req.getTotalAutresRetenues() != null) {
            e.setTotalAutresRetenues(req.getTotalAutresRetenues());
        }
        if (req.getTotalRetenues() != null) {
            e.setTotalRetenues(req.getTotalRetenues());
        }
        if (req.getSalaireNet() != null) {
            e.setSalaireNet(req.getSalaireNet());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getJoursTravailles() != null) {
            e.setJoursTravailles(req.getJoursTravailles());
        }
        if (req.getJoursAbsence() != null) {
            e.setJoursAbsence(req.getJoursAbsence());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (req.getDocumentPdf() != null) {
            e.setDocumentPdf(req.getDocumentPdf());
        }
        return e;
    }

    @Override
    public void updateEntity(BulletinPaie e, BulletinPaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getPeriodePaieId() != null) {
            e.setPeriodePaieId(req.getPeriodePaieId());
        }
        e.setLotPaieId(req.getLotPaieId());
        e.setContratId(req.getContratId());
        if (req.getNumeroBulletin() != null) {
            e.setNumeroBulletin(req.getNumeroBulletin());
        }
        if (req.getDateCalcul() != null) {
            e.setDateCalcul(req.getDateCalcul());
        }
        if (req.getSalaireBase() != null) {
            e.setSalaireBase(req.getSalaireBase());
        }
        if (req.getTotalPrimes() != null) {
            e.setTotalPrimes(req.getTotalPrimes());
        }
        if (req.getTotalIndemnites() != null) {
            e.setTotalIndemnites(req.getTotalIndemnites());
        }
        if (req.getTotalAvantages() != null) {
            e.setTotalAvantages(req.getTotalAvantages());
        }
        if (req.getSalaireBrut() != null) {
            e.setSalaireBrut(req.getSalaireBrut());
        }
        if (req.getTotalCotisationsSalariales() != null) {
            e.setTotalCotisationsSalariales(req.getTotalCotisationsSalariales());
        }
        if (req.getTotalImpots() != null) {
            e.setTotalImpots(req.getTotalImpots());
        }
        if (req.getTotalAutresRetenues() != null) {
            e.setTotalAutresRetenues(req.getTotalAutresRetenues());
        }
        if (req.getTotalRetenues() != null) {
            e.setTotalRetenues(req.getTotalRetenues());
        }
        if (req.getSalaireNet() != null) {
            e.setSalaireNet(req.getSalaireNet());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getJoursTravailles() != null) {
            e.setJoursTravailles(req.getJoursTravailles());
        }
        if (req.getJoursAbsence() != null) {
            e.setJoursAbsence(req.getJoursAbsence());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
        e.setDocumentPdf(req.getDocumentPdf());
    }

    @Override
    public BulletinPaieResponse toResponse(BulletinPaie e) {
        BulletinPaieResponse r = new BulletinPaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setPeriodePaieId(e.getPeriodePaieId());
        r.setLotPaieId(e.getLotPaieId());
        r.setContratId(e.getContratId());
        r.setNumeroBulletin(e.getNumeroBulletin());
        r.setDateCalcul(e.getDateCalcul());
        r.setSalaireBase(e.getSalaireBase());
        r.setTotalPrimes(e.getTotalPrimes());
        r.setTotalIndemnites(e.getTotalIndemnites());
        r.setTotalAvantages(e.getTotalAvantages());
        r.setSalaireBrut(e.getSalaireBrut());
        r.setTotalCotisationsSalariales(e.getTotalCotisationsSalariales());
        r.setTotalImpots(e.getTotalImpots());
        r.setTotalAutresRetenues(e.getTotalAutresRetenues());
        r.setTotalRetenues(e.getTotalRetenues());
        r.setSalaireNet(e.getSalaireNet());
        r.setDeviseId(e.getDeviseId());
        r.setJoursTravailles(e.getJoursTravailles());
        r.setJoursAbsence(e.getJoursAbsence());
        r.setStatut(e.getStatut());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setDocumentPdf(e.getDocumentPdf());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(BulletinPaie e) {
        return new OptionResponse(e.getId(), e.getNumeroBulletin(), e.getNumeroBulletin());
    }

    @Override
    public void applyDefaults(BulletinPaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateCalcul() == null) {
            e.setDateCalcul(LocalDateTime.now());
        }
        if (e.getNumeroBulletin() == null || e.getNumeroBulletin().isBlank()) {
            e.setNumeroBulletin(ctx.prochainNumero("bulletins_paie"));
        }
    }

    @Override
    public String statutOf(BulletinPaie e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(BulletinPaie e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(BulletinPaie e) {
        return e.getEntiteId();
    }
}
