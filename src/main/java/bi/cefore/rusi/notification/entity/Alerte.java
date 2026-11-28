// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Alertes — table `alertes`.
 */
@Entity
@Table(name = "alertes")
public class Alerte extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "regle_alerte_id")
    private Long regleAlerteId;

    @Column(name = "code_alerte", nullable = false)
    private String codeAlerte;

    @Column(name = "titre", nullable = false)
    private String titre;

    @Column(name = "message", nullable = false)
    private String message;

    @Column(name = "module_source", nullable = false)
    private String moduleSource;

    @Column(name = "table_source")
    private String tableSource;

    @Column(name = "enregistrement_id")
    private Long enregistrementId;

    @Column(name = "niveau_gravite", nullable = false)
    private String niveauGravite;

    @Column(name = "statut", nullable = false)
    private String statut = "NOUVELLE";

    @Column(name = "destinataire_id")
    private Long destinataireId;

    @Column(name = "date_generation", nullable = false)
    private LocalDateTime dateGeneration;

    @Column(name = "date_lecture")
    private LocalDateTime dateLecture;

    @Column(name = "date_traitement")
    private LocalDateTime dateTraitement;

    @Column(name = "traitee_par")
    private Long traiteePar;

    @Column(name = "commentaire_traitement")
    private String commentaireTraitement;

    @Column(name = "donnees_contexte", columnDefinition = "json")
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
