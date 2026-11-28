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
 * Données reçues du frontend pour demandes congés.
 */
public class DemandeCongeRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    private Long congeId;

    @Size(max = 50)
    private String numeroDemande;

    @NotBlank(message = "Type conge est obligatoire")
    @Pattern(regexp = "ANNUEL|MALADIE|MATERNITE|PATERNITE|EXCEPTIONNEL|AUTRE", message = "Valeurs autorisées : ANNUEL, MALADIE, MATERNITE, PATERNITE, EXCEPTIONNEL, AUTRE")
    private String typeConge;

    private LocalDate dateDemande;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "Date fin est obligatoire")
    private LocalDate dateFin;

    @NotNull(message = "Nombre jours est obligatoire")
    private BigDecimal nombreJours;

    private String motif;

    @Size(max = 255)
    private String adressePendantConge;

    @Size(max = 30)
    private String telephoneContact;

    @Pattern(regexp = "BROUILLON|SOUMISE|APPROUVEE|REJETEE|ANNULEE", message = "Valeurs autorisées : BROUILLON, SOUMISE, APPROUVEE, REJETEE, ANNULEE")
    private String statut;

    private LocalDateTime soumisLe;

    private Long approuvePar;

    private LocalDateTime dateApprobation;

    private String motifRejet;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getEmployeId() {
        return employeId;
    }

    public void setEmployeId(Long employeId) {
        this.employeId = employeId;
    }

    public Long getCongeId() {
        return congeId;
    }

    public void setCongeId(Long congeId) {
        this.congeId = congeId;
    }

    public String getNumeroDemande() {
        return numeroDemande;
    }

    public void setNumeroDemande(String numeroDemande) {
        this.numeroDemande = numeroDemande;
    }

    public String getTypeConge() {
        return typeConge;
    }

    public void setTypeConge(String typeConge) {
        this.typeConge = typeConge;
    }

    public LocalDate getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDate dateDemande) {
        this.dateDemande = dateDemande;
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

    public BigDecimal getNombreJours() {
        return nombreJours;
    }

    public void setNombreJours(BigDecimal nombreJours) {
        this.nombreJours = nombreJours;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getAdressePendantConge() {
        return adressePendantConge;
    }

    public void setAdressePendantConge(String adressePendantConge) {
        this.adressePendantConge = adressePendantConge;
    }

    public String getTelephoneContact() {
        return telephoneContact;
    }

    public void setTelephoneContact(String telephoneContact) {
        this.telephoneContact = telephoneContact;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDateTime getSoumisLe() {
        return soumisLe;
    }

    public void setSoumisLe(LocalDateTime soumisLe) {
        this.soumisLe = soumisLe;
    }

    public Long getApprouvePar() {
        return approuvePar;
    }

    public void setApprouvePar(Long approuvePar) {
        this.approuvePar = approuvePar;
    }

    public LocalDateTime getDateApprobation() {
        return dateApprobation;
    }

    public void setDateApprobation(LocalDateTime dateApprobation) {
        this.dateApprobation = dateApprobation;
    }

    public String getMotifRejet() {
        return motifRejet;
    }

    public void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }
}
