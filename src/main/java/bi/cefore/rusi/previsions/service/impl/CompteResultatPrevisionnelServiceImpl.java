// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.CompteResultatPrevisionnelRequest;
import bi.cefore.rusi.previsions.dto.response.CompteResultatPrevisionnelResponse;
import bi.cefore.rusi.previsions.entity.CompteResultatPrevisionnel;
import bi.cefore.rusi.previsions.mapper.CompteResultatPrevisionnelMapper;
import bi.cefore.rusi.previsions.repository.CompteResultatPrevisionnelRepository;
import bi.cefore.rusi.previsions.service.CompteResultatPrevisionnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de comptes résultat prévisionnels (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CompteResultatPrevisionnelServiceImpl extends AbstractCrudService<CompteResultatPrevisionnel, CompteResultatPrevisionnelRequest, CompteResultatPrevisionnelResponse> implements CompteResultatPrevisionnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("comptes_resultat_previsionnels", "previsions", "COMPTES_RESULTAT_PREVISIONNELS")
            .entite("entiteId")
            .search("code", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("projetPrevisionId", FieldType.LONG)
            .field("versionPrevisionId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("totalProduits", FieldType.DECIMAL)
            .field("totalCharges", FieldType.DECIMAL)
            .field("resultatPrevisionnel", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public CompteResultatPrevisionnelServiceImpl(CompteResultatPrevisionnelRepository repository, CompteResultatPrevisionnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
