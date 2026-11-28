// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.mapper;

import bi.cefore.rusi.patrimoine.dto.request.ImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.ImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.Immobilisation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour immobilisations.
 */
@Component
public class ImmobilisationMapper implements EntityMapper<Immobilisation, ImmobilisationRequest, ImmobilisationResponse> {

    @Override
    public Immobilisation toEntity(ImmobilisationRequest req) {
        Immobilisation e = new Immobilisation();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCategorieImmobilisationId() != null) {
            e.setCategorieImmobilisationId(req.getCategorieImmobilisationId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getCompteAmortissementId() != null) {
            e.setCompteAmortissementId(req.getCompteAmortissementId());
        }
        if (req.getCompteDotationsId() != null) {
            e.setCompteDotationsId(req.getCompteDotationsId());
        }
        if (req.getCodeImmobilisation() != null) {
            e.setCodeImmobilisation(req.getCodeImmobilisation());
        }
        if (req.getNumeroInventaire() != null) {
            e.setNumeroInventaire(req.getNumeroInventaire());
        }
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getNumeroSerie() != null) {
            e.setNumeroSerie(req.getNumeroSerie());
        }
        if (req.getMarque() != null) {
            e.setMarque(req.getMarque());
        }
        if (req.getModele() != null) {
            e.setModele(req.getModele());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getFactureFournisseurId() != null) {
            e.setFactureFournisseurId(req.getFactureFournisseurId());
        }
        if (req.getDateAcquisition() != null) {
            e.setDateAcquisition(req.getDateAcquisition());
        }
        if (req.getDateMiseService() != null) {
            e.setDateMiseService(req.getDateMiseService());
        }
        if (req.getDateDebutAmortissement() != null) {
            e.setDateDebutAmortissement(req.getDateDebutAmortissement());
        }
        if (req.getValeurAcquisition() != null) {
            e.setValeurAcquisition(req.getValeurAcquisition());
        }
        if (req.getValeurResiduelle() != null) {
            e.setValeurResiduelle(req.getValeurResiduelle());
        }
        if (req.getValeurComptableNette() != null) {
            e.setValeurComptableNette(req.getValeurComptableNette());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDureeAmortissement() != null) {
            e.setDureeAmortissement(req.getDureeAmortissement());
        }
        if (req.getMethodeAmortissement() != null) {
            e.setMethodeAmortissement(req.getMethodeAmortissement());
        }
        if (req.getTauxAmortissement() != null) {
            e.setTauxAmortissement(req.getTauxAmortissement());
        }
        if (req.getEtatBien() != null) {
            e.setEtatBien(req.getEtatBien());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(Immobilisation e, ImmobilisationRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCategorieImmobilisationId() != null) {
            e.setCategorieImmobilisationId(req.getCategorieImmobilisationId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        e.setCompteComptableId(req.getCompteComptableId());
        e.setCompteAmortissementId(req.getCompteAmortissementId());
        e.setCompteDotationsId(req.getCompteDotationsId());
        if (req.getCodeImmobilisation() != null) {
            e.setCodeImmobilisation(req.getCodeImmobilisation());
        }
        e.setNumeroInventaire(req.getNumeroInventaire());
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        e.setDescription(req.getDescription());
        e.setNumeroSerie(req.getNumeroSerie());
        e.setMarque(req.getMarque());
        e.setModele(req.getModele());
        e.setFournisseurId(req.getFournisseurId());
        e.setFactureFournisseurId(req.getFactureFournisseurId());
        if (req.getDateAcquisition() != null) {
            e.setDateAcquisition(req.getDateAcquisition());
        }
        e.setDateMiseService(req.getDateMiseService());
        e.setDateDebutAmortissement(req.getDateDebutAmortissement());
        if (req.getValeurAcquisition() != null) {
            e.setValeurAcquisition(req.getValeurAcquisition());
        }
        if (req.getValeurResiduelle() != null) {
            e.setValeurResiduelle(req.getValeurResiduelle());
        }
        if (req.getValeurComptableNette() != null) {
            e.setValeurComptableNette(req.getValeurComptableNette());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setDureeAmortissement(req.getDureeAmortissement());
        e.setMethodeAmortissement(req.getMethodeAmortissement());
        e.setTauxAmortissement(req.getTauxAmortissement());
        e.setEtatBien(req.getEtatBien());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public ImmobilisationResponse toResponse(Immobilisation e) {
        ImmobilisationResponse r = new ImmobilisationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCategorieImmobilisationId(e.getCategorieImmobilisationId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setCompteAmortissementId(e.getCompteAmortissementId());
        r.setCompteDotationsId(e.getCompteDotationsId());
        r.setCodeImmobilisation(e.getCodeImmobilisation());
        r.setNumeroInventaire(e.getNumeroInventaire());
        r.setDesignation(e.getDesignation());
        r.setDescription(e.getDescription());
        r.setNumeroSerie(e.getNumeroSerie());
        r.setMarque(e.getMarque());
        r.setModele(e.getModele());
        r.setFournisseurId(e.getFournisseurId());
        r.setFactureFournisseurId(e.getFactureFournisseurId());
        r.setDateAcquisition(e.getDateAcquisition());
        r.setDateMiseService(e.getDateMiseService());
        r.setDateDebutAmortissement(e.getDateDebutAmortissement());
        r.setValeurAcquisition(e.getValeurAcquisition());
        r.setValeurResiduelle(e.getValeurResiduelle());
        r.setValeurComptableNette(e.getValeurComptableNette());
        r.setDeviseId(e.getDeviseId());
        r.setDureeAmortissement(e.getDureeAmortissement());
        r.setMethodeAmortissement(e.getMethodeAmortissement());
        r.setTauxAmortissement(e.getTauxAmortissement());
        r.setEtatBien(e.getEtatBien());
        r.setStatut(e.getStatut());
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
    public OptionResponse toOption(Immobilisation e) {
        return new OptionResponse(e.getId(), e.getNumeroInventaire(), e.getDesignation());
    }

    @Override
    public void applyDefaults(Immobilisation e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
    }

    @Override
    public String statutOf(Immobilisation e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Immobilisation e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(Immobilisation e) {
        return e.getEntiteId();
    }
}
