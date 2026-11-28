// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.signature.dto.request.SignataireRequest;
import bi.cefore.rusi.signature.dto.response.SignataireResponse;
import bi.cefore.rusi.signature.entity.Signataire;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour signataires.
 */
@Component
public class SignataireMapper implements EntityMapper<Signataire, SignataireRequest, SignataireResponse> {

    @Override
    public Signataire toEntity(SignataireRequest req) {
        Signataire e = new Signataire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getCircuitSignatureId() != null) {
            e.setCircuitSignatureId(req.getCircuitSignatureId());
        }
        if (req.getFonctionSignataire() != null) {
            e.setFonctionSignataire(req.getFonctionSignataire());
        }
        if (req.getNiveauAutorisation() != null) {
            e.setNiveauAutorisation(req.getNiveauAutorisation());
        }
        if (req.getIdentifiantCertificat() != null) {
            e.setIdentifiantCertificat(req.getIdentifiantCertificat());
        }
        if (req.getPrestataireCertificat() != null) {
            e.setPrestataireCertificat(req.getPrestataireCertificat());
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
        if (req.getAutorisePar() != null) {
            e.setAutorisePar(req.getAutorisePar());
        }
        return e;
    }

    @Override
    public void updateEntity(Signataire e, SignataireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        e.setCircuitSignatureId(req.getCircuitSignatureId());
        e.setFonctionSignataire(req.getFonctionSignataire());
        e.setNiveauAutorisation(req.getNiveauAutorisation());
        e.setIdentifiantCertificat(req.getIdentifiantCertificat());
        e.setPrestataireCertificat(req.getPrestataireCertificat());
        e.setDateDebutValidite(req.getDateDebutValidite());
        e.setDateFinValidite(req.getDateFinValidite());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        e.setAutorisePar(req.getAutorisePar());
    }

    @Override
    public SignataireResponse toResponse(Signataire e) {
        SignataireResponse r = new SignataireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setCircuitSignatureId(e.getCircuitSignatureId());
        r.setFonctionSignataire(e.getFonctionSignataire());
        r.setNiveauAutorisation(e.getNiveauAutorisation());
        r.setIdentifiantCertificat(e.getIdentifiantCertificat());
        r.setPrestataireCertificat(e.getPrestataireCertificat());
        r.setDateDebutValidite(e.getDateDebutValidite());
        r.setDateFinValidite(e.getDateFinValidite());
        r.setEstActif(e.getEstActif());
        r.setAutorisePar(e.getAutorisePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Signataire e) {
        return new OptionResponse(e.getId(), null, e.getFonctionSignataire());
    }

    @Override
    public void applyDefaults(Signataire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(Signataire e) {
        return e.getEntiteId();
    }
}
