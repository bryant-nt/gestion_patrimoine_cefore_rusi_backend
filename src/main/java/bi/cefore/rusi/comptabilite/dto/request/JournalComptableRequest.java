// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour journaux comptables.
 */
public class JournalComptableRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 20)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    @NotBlank(message = "Type journal est obligatoire")
    @Size(max = 30)
    private String typeJournal;

    private Long compteContrepartieId;

    private Long numerotationId;

    private Boolean estAutomatique;

    private Boolean estActif;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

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

    public String getTypeJournal() {
        return typeJournal;
    }

    public void setTypeJournal(String typeJournal) {
        this.typeJournal = typeJournal;
    }

    public Long getCompteContrepartieId() {
        return compteContrepartieId;
    }

    public void setCompteContrepartieId(Long compteContrepartieId) {
        this.compteContrepartieId = compteContrepartieId;
    }

    public Long getNumerotationId() {
        return numerotationId;
    }

    public void setNumerotationId(Long numerotationId) {
        this.numerotationId = numerotationId;
    }

    public Boolean getEstAutomatique() {
        return estAutomatique;
    }

    public void setEstAutomatique(Boolean estAutomatique) {
        this.estAutomatique = estAutomatique;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
