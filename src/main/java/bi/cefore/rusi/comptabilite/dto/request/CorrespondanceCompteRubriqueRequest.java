// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour correspondances comptes rubriques.
 */
public class CorrespondanceCompteRubriqueRequest {

    private Long entiteId;

    @NotBlank(message = "Type rubrique est obligatoire")
    @Size(max = 50)
    private String typeRubrique;

    @NotBlank(message = "Code rubrique est obligatoire")
    @Size(max = 60)
    private String codeRubrique;

    @Size(max = 200)
    private String libelleRubrique;

    @NotNull(message = "Compte comptable est obligatoire")
    private Long compteComptableId;

    @Pattern(regexp = "DEBIT|CREDIT|SOLDE", message = "Valeurs autorisées : DEBIT, CREDIT, SOLDE")
    private String sens;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    @Size(max = 20)
    private String statut;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public String getTypeRubrique() {
        return typeRubrique;
    }

    public void setTypeRubrique(String typeRubrique) {
        this.typeRubrique = typeRubrique;
    }

    public String getCodeRubrique() {
        return codeRubrique;
    }

    public void setCodeRubrique(String codeRubrique) {
        this.codeRubrique = codeRubrique;
    }

    public String getLibelleRubrique() {
        return libelleRubrique;
    }

    public void setLibelleRubrique(String libelleRubrique) {
        this.libelleRubrique = libelleRubrique;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public String getSens() {
        return sens;
    }

    public void setSens(String sens) {
        this.sens = sens;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
