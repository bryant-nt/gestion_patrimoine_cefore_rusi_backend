// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour avantages personnel.
 */
public class AvantagePersonnelRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    private Long rubriqueId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    @NotBlank(message = "Type avantage est obligatoire")
    @Pattern(regexp = "LOGEMENT|TRANSPORT|TELEPHONE|VEHICULE|ASSURANCE|AUTRE", message = "Valeurs autorisées : LOGEMENT, TRANSPORT, TELEPHONE, VEHICULE, ASSURANCE, AUTRE")
    private String typeAvantage;

    @NotNull(message = "Valeur est obligatoire")
    private BigDecimal valeur;

    private BigDecimal tauxBase;

    private Long deviseId;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @NotBlank(message = "Nature avantage est obligatoire")
    @Pattern(regexp = "MONETAIRE|EN_NATURE", message = "Valeurs autorisées : MONETAIRE, EN_NATURE")
    private String natureAvantage;

    @Pattern(regexp = "ACTIF|SUSPENDU|TERMINE", message = "Valeurs autorisées : ACTIF, SUSPENDU, TERMINE")
    private String statut;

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

    public Long getRubriqueId() {
        return rubriqueId;
    }

    public void setRubriqueId(Long rubriqueId) {
        this.rubriqueId = rubriqueId;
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

    public String getTypeAvantage() {
        return typeAvantage;
    }

    public void setTypeAvantage(String typeAvantage) {
        this.typeAvantage = typeAvantage;
    }

    public BigDecimal getValeur() {
        return valeur;
    }

    public void setValeur(BigDecimal valeur) {
        this.valeur = valeur;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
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

    public String getNatureAvantage() {
        return natureAvantage;
    }

    public void setNatureAvantage(String natureAvantage) {
        this.natureAvantage = natureAvantage;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public BigDecimal getTauxBase() {
        return tauxBase;
    }

    public void setTauxBase(BigDecimal tauxBase) {
        this.tauxBase = tauxBase;
    }
}
