// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.mapper;

import bi.cefore.rusi.declaration.dto.request.DeclarationFiscaleRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationFiscaleResponse;
import bi.cefore.rusi.declaration.entity.DeclarationFiscale;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour déclarations fiscales.
 */
@Component
public class DeclarationFiscaleMapper implements EntityMapper<DeclarationFiscale, DeclarationFiscaleRequest, DeclarationFiscaleResponse> {

    @Override
    public DeclarationFiscale toEntity(DeclarationFiscaleRequest req) {
        DeclarationFiscale e = new DeclarationFiscale();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getOrganismeId() != null) {
            e.setOrganismeId(req.getOrganismeId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getPeriodeComptableId() != null) {
            e.setPeriodeComptableId(req.getPeriodeComptableId());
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
        if (req.getRegimeFiscal() != null) {
            e.setRegimeFiscal(req.getRegimeFiscal());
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
        if (req.getMontantBase() != null) {
            e.setMontantBase(req.getMontantBase());
        }
        if (req.getMontantBrut() != null) {
            e.setMontantBrut(req.getMontantBrut());
        }
        if (req.getMontantDeductions() != null) {
            e.setMontantDeductions(req.getMontantDeductions());
        }
        if (req.getMontantPenalites() != null) {
            e.setMontantPenalites(req.getMontantPenalites());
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
    public void updateEntity(DeclarationFiscale e, DeclarationFiscaleRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getOrganismeId() != null) {
            e.setOrganismeId(req.getOrganismeId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        e.setPeriodeComptableId(req.getPeriodeComptableId());
        if (req.getCodeDeclaration() != null) {
            e.setCodeDeclaration(req.getCodeDeclaration());
        }
        if (req.getNumeroDeclaration() != null) {
            e.setNumeroDeclaration(req.getNumeroDeclaration());
        }
        if (req.getTypeDeclaration() != null) {
            e.setTypeDeclaration(req.getTypeDeclaration());
        }
        e.setRegimeFiscal(req.getRegimeFiscal());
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
        if (req.getMontantBase() != null) {
            e.setMontantBase(req.getMontantBase());
        }
        if (req.getMontantBrut() != null) {
            e.setMontantBrut(req.getMontantBrut());
        }
        if (req.getMontantDeductions() != null) {
            e.setMontantDeductions(req.getMontantDeductions());
        }
        if (req.getMontantPenalites() != null) {
            e.setMontantPenalites(req.getMontantPenalites());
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
    public DeclarationFiscaleResponse toResponse(DeclarationFiscale e) {
        DeclarationFiscaleResponse r = new DeclarationFiscaleResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setOrganismeId(e.getOrganismeId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setPeriodeComptableId(e.getPeriodeComptableId());
        r.setCodeDeclaration(e.getCodeDeclaration());
        r.setNumeroDeclaration(e.getNumeroDeclaration());
        r.setTypeDeclaration(e.getTypeDeclaration());
        r.setRegimeFiscal(e.getRegimeFiscal());
        r.setDateDeclaration(e.getDateDeclaration());
        r.setPeriodeDebut(e.getPeriodeDebut());
        r.setPeriodeFin(e.getPeriodeFin());
        r.setDateEcheance(e.getDateEcheance());
        r.setMontantBase(e.getMontantBase());
        r.setMontantBrut(e.getMontantBrut());
        r.setMontantDeductions(e.getMontantDeductions());
        r.setMontantPenalites(e.getMontantPenalites());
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
    public OptionResponse toOption(DeclarationFiscale e) {
        return new OptionResponse(e.getId(), e.getNumeroDeclaration(), e.getNumeroDeclaration());
    }

    @Override
    public void applyDefaults(DeclarationFiscale e, AutoFillContext ctx) {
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
            e.setNumeroDeclaration(ctx.prochainNumero("declarations_fiscales"));
        }
    }

    @Override
    public String statutOf(DeclarationFiscale e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(DeclarationFiscale e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(DeclarationFiscale e) {
        return e.getEntiteId();
    }
}
