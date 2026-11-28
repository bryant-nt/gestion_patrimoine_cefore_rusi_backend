// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour calendriers travail.
 */
public class CalendrierTravailRequest {

    private Long entiteId;

    @NotNull(message = "Annee est obligatoire")
    private Integer annee;

    @NotNull(message = "Date jour est obligatoire")
    private LocalDate dateJour;

    @Size(max = 150)
    private String libelle;

    @NotBlank(message = "Type jour est obligatoire")
    @Pattern(regexp = "OUVRABLE|WEEK_END|FERIE|EXCEPTIONNEL", message = "Valeurs autorisées : OUVRABLE, WEEK_END, FERIE, EXCEPTIONNEL")
    private String typeJour;

    private Boolean estTravaille;

    private BigDecimal nombreHeures;

    private String commentaire;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Integer getAnnee() {
        return annee;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
    }

    public LocalDate getDateJour() {
        return dateJour;
    }

    public void setDateJour(LocalDate dateJour) {
        this.dateJour = dateJour;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeJour() {
        return typeJour;
    }

    public void setTypeJour(String typeJour) {
        this.typeJour = typeJour;
    }

    public Boolean getEstTravaille() {
        return estTravaille;
    }

    public void setEstTravaille(Boolean estTravaille) {
        this.estTravaille = estTravaille;
    }

    public BigDecimal getNombreHeures() {
        return nombreHeures;
    }

    public void setNombreHeures(BigDecimal nombreHeures) {
        this.nombreHeures = nombreHeures;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
}
