// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Jetons rafraîchissement — table `jetons_rafraichissement`.
 */
@Entity
@Table(name = "jetons_rafraichissement")
public class JetonRafraichissement extends BaseEntity {

    @Column(name = "utilisateur_id", nullable = false)
    private Long utilisateurId;

    @Column(name = "session_utilisateur_id", nullable = false)
    private Long sessionUtilisateurId;

    @Column(name = "jeton_hash", nullable = false)
    private String jetonHash;

    @Column(name = "date_creation", nullable = false)
    private LocalDateTime dateCreation;

    @Column(name = "date_expiration", nullable = false)
    private LocalDateTime dateExpiration;

    @Column(name = "date_revocation")
    private LocalDateTime dateRevocation;

    @Column(name = "remplace_par_id")
    private Long remplaceParId;

    @Column(name = "adresse_ip")
    private String adresseIp;

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getSessionUtilisateurId() {
        return sessionUtilisateurId;
    }

    public void setSessionUtilisateurId(Long sessionUtilisateurId) {
        this.sessionUtilisateurId = sessionUtilisateurId;
    }

    public String getJetonHash() {
        return jetonHash;
    }

    public void setJetonHash(String jetonHash) {
        this.jetonHash = jetonHash;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDateTime getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDateTime dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public LocalDateTime getDateRevocation() {
        return dateRevocation;
    }

    public void setDateRevocation(LocalDateTime dateRevocation) {
        this.dateRevocation = dateRevocation;
    }

    public Long getRemplaceParId() {
        return remplaceParId;
    }

    public void setRemplaceParId(Long remplaceParId) {
        this.remplaceParId = remplaceParId;
    }

    public String getAdresseIp() {
        return adresseIp;
    }

    public void setAdresseIp(String adresseIp) {
        this.adresseIp = adresseIp;
    }
}
