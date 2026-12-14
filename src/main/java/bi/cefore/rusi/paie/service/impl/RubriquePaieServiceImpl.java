// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.RubriquePaieRequest;
import bi.cefore.rusi.paie.dto.response.RubriquePaieResponse;
import bi.cefore.rusi.paie.entity.RubriquePaie;
import bi.cefore.rusi.paie.mapper.RubriquePaieMapper;
import bi.cefore.rusi.paie.repository.RubriquePaieRepository;
import bi.cefore.rusi.paie.service.RubriquePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de rubriques paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RubriquePaieServiceImpl extends AbstractCrudService<RubriquePaie, RubriquePaieRequest, RubriquePaieResponse> implements RubriquePaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("rubriques_paie", "paie", "RUBRIQUES_PAIE")
            .entite("entiteId")
            .search("code", "libelle", "nature")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("categorieRubriqueId", FieldType.LONG)
            .field("modeCalculId", FieldType.LONG)
            .field("nature", FieldType.STRING)
            .field("formuleCalcul", FieldType.STRING)
            .field("estImposable", FieldType.BOOLEAN)
            .field("tauxImposable", FieldType.DECIMAL)
            .field("estCotisable", FieldType.BOOLEAN)
            .field("entreDansBrut", FieldType.BOOLEAN)
            .field("entreDansNet", FieldType.BOOLEAN)
            .field("estRecurrente", FieldType.BOOLEAN)
            .field("ordreAffichage", FieldType.INTEGER)
            .field("compteComptableId", FieldType.LONG)
            .field("estActif", FieldType.BOOLEAN)
            .sensible()
            .build();

    public RubriquePaieServiceImpl(RubriquePaieRepository repository, RubriquePaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
