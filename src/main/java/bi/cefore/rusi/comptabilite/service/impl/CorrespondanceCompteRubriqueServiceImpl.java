// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.CorrespondanceCompteRubriqueRequest;
import bi.cefore.rusi.comptabilite.dto.response.CorrespondanceCompteRubriqueResponse;
import bi.cefore.rusi.comptabilite.entity.CorrespondanceCompteRubrique;
import bi.cefore.rusi.comptabilite.mapper.CorrespondanceCompteRubriqueMapper;
import bi.cefore.rusi.comptabilite.repository.CorrespondanceCompteRubriqueRepository;
import bi.cefore.rusi.comptabilite.service.CorrespondanceCompteRubriqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de correspondances comptes rubriques (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CorrespondanceCompteRubriqueServiceImpl extends AbstractCrudService<CorrespondanceCompteRubrique, CorrespondanceCompteRubriqueRequest, CorrespondanceCompteRubriqueResponse> implements CorrespondanceCompteRubriqueService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("correspondances_comptes_rubriques", "comptabilite", "CORRESPONDANCES_COMPTES_RUBRIQUES")
            .entite("entiteId")
            .search("typeRubrique", "codeRubrique", "libelleRubrique", "sens", "statut")
            .field("entiteId", FieldType.LONG)
            .field("typeRubrique", FieldType.STRING)
            .field("codeRubrique", FieldType.STRING)
            .field("libelleRubrique", FieldType.STRING)
            .field("compteComptableId", FieldType.LONG)
            .field("sens", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public CorrespondanceCompteRubriqueServiceImpl(CorrespondanceCompteRubriqueRepository repository, CorrespondanceCompteRubriqueMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
