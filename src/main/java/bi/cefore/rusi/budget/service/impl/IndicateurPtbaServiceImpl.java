// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.IndicateurPtbaRequest;
import bi.cefore.rusi.budget.dto.response.IndicateurPtbaResponse;
import bi.cefore.rusi.budget.entity.IndicateurPtba;
import bi.cefore.rusi.budget.mapper.IndicateurPtbaMapper;
import bi.cefore.rusi.budget.repository.IndicateurPtbaRepository;
import bi.cefore.rusi.budget.service.IndicateurPtbaService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de indicateurs ptba (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class IndicateurPtbaServiceImpl extends AbstractCrudService<IndicateurPtba, IndicateurPtbaRequest, IndicateurPtbaResponse> implements IndicateurPtbaService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("indicateurs_ptba", "budget", "INDICATEURS_PTBA")
            .entite("entiteId")
            .search("code", "libelle", "typeIndicateur", "frequenceMesure", "statut")
            .field("entiteId", FieldType.LONG)
            .field("activitePtbaId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeIndicateur", FieldType.STRING)
            .field("valeurCible", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("frequenceMesure", FieldType.STRING)
            .field("methodeCalcul", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public IndicateurPtbaServiceImpl(IndicateurPtbaRepository repository, IndicateurPtbaMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
