// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour historique affectations personnel.
 */
public class HistoriqueAffectationPersonnelRequest {

    private Long entiteId;

    @NotNull(message = "Affectation est obligatoire")
    private Long affectationId;

    private Long ancienServiceId;

    private Long nouveauServiceId;

    private Long ancienPosteId;

    private Long nouveauPosteId;

    private LocalDateTime dateChangement;

    private String motif;

    private Long modifiePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getAffectationId() {
        return affectationId;
    }

    public void setAffectationId(Long affectationId) {
        this.affectationId = affectationId;
    }

    public Long getAncienServiceId() {
        return ancienServiceId;
    }

    public void setAncienServiceId(Long ancienServiceId) {
        this.ancienServiceId = ancienServiceId;
    }

    public Long getNouveauServiceId() {
        return nouveauServiceId;
    }

    public void setNouveauServiceId(Long nouveauServiceId) {
        this.nouveauServiceId = nouveauServiceId;
    }

    public Long getAncienPosteId() {
        return ancienPosteId;
    }

    public void setAncienPosteId(Long ancienPosteId) {
        this.ancienPosteId = ancienPosteId;
    }

    public Long getNouveauPosteId() {
        return nouveauPosteId;
    }

    public void setNouveauPosteId(Long nouveauPosteId) {
        this.nouveauPosteId = nouveauPosteId;
    }

    public LocalDateTime getDateChangement() {
        return dateChangement;
    }

    public void setDateChangement(LocalDateTime dateChangement) {
        this.dateChangement = dateChangement;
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
}
