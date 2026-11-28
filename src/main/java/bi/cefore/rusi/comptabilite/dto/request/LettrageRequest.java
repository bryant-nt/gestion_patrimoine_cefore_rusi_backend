// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour lettrages.
 */
public class LettrageRequest {

    private Long entiteId;

    private Long compteComptableId;

    @NotBlank(message = "Code lettrage est obligatoire")
    @Size(max = 50)
    private String codeLettrage;

    @NotNull(message = "Date lettrage est obligatoire")
    private LocalDate dateLettrage;

    @NotBlank(message = "Type lettrage est obligatoire")
    @Size(max = 30)
    private String typeLettrage;

    @Size(max = 30)
    private String statut;

    private Long utilisateurId;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public String getCodeLettrage() {
        return codeLettrage;
    }

    public void setCodeLettrage(String codeLettrage) {
        this.codeLettrage = codeLettrage;
    }

    public LocalDate getDateLettrage() {
        return dateLettrage;
    }

    public void setDateLettrage(LocalDate dateLettrage) {
        this.dateLettrage = dateLettrage;
    }

    public String getTypeLettrage() {
        return typeLettrage;
    }

    public void setTypeLettrage(String typeLettrage) {
        this.typeLettrage = typeLettrage;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }
}
