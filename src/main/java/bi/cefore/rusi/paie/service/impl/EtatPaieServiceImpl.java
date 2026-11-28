// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.EtatPaieRequest;
import bi.cefore.rusi.paie.dto.response.EtatPaieResponse;
import bi.cefore.rusi.paie.entity.EtatPaie;
import bi.cefore.rusi.paie.mapper.EtatPaieMapper;
import bi.cefore.rusi.paie.repository.EtatPaieRepository;
import bi.cefore.rusi.paie.service.EtatPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de états paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EtatPaieServiceImpl extends AbstractCrudService<EtatPaie, EtatPaieRequest, EtatPaieResponse> implements EtatPaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("etats_paie", "paie", "ETATS_PAIE")
            .entite("entiteId")
            .search("codeEtat", "libelle", "typeEtat", "cheminFichier", "formatFichier")
            .field("entiteId", FieldType.LONG)
            .field("periodePaieId", FieldType.LONG)
            .field("lotPaieId", FieldType.LONG)
            .field("codeEtat", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeEtat", FieldType.STRING)
            .field("nombreEmployes", FieldType.INTEGER)
            .field("totalBrut", FieldType.DECIMAL)
            .field("totalCotisations", FieldType.DECIMAL)
            .field("totalImpots", FieldType.DECIMAL)
            .field("totalNet", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("cheminFichier", FieldType.STRING)
            .field("formatFichier", FieldType.STRING)
            .field("generePar", FieldType.LONG)
            .field("dateGeneration", FieldType.DATETIME)
            .sensible()
            .build();

    public EtatPaieServiceImpl(EtatPaieRepository repository, EtatPaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
