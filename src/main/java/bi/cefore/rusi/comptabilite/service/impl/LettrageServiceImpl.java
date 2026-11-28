// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.LettrageRequest;
import bi.cefore.rusi.comptabilite.dto.response.LettrageResponse;
import bi.cefore.rusi.comptabilite.entity.Lettrage;
import bi.cefore.rusi.comptabilite.mapper.LettrageMapper;
import bi.cefore.rusi.comptabilite.repository.LettrageRepository;
import bi.cefore.rusi.comptabilite.service.LettrageService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de lettrages (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class LettrageServiceImpl extends AbstractCrudService<Lettrage, LettrageRequest, LettrageResponse> implements LettrageService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("lettrages", "comptabilite", "LETTRAGES")
            .entite("entiteId")
            .search("codeLettrage", "typeLettrage", "statut")
            .field("entiteId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("codeLettrage", FieldType.STRING)
            .field("dateLettrage", FieldType.DATE)
            .field("typeLettrage", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("utilisateurId", FieldType.LONG)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public LettrageServiceImpl(LettrageRepository repository, LettrageMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
