// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour règles alertes.
 */
public class RegleAlerteRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Nom est obligatoire")
    @Size(max = 150)
    private String nom;

    private String description;

    @NotBlank(message = "Module est obligatoire")
    @Size(max = 100)
    private String module;

    @NotBlank(message = "Type declencheur est obligatoire")
    @Pattern(regexp = "EVENEMENT|ECHEANCE|SEUIL|PLANIFIE|MANUEL", message = "Valeurs autorisées : EVENEMENT, ECHEANCE, SEUIL, PLANIFIE, MANUEL")
    private String typeDeclencheur;

    @Size(max = 150)
    private String evenementDeclencheur;

    private String conditionDeclenchement;

    private BigDecimal seuilValeur;

    @Size(max = 30)
    private String uniteSeuil;

    @Pattern(regexp = "IMMEDIATE|HORAIRE|QUOTIDIENNE|HEBDOMADAIRE|MENSUELLE", message = "Valeurs autorisées : IMMEDIATE, HORAIRE, QUOTIDIENNE, HEBDOMADAIRE, MENSUELLE")
    private String frequenceVerification;

    @NotBlank(message = "Niveau gravite est obligatoire")
    @Pattern(regexp = "INFO|FAIBLE|MOYEN|ELEVE|CRITIQUE", message = "Valeurs autorisées : INFO, FAIBLE, MOYEN, ELEVE, CRITIQUE")
    private String niveauGravite;

    @NotBlank(message = "Message modèle est obligatoire")
    private String messageModele;

    private String canalNotification;

    private LocalDateTime dateDebut;

    private LocalDateTime dateFin;

    private Boolean estActive;

    private Long creePar;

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

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getTypeDeclencheur() {
        return typeDeclencheur;
    }

    public void setTypeDeclencheur(String typeDeclencheur) {
        this.typeDeclencheur = typeDeclencheur;
    }

    public String getEvenementDeclencheur() {
        return evenementDeclencheur;
    }

    public void setEvenementDeclencheur(String evenementDeclencheur) {
        this.evenementDeclencheur = evenementDeclencheur;
    }

    public String getConditionDeclenchement() {
        return conditionDeclenchement;
    }

    public void setConditionDeclenchement(String conditionDeclenchement) {
        this.conditionDeclenchement = conditionDeclenchement;
    }

    public BigDecimal getSeuilValeur() {
        return seuilValeur;
    }

    public void setSeuilValeur(BigDecimal seuilValeur) {
        this.seuilValeur = seuilValeur;
    }

    public String getUniteSeuil() {
        return uniteSeuil;
    }

    public void setUniteSeuil(String uniteSeuil) {
        this.uniteSeuil = uniteSeuil;
    }

    public String getFrequenceVerification() {
        return frequenceVerification;
    }

    public void setFrequenceVerification(String frequenceVerification) {
        this.frequenceVerification = frequenceVerification;
    }

    public String getNiveauGravite() {
        return niveauGravite;
    }

    public void setNiveauGravite(String niveauGravite) {
        this.niveauGravite = niveauGravite;
    }

    public String getMessageModele() {
        return messageModele;
    }

    public void setMessageModele(String messageModele) {
        this.messageModele = messageModele;
    }

    public String getCanalNotification() {
        return canalNotification;
    }

    public void setCanalNotification(String canalNotification) {
        this.canalNotification = canalNotification;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }

    public Boolean getEstActive() {
        return estActive;
    }

    public void setEstActive(Boolean estActive) {
        this.estActive = estActive;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }
}
