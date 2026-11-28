// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour alertes.
 */
public class AlerteRequest {

    private Long entiteId;

    private Long regleAlerteId;

    @NotBlank(message = "Code alerte est obligatoire")
    @Size(max = 100)
    private String codeAlerte;

    @NotBlank(message = "Titre est obligatoire")
    @Size(max = 200)
    private String titre;

    @NotBlank(message = "Message est obligatoire")
    private String message;

    @NotBlank(message = "Module source est obligatoire")
    @Size(max = 100)
    private String moduleSource;

    @Size(max = 100)
    private String tableSource;

    private Long enregistrementId;

    @NotBlank(message = "Niveau gravite est obligatoire")
    @Pattern(regexp = "INFO|FAIBLE|MOYEN|ELEVE|CRITIQUE", message = "Valeurs autorisées : INFO, FAIBLE, MOYEN, ELEVE, CRITIQUE")
    private String niveauGravite;

    @Pattern(regexp = "NOUVELLE|EN_COURS|TRAITEE|IGNOREE|EXPIREE", message = "Valeurs autorisées : NOUVELLE, EN_COURS, TRAITEE, IGNOREE, EXPIREE")
    private String statut;

    private Long destinataireId;

    private LocalDateTime dateGeneration;

    private LocalDateTime dateLecture;

    private LocalDateTime dateTraitement;

    private Long traiteePar;

    private String commentaireTraitement;

    private String donneesContexte;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getRegleAlerteId() {
        return regleAlerteId;
    }

    public void setRegleAlerteId(Long regleAlerteId) {
        this.regleAlerteId = regleAlerteId;
    }

    public String getCodeAlerte() {
        return codeAlerte;
    }

    public void setCodeAlerte(String codeAlerte) {
        this.codeAlerte = codeAlerte;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getModuleSource() {
        return moduleSource;
    }

    public void setModuleSource(String moduleSource) {
        this.moduleSource = moduleSource;
    }

    public String getTableSource() {
        return tableSource;
    }

    public void setTableSource(String tableSource) {
        this.tableSource = tableSource;
    }

    public Long getEnregistrementId() {
        return enregistrementId;
    }

    public void setEnregistrementId(Long enregistrementId) {
        this.enregistrementId = enregistrementId;
    }

    public String getNiveauGravite() {
        return niveauGravite;
    }

    public void setNiveauGravite(String niveauGravite) {
        this.niveauGravite = niveauGravite;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getDestinataireId() {
        return destinataireId;
    }

    public void setDestinataireId(Long destinataireId) {
        this.destinataireId = destinataireId;
    }

    public LocalDateTime getDateGeneration() {
        return dateGeneration;
    }

    public void setDateGeneration(LocalDateTime dateGeneration) {
        this.dateGeneration = dateGeneration;
    }

    public LocalDateTime getDateLecture() {
        return dateLecture;
    }

    public void setDateLecture(LocalDateTime dateLecture) {
        this.dateLecture = dateLecture;
    }

    public LocalDateTime getDateTraitement() {
        return dateTraitement;
    }

    public void setDateTraitement(LocalDateTime dateTraitement) {
        this.dateTraitement = dateTraitement;
    }

    public Long getTraiteePar() {
        return traiteePar;
    }

    public void setTraiteePar(Long traiteePar) {
        this.traiteePar = traiteePar;
    }

    public String getCommentaireTraitement() {
        return commentaireTraitement;
    }

    public void setCommentaireTraitement(String commentaireTraitement) {
        this.commentaireTraitement = commentaireTraitement;
    }

    public String getDonneesContexte() {
        return donneesContexte;
    }

    public void setDonneesContexte(String donneesContexte) {
        this.donneesContexte = donneesContexte;
    }
}
