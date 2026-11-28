// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.mapper;

import bi.cefore.rusi.declaration.dto.request.DeclarationFiscaleLigneRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationFiscaleLigneResponse;
import bi.cefore.rusi.declaration.entity.DeclarationFiscaleLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour déclarations fiscales lignes.
 */
@Component
public class DeclarationFiscaleLigneMapper implements EntityMapper<DeclarationFiscaleLigne, DeclarationFiscaleLigneRequest, DeclarationFiscaleLigneResponse> {

    @Override
    public DeclarationFiscaleLigne toEntity(DeclarationFiscaleLigneRequest req) {
        DeclarationFiscaleLigne e = new DeclarationFiscaleLigne();
        if (req.getDeclarationFiscaleId() != null) {
            e.setDeclarationFiscaleId(req.getDeclarationFiscaleId());
        }
        if (req.getCodeRubrique() != null) {
            e.setCodeRubrique(req.getCodeRubrique());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getBaseImposable() != null) {
            e.setBaseImposable(req.getBaseImposable());
        }
        if (req.getTauxApplication() != null) {
            e.setTauxApplication(req.getTauxApplication());
        }
        if (req.getMontantBrut() != null) {
            e.setMontantBrut(req.getMontantBrut());
        }
        if (req.getMontantDeduction() != null) {
            e.setMontantDeduction(req.getMontantDeduction());
        }
        if (req.getMontantNet() != null) {
            e.setMontantNet(req.getMontantNet());
        }
        if (req.getReferenceComptable() != null) {
            e.setReferenceComptable(req.getReferenceComptable());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        return e;
    }

    @Override
    public void updateEntity(DeclarationFiscaleLigne e, DeclarationFiscaleLigneRequest req) {
        if (req.getDeclarationFiscaleId() != null) {
            e.setDeclarationFiscaleId(req.getDeclarationFiscaleId());
        }
        if (req.getCodeRubrique() != null) {
            e.setCodeRubrique(req.getCodeRubrique());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getBaseImposable() != null) {
            e.setBaseImposable(req.getBaseImposable());
        }
        e.setTauxApplication(req.getTauxApplication());
        if (req.getMontantBrut() != null) {
            e.setMontantBrut(req.getMontantBrut());
        }
        if (req.getMontantDeduction() != null) {
            e.setMontantDeduction(req.getMontantDeduction());
        }
        if (req.getMontantNet() != null) {
            e.setMontantNet(req.getMontantNet());
        }
        e.setReferenceComptable(req.getReferenceComptable());
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        e.setObservations(req.getObservations());
    }

    @Override
    public DeclarationFiscaleLigneResponse toResponse(DeclarationFiscaleLigne e) {
        DeclarationFiscaleLigneResponse r = new DeclarationFiscaleLigneResponse();
        r.setId(e.getId());
        r.setDeclarationFiscaleId(e.getDeclarationFiscaleId());
        r.setCodeRubrique(e.getCodeRubrique());
        r.setLibelle(e.getLibelle());
        r.setBaseImposable(e.getBaseImposable());
        r.setTauxApplication(e.getTauxApplication());
        r.setMontantBrut(e.getMontantBrut());
        r.setMontantDeduction(e.getMontantDeduction());
        r.setMontantNet(e.getMontantNet());
        r.setReferenceComptable(e.getReferenceComptable());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setOrdreAffichage(e.getOrdreAffichage());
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
    public OptionResponse toOption(DeclarationFiscaleLigne e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(DeclarationFiscaleLigne e, AutoFillContext ctx) {

    }
}
