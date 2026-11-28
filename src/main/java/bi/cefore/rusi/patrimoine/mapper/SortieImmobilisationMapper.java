// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.mapper;

import bi.cefore.rusi.patrimoine.dto.request.SortieImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.SortieImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.SortieImmobilisation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour sorties immobilisations.
 */
@Component
public class SortieImmobilisationMapper implements EntityMapper<SortieImmobilisation, SortieImmobilisationRequest, SortieImmobilisationResponse> {

    @Override
    public SortieImmobilisation toEntity(SortieImmobilisationRequest req) {
        SortieImmobilisation e = new SortieImmobilisation();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getNumeroSortie() != null) {
            e.setNumeroSortie(req.getNumeroSortie());
        }
        if (req.getDateSortie() != null) {
            e.setDateSortie(req.getDateSortie());
        }
        if (req.getMotifSortie() != null) {
            e.setMotifSortie(req.getMotifSortie());
        }
        if (req.getDescriptionMotif() != null) {
            e.setDescriptionMotif(req.getDescriptionMotif());
        }
        if (req.getValeurAcquisition() != null) {
            e.setValeurAcquisition(req.getValeurAcquisition());
        }
        if (req.getCumulAmortissements() != null) {
            e.setCumulAmortissements(req.getCumulAmortissements());
        }
        if (req.getValeurComptableNette() != null) {
            e.setValeurComptableNette(req.getValeurComptableNette());
        }
        if (req.getPrixCession() != null) {
            e.setPrixCession(req.getPrixCession());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getAcquereurId() != null) {
            e.setAcquereurId(req.getAcquereurId());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getAutorisePar() != null) {
            e.setAutorisePar(req.getAutorisePar());
        }
        if (req.getDateAutorisation() != null) {
            e.setDateAutorisation(req.getDateAutorisation());
        }
        if (req.getExecutePar() != null) {
            e.setExecutePar(req.getExecutePar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDocumentJustificatif() != null) {
            e.setDocumentJustificatif(req.getDocumentJustificatif());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(SortieImmobilisation e, SortieImmobilisationRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getNumeroSortie() != null) {
            e.setNumeroSortie(req.getNumeroSortie());
        }
        if (req.getDateSortie() != null) {
            e.setDateSortie(req.getDateSortie());
        }
        if (req.getMotifSortie() != null) {
            e.setMotifSortie(req.getMotifSortie());
        }
        e.setDescriptionMotif(req.getDescriptionMotif());
        if (req.getValeurAcquisition() != null) {
            e.setValeurAcquisition(req.getValeurAcquisition());
        }
        if (req.getCumulAmortissements() != null) {
            e.setCumulAmortissements(req.getCumulAmortissements());
        }
        if (req.getValeurComptableNette() != null) {
            e.setValeurComptableNette(req.getValeurComptableNette());
        }
        if (req.getPrixCession() != null) {
            e.setPrixCession(req.getPrixCession());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setAcquereurId(req.getAcquereurId());
        e.setPieceComptableId(req.getPieceComptableId());
        e.setAutorisePar(req.getAutorisePar());
        e.setDateAutorisation(req.getDateAutorisation());
        if (req.getExecutePar() != null) {
            e.setExecutePar(req.getExecutePar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDocumentJustificatif(req.getDocumentJustificatif());
        e.setObservation(req.getObservation());
    }

    @Override
    public SortieImmobilisationResponse toResponse(SortieImmobilisation e) {
        SortieImmobilisationResponse r = new SortieImmobilisationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setImmobilisationId(e.getImmobilisationId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setNumeroSortie(e.getNumeroSortie());
        r.setDateSortie(e.getDateSortie());
        r.setMotifSortie(e.getMotifSortie());
        r.setDescriptionMotif(e.getDescriptionMotif());
        r.setValeurAcquisition(e.getValeurAcquisition());
        r.setCumulAmortissements(e.getCumulAmortissements());
        r.setValeurComptableNette(e.getValeurComptableNette());
        r.setPrixCession(e.getPrixCession());
        r.setDeviseId(e.getDeviseId());
        r.setAcquereurId(e.getAcquereurId());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setAutorisePar(e.getAutorisePar());
        r.setDateAutorisation(e.getDateAutorisation());
        r.setExecutePar(e.getExecutePar());
        r.setStatut(e.getStatut());
        r.setDocumentJustificatif(e.getDocumentJustificatif());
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
    public OptionResponse toOption(SortieImmobilisation e) {
        return new OptionResponse(e.getId(), e.getNumeroSortie(), e.getNumeroSortie());
    }

    @Override
    public void applyDefaults(SortieImmobilisation e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getExecutePar() == null) {
            e.setExecutePar(ctx.utilisateurId());
        }
        if (e.getNumeroSortie() == null || e.getNumeroSortie().isBlank()) {
            e.setNumeroSortie(ctx.prochainNumero("sorties_immobilisations"));
        }
    }

    @Override
    public String statutOf(SortieImmobilisation e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(SortieImmobilisation e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(SortieImmobilisation e) {
        return e.getEntiteId();
    }
}
