// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.JournalComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.JournalComptableResponse;
import bi.cefore.rusi.comptabilite.entity.JournalComptable;
import bi.cefore.rusi.comptabilite.mapper.JournalComptableMapper;
import bi.cefore.rusi.comptabilite.repository.JournalComptableRepository;
import bi.cefore.rusi.comptabilite.service.JournalComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de journaux comptables (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class JournalComptableServiceImpl extends AbstractCrudService<JournalComptable, JournalComptableRequest, JournalComptableResponse> implements JournalComptableService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("journaux_comptables", "comptabilite", "JOURNAUX_COMPTABLES")
            .entite("entiteId")
            .search("code", "libelle", "typeJournal")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeJournal", FieldType.STRING)
            .field("compteContrepartieId", FieldType.LONG)
            .field("numerotationId", FieldType.LONG)
            .field("estAutomatique", FieldType.BOOLEAN)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    public JournalComptableServiceImpl(JournalComptableRepository repository, JournalComptableMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
