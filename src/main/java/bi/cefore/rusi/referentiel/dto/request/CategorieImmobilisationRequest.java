// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour catégories immobilisations.
 */
public class CategorieImmobilisationRequest {

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    private Integer dureeAmortissementMois;

    @Size(max = 50)
    private String methodeAmortissement;

    private Long compteImmobilisationId;

    private Long compteAmortissementId;

    private Long compteChargeId;

    @Size(max = 20)
    private String statut;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Integer getDureeAmortissementMois() {
        return dureeAmortissementMois;
    }

    public void setDureeAmortissementMois(Integer dureeAmortissementMois) {
        this.dureeAmortissementMois = dureeAmortissementMois;
    }

    public String getMethodeAmortissement() {
        return methodeAmortissement;
    }

    public void setMethodeAmortissement(String methodeAmortissement) {
        this.methodeAmortissement = methodeAmortissement;
    }

    public Long getCompteImmobilisationId() {
        return compteImmobilisationId;
    }

    public void setCompteImmobilisationId(Long compteImmobilisationId) {
        this.compteImmobilisationId = compteImmobilisationId;
    }

    public Long getCompteAmortissementId() {
        return compteAmortissementId;
    }

    public void setCompteAmortissementId(Long compteAmortissementId) {
        this.compteAmortissementId = compteAmortissementId;
    }

    public Long getCompteChargeId() {
        return compteChargeId;
    }

    public void setCompteChargeId(Long compteChargeId) {
        this.compteChargeId = compteChargeId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
