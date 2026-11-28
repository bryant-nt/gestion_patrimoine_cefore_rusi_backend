// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.BilanPrevisionnelRequest;
import bi.cefore.rusi.previsions.dto.response.BilanPrevisionnelResponse;
import bi.cefore.rusi.previsions.entity.BilanPrevisionnel;
import bi.cefore.rusi.previsions.mapper.BilanPrevisionnelMapper;
import bi.cefore.rusi.previsions.repository.BilanPrevisionnelRepository;
import bi.cefore.rusi.previsions.service.BilanPrevisionnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de bilans prévisionnels (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class BilanPrevisionnelServiceImpl extends AbstractCrudService<BilanPrevisionnel, BilanPrevisionnelRequest, BilanPrevisionnelResponse> implements BilanPrevisionnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("bilans_previsionnels", "previsions", "BILANS_PREVISIONNELS")
            .entite("entiteId")
            .search("code", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("projetPrevisionId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dateBilan", FieldType.DATE)
            .field("totalActif", FieldType.DECIMAL)
            .field("totalPassif", FieldType.DECIMAL)
            .field("resultatPrevisionnel", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("numeroVersion", FieldType.INTEGER)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public BilanPrevisionnelServiceImpl(BilanPrevisionnelRepository repository, BilanPrevisionnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
