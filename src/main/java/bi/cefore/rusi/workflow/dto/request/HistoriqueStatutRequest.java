// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour historique statuts.
 */
public class HistoriqueStatutRequest {

    private Long entiteId;

    @NotBlank(message = "Module source est obligatoire")
    @Size(max = 80)
    private String moduleSource;

    @NotBlank(message = "Table source est obligatoire")
    @Size(max = 100)
    private String tableSource;

    @NotNull(message = "Enregistrement est obligatoire")
    private Long enregistrementId;

    @Size(max = 40)
    private String ancienStatut;

    @NotBlank(message = "Nouveau statut est obligatoire")
    @Size(max = 40)
    private String nouveauStatut;

    private String motif;

    private Long modifiePar;

    private LocalDateTime dateModification;

    @Size(max = 45)
    private String adresseIp;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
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

    public String getAncienStatut() {
        return ancienStatut;
    }

    public void setAncienStatut(String ancienStatut) {
        this.ancienStatut = ancienStatut;
    }

    public String getNouveauStatut() {
        return nouveauStatut;
    }

    public void setNouveauStatut(String nouveauStatut) {
        this.nouveauStatut = nouveauStatut;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Long getModifiePar() {
        return modifiePar;
    }

    public void setModifiePar(Long modifiePar) {
        this.modifiePar = modifiePar;
    }

    public LocalDateTime getDateModification() {
        return dateModification;
    }

    public void setDateModification(LocalDateTime dateModification) {
        this.dateModification = dateModification;
    }

    public String getAdresseIp() {
        return adresseIp;
    }

    public void setAdresseIp(String adresseIp) {
        this.adresseIp = adresseIp;
    }
}
