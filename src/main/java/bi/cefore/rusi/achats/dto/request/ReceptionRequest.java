// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour réceptions.
 */
public class ReceptionRequest {

    private Long entiteId;

    @NotNull(message = "Commande achat est obligatoire")
    private Long commandeAchatId;

    @Size(max = 50)
    private String numeroReception;

    private LocalDateTime dateReception;

    @NotBlank(message = "Type réception est obligatoire")
    @Size(max = 30)
    private String typeReception;

    @Size(max = 255)
    private String lieuReception;

    @Size(max = 255)
    private String livreur;

    @Size(max = 100)
    private String referenceBonLivraison;

    @NotBlank(message = "Conformite globale est obligatoire")
    @Size(max = 30)
    private String conformiteGlobale;

    private String observations;

    @Size(max = 30)
    private String statut;

    private Long receptionnePar;

    private Long controlePar;

    private LocalDateTime dateControle;

    private Long documentId;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCommandeAchatId() {
        return commandeAchatId;
    }

    public void setCommandeAchatId(Long commandeAchatId) {
        this.commandeAchatId = commandeAchatId;
    }

    public String getNumeroReception() {
        return numeroReception;
    }

    public void setNumeroReception(String numeroReception) {
        this.numeroReception = numeroReception;
    }

    public LocalDateTime getDateReception() {
        return dateReception;
    }

    public void setDateReception(LocalDateTime dateReception) {
        this.dateReception = dateReception;
    }

    public String getTypeReception() {
        return typeReception;
    }

    public void setTypeReception(String typeReception) {
        this.typeReception = typeReception;
    }

    public String getLieuReception() {
        return lieuReception;
    }

    public void setLieuReception(String lieuReception) {
        this.lieuReception = lieuReception;
    }

    public String getLivreur() {
        return livreur;
    }

    public void setLivreur(String livreur) {
        this.livreur = livreur;
    }

    public String getReferenceBonLivraison() {
        return referenceBonLivraison;
    }

    public void setReferenceBonLivraison(String referenceBonLivraison) {
        this.referenceBonLivraison = referenceBonLivraison;
    }

    public String getConformiteGlobale() {
        return conformiteGlobale;
    }

    public void setConformiteGlobale(String conformiteGlobale) {
        this.conformiteGlobale = conformiteGlobale;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getReceptionnePar() {
        return receptionnePar;
    }

    public void setReceptionnePar(Long receptionnePar) {
        this.receptionnePar = receptionnePar;
    }

    public Long getControlePar() {
        return controlePar;
    }

    public void setControlePar(Long controlePar) {
        this.controlePar = controlePar;
    }

    public LocalDateTime getDateControle() {
        return dateControle;
    }

    public void setDateControle(LocalDateTime dateControle) {
        this.dateControle = dateControle;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }
}
