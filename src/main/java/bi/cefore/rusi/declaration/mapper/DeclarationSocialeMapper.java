// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.mapper;

import bi.cefore.rusi.declaration.dto.request.DeclarationSocialeRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationSocialeResponse;
import bi.cefore.rusi.declaration.entity.DeclarationSociale;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour déclarations sociales.
 */
@Component
public class DeclarationSocialeMapper implements EntityMapper<DeclarationSociale, DeclarationSocialeRequest, DeclarationSocialeResponse> {

    @Override
    public DeclarationSociale toEntity(DeclarationSocialeRequest req) {
        DeclarationSociale e = new DeclarationSociale();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getOrganismeId() != null) {
            e.setOrganismeId(req.getOrganismeId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getPeriodePaieId() != null) {
            e.setPeriodePaieId(req.getPeriodePaieId());
        }
        if (req.getCodeDeclaration() != null) {
            e.setCodeDeclaration(req.getCodeDeclaration());
        }
        if (req.getNumeroDeclaration() != null) {
            e.setNumeroDeclaration(req.getNumeroDeclaration());
        }
        if (req.getTypeDeclaration() != null) {
            e.setTypeDeclaration(req.getTypeDeclaration());
        }
        if (req.getDateDeclaration() != null) {
            e.setDateDeclaration(req.getDateDeclaration());
        }
        if (req.getPeriodeDebut() != null) {
            e.setPeriodeDebut(req.getPeriodeDebut());
        }
        if (req.getPeriodeFin() != null) {
            e.setPeriodeFin(req.getPeriodeFin());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getNombreEmployes() != null) {
            e.setNombreEmployes(req.getNombreEmployes());
        }
        if (req.getMasseSalariale() != null) {
            e.setMasseSalariale(req.getMasseSalariale());
        }
        if (req.getTotalBaseCotisation() != null) {
            e.setTotalBaseCotisation(req.getTotalBaseCotisation());
        }
        if (req.getTotalPartSalariale() != null) {
            e.setTotalPartSalariale(req.getTotalPartSalariale());
        }
        if (req.getTotalPartPatronale() != null) {
            e.setTotalPartPatronale(req.getTotalPartPatronale());
        }
        if (req.getTotalPenalites() != null) {
            e.setTotalPenalites(req.getTotalPenalites());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getReferenceDepot() != null) {
            e.setReferenceDepot(req.getReferenceDepot());
        }
        if (req.getDateTransmission() != null) {
            e.setDateTransmission(req.getDateTransmission());
        }
        if (req.getFichierDeclaration() != null) {
            e.setFichierDeclaration(req.getFichierDeclaration());
        }
        if (req.getPreuveDepot() != null) {
            e.setPreuveDepot(req.getPreuveDepot());
        }
        if (req.getPrepareePar() != null) {
            e.setPrepareePar(req.getPrepareePar());
        }
        if (req.getValideePar() != null) {
            e.setValideePar(req.getValideePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        return e;
    }

    @Override
    public void updateEntity(DeclarationSociale e, DeclarationSocialeRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getOrganismeId() != null) {
            e.setOrganismeId(req.getOrganismeId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        e.setPeriodePaieId(req.getPeriodePaieId());
        if (req.getCodeDeclaration() != null) {
            e.setCodeDeclaration(req.getCodeDeclaration());
        }
        if (req.getNumeroDeclaration() != null) {
            e.setNumeroDeclaration(req.getNumeroDeclaration());
        }
        if (req.getTypeDeclaration() != null) {
            e.setTypeDeclaration(req.getTypeDeclaration());
        }
        if (req.getDateDeclaration() != null) {
            e.setDateDeclaration(req.getDateDeclaration());
        }
        if (req.getPeriodeDebut() != null) {
            e.setPeriodeDebut(req.getPeriodeDebut());
        }
        if (req.getPeriodeFin() != null) {
            e.setPeriodeFin(req.getPeriodeFin());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getNombreEmployes() != null) {
            e.setNombreEmployes(req.getNombreEmployes());
        }
        if (req.getMasseSalariale() != null) {
            e.setMasseSalariale(req.getMasseSalariale());
        }
        if (req.getTotalBaseCotisation() != null) {
            e.setTotalBaseCotisation(req.getTotalBaseCotisation());
        }
        if (req.getTotalPartSalariale() != null) {
            e.setTotalPartSalariale(req.getTotalPartSalariale());
        }
        if (req.getTotalPartPatronale() != null) {
            e.setTotalPartPatronale(req.getTotalPartPatronale());
        }
        if (req.getTotalPenalites() != null) {
            e.setTotalPenalites(req.getTotalPenalites());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setReferenceDepot(req.getReferenceDepot());
        e.setDateTransmission(req.getDateTransmission());
        e.setFichierDeclaration(req.getFichierDeclaration());
        e.setPreuveDepot(req.getPreuveDepot());
        e.setPrepareePar(req.getPrepareePar());
        e.setValideePar(req.getValideePar());
        e.setDateValidation(req.getDateValidation());
        e.setObservations(req.getObservations());
    }

    @Override
    public DeclarationSocialeResponse toResponse(DeclarationSociale e) {
        DeclarationSocialeResponse r = new DeclarationSocialeResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setOrganismeId(e.getOrganismeId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setPeriodePaieId(e.getPeriodePaieId());
        r.setCodeDeclaration(e.getCodeDeclaration());
        r.setNumeroDeclaration(e.getNumeroDeclaration());
        r.setTypeDeclaration(e.getTypeDeclaration());
        r.setDateDeclaration(e.getDateDeclaration());
        r.setPeriodeDebut(e.getPeriodeDebut());
        r.setPeriodeFin(e.getPeriodeFin());
        r.setDateEcheance(e.getDateEcheance());
        r.setNombreEmployes(e.getNombreEmployes());
        r.setMasseSalariale(e.getMasseSalariale());
        r.setTotalBaseCotisation(e.getTotalBaseCotisation());
        r.setTotalPartSalariale(e.getTotalPartSalariale());
        r.setTotalPartPatronale(e.getTotalPartPatronale());
        r.setTotalPenalites(e.getTotalPenalites());
        r.setMontantTotal(e.getMontantTotal());
        r.setMontantPaye(e.getMontantPaye());
        r.setMontantRestant(e.getMontantRestant());
        r.setDeviseId(e.getDeviseId());
        r.setStatut(e.getStatut());
        r.setReferenceDepot(e.getReferenceDepot());
        r.setDateTransmission(e.getDateTransmission());
        r.setFichierDeclaration(e.getFichierDeclaration());
        r.setPreuveDepot(e.getPreuveDepot());
        r.setPrepareePar(e.getPrepareePar());
        r.setValideePar(e.getValideePar());
        r.setDateValidation(e.getDateValidation());
        r.setObservations(e.getObservations());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(DeclarationSociale e) {
        return new OptionResponse(e.getId(), e.getNumeroDeclaration(), e.getNumeroDeclaration());
    }

    @Override
    public void applyDefaults(DeclarationSociale e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getPrepareePar() == null) {
            e.setPrepareePar(ctx.utilisateurId());
        }
        if (e.getNumeroDeclaration() == null || e.getNumeroDeclaration().isBlank()) {
            e.setNumeroDeclaration(ctx.prochainNumero("declarations_sociales"));
        }
    }

    @Override
    public String statutOf(DeclarationSociale e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(DeclarationSociale e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(DeclarationSociale e) {
        return e.getEntiteId();
    }
}
