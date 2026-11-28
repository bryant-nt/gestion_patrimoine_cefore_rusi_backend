// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour périodes application paie.
 */
public class PeriodeApplicationPaieRequest {

    private Long entiteId;

    @NotBlank(message = "Type parametre est obligatoire")
    @Pattern(regexp = "RUBRIQUE|BAREME|COTISATION|FISCALITE|REGLE", message = "Valeurs autorisées : RUBRIQUE, BAREME, COTISATION, FISCALITE, REGLE")
    private String typeParametre;

    @NotNull(message = "Parametre est obligatoire")
    private Long parametreId;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    private String commentaire;

    private Long creePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public String getTypeParametre() {
        return typeParametre;
    }

    public void setTypeParametre(String typeParametre) {
        this.typeParametre = typeParametre;
    }

    public Long getParametreId() {
        return parametreId;
    }

    public void setParametreId(Long parametreId) {
        this.parametreId = parametreId;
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

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }
}
