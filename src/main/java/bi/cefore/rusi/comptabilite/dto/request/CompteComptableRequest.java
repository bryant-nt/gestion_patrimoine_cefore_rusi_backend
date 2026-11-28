// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour comptes comptables.
 */
public class CompteComptableRequest {

    private Long planComptableId;

    private Long compteParentId;

    @Size(max = 30)
    private String numeroCompte;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    @NotBlank(message = "Classe est obligatoire")
    @Size(max = 10)
    private String classe;

    @NotBlank(message = "Type compte est obligatoire")
    @Size(max = 30)
    private String typeCompte;

    @Size(max = 20)
    private String natureSolde;

    private Boolean accepteEcriture;

    private Boolean exigeTiers;

    private Boolean exigeAnalytique;

    private Boolean estCollectif;

    private Boolean estActif;

    public Long getPlanComptableId() {
        return planComptableId;
    }

    public void setPlanComptableId(Long planComptableId) {
        this.planComptableId = planComptableId;
    }

    public Long getCompteParentId() {
        return compteParentId;
    }

    public void setCompteParentId(Long compteParentId) {
        this.compteParentId = compteParentId;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }

    public void setNumeroCompte(String numeroCompte) {
        this.numeroCompte = numeroCompte;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public String getTypeCompte() {
        return typeCompte;
    }

    public void setTypeCompte(String typeCompte) {
        this.typeCompte = typeCompte;
    }

    public String getNatureSolde() {
        return natureSolde;
    }

    public void setNatureSolde(String natureSolde) {
        this.natureSolde = natureSolde;
    }

    public Boolean getAccepteEcriture() {
        return accepteEcriture;
    }

    public void setAccepteEcriture(Boolean accepteEcriture) {
        this.accepteEcriture = accepteEcriture;
    }

    public Boolean getExigeTiers() {
        return exigeTiers;
    }

    public void setExigeTiers(Boolean exigeTiers) {
        this.exigeTiers = exigeTiers;
    }

    public Boolean getExigeAnalytique() {
        return exigeAnalytique;
    }

    public void setExigeAnalytique(Boolean exigeAnalytique) {
        this.exigeAnalytique = exigeAnalytique;
    }

    public Boolean getEstCollectif() {
        return estCollectif;
    }

    public void setEstCollectif(Boolean estCollectif) {
        this.estCollectif = estCollectif;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
