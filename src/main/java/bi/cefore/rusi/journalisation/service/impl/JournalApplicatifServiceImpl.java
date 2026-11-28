// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.journalisation.service.impl;

import bi.cefore.rusi.journalisation.dto.request.JournalApplicatifRequest;
import bi.cefore.rusi.journalisation.dto.response.JournalApplicatifResponse;
import bi.cefore.rusi.journalisation.entity.JournalApplicatif;
import bi.cefore.rusi.journalisation.mapper.JournalApplicatifMapper;
import bi.cefore.rusi.journalisation.repository.JournalApplicatifRepository;
import bi.cefore.rusi.journalisation.service.JournalApplicatifService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de journaux applicatifs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class JournalApplicatifServiceImpl extends AbstractCrudService<JournalApplicatif, JournalApplicatifRequest, JournalApplicatifResponse> implements JournalApplicatifService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("journaux_applicatifs", "journalisation", "JOURNAUX_APPLICATIFS")
            .entite("entiteId")
            .search("niveau", "composant", "module", "evenement", "exceptionClasse", "adresseIp", "identifiantCorrelation", "source")
            .field("entiteId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("niveau", FieldType.STRING)
            .field("composant", FieldType.STRING)
            .field("module", FieldType.STRING)
            .field("evenement", FieldType.STRING)
            .field("message", FieldType.STRING)
            .field("exceptionClasse", FieldType.STRING)
            .field("exceptionMessage", FieldType.STRING)
            .field("stackTrace", FieldType.STRING)
            .field("adresseIp", FieldType.STRING)
            .field("identifiantCorrelation", FieldType.STRING)
            .field("donneesContexte", FieldType.STRING)
            .field("dateEvenement", FieldType.DATETIME)
            .field("source", FieldType.STRING)
            .field("methodeHttp", FieldType.STRING)
            .field("urlChemin", FieldType.STRING)
            .field("statutHttp", FieldType.INTEGER)
            .field("dureeMs", FieldType.LONG)
            .field("userAgent", FieldType.STRING)
            .field("sessionUtilisateurId", FieldType.LONG)
            .field("versionApplication", FieldType.STRING)
            .field("environnement", FieldType.STRING)
            .lectureSeule()
            .build();

    public JournalApplicatifServiceImpl(JournalApplicatifRepository repository, JournalApplicatifMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
