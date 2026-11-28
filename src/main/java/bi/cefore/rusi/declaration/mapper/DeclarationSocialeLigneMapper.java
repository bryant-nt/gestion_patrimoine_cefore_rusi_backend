// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.mapper;

import bi.cefore.rusi.declaration.dto.request.DeclarationSocialeLigneRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationSocialeLigneResponse;
import bi.cefore.rusi.declaration.entity.DeclarationSocialeLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour déclarations sociales lignes.
 */
@Component
public class DeclarationSocialeLigneMapper implements EntityMapper<DeclarationSocialeLigne, DeclarationSocialeLigneRequest, DeclarationSocialeLigneResponse> {

    @Override
    public DeclarationSocialeLigne toEntity(DeclarationSocialeLigneRequest req) {
        DeclarationSocialeLigne e = new DeclarationSocialeLigne();
        if (req.getDeclarationSocialeId() != null) {
            e.setDeclarationSocialeId(req.getDeclarationSocialeId());
        }
        if (req.getCodeRubrique() != null) {
            e.setCodeRubrique(req.getCodeRubrique());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getNombreEmployes() != null) {
            e.setNombreEmployes(req.getNombreEmployes());
        }
        if (req.getBaseCotisation() != null) {
            e.setBaseCotisation(req.getBaseCotisation());
        }
        if (req.getTauxSalarial() != null) {
            e.setTauxSalarial(req.getTauxSalarial());
        }
        if (req.getMontantSalarial() != null) {
            e.setMontantSalarial(req.getMontantSalarial());
        }
        if (req.getTauxPatronal() != null) {
            e.setTauxPatronal(req.getTauxPatronal());
        }
        if (req.getMontantPatronal() != null) {
            e.setMontantPatronal(req.getMontantPatronal());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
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
    public void updateEntity(DeclarationSocialeLigne e, DeclarationSocialeLigneRequest req) {
        if (req.getDeclarationSocialeId() != null) {
            e.setDeclarationSocialeId(req.getDeclarationSocialeId());
        }
        if (req.getCodeRubrique() != null) {
            e.setCodeRubrique(req.getCodeRubrique());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getNombreEmployes() != null) {
            e.setNombreEmployes(req.getNombreEmployes());
        }
        if (req.getBaseCotisation() != null) {
            e.setBaseCotisation(req.getBaseCotisation());
        }
        if (req.getTauxSalarial() != null) {
            e.setTauxSalarial(req.getTauxSalarial());
        }
        if (req.getMontantSalarial() != null) {
            e.setMontantSalarial(req.getMontantSalarial());
        }
        if (req.getTauxPatronal() != null) {
            e.setTauxPatronal(req.getTauxPatronal());
        }
        if (req.getMontantPatronal() != null) {
            e.setMontantPatronal(req.getMontantPatronal());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        e.setObservations(req.getObservations());
    }

    @Override
    public DeclarationSocialeLigneResponse toResponse(DeclarationSocialeLigne e) {
        DeclarationSocialeLigneResponse r = new DeclarationSocialeLigneResponse();
        r.setId(e.getId());
        r.setDeclarationSocialeId(e.getDeclarationSocialeId());
        r.setCodeRubrique(e.getCodeRubrique());
        r.setLibelle(e.getLibelle());
        r.setNombreEmployes(e.getNombreEmployes());
        r.setBaseCotisation(e.getBaseCotisation());
        r.setTauxSalarial(e.getTauxSalarial());
        r.setMontantSalarial(e.getMontantSalarial());
        r.setTauxPatronal(e.getTauxPatronal());
        r.setMontantPatronal(e.getMontantPatronal());
        r.setMontantTotal(e.getMontantTotal());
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
    public OptionResponse toOption(DeclarationSocialeLigne e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(DeclarationSocialeLigne e, AutoFillContext ctx) {

    }
}
