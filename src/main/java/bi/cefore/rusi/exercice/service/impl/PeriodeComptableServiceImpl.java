// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.service.impl;

import bi.cefore.rusi.exercice.dto.request.PeriodeComptableRequest;
import bi.cefore.rusi.exercice.dto.response.PeriodeComptableResponse;
import bi.cefore.rusi.exercice.entity.PeriodeComptable;
import bi.cefore.rusi.exercice.mapper.PeriodeComptableMapper;
import bi.cefore.rusi.exercice.repository.PeriodeComptableRepository;
import bi.cefore.rusi.exercice.service.PeriodeComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de périodes comptables (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PeriodeComptableServiceImpl extends AbstractCrudService<PeriodeComptable, PeriodeComptableRequest, PeriodeComptableResponse> implements PeriodeComptableService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("periodes_comptables", "exercice", "PERIODES_COMPTABLES")
            .search("libelle", "statut")
            .field("exerciceComptableId", FieldType.LONG)
            .field("numero", FieldType.INTEGER)
            .field("libelle", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public PeriodeComptableServiceImpl(PeriodeComptableRepository repository, PeriodeComptableMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
