package bi.cefore.rusi.config;

import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Paramètres applicatifs externalisés (préfixe « cefore » dans application.yml).
 * Les secrets proviennent des variables d'environnement.
 */
@ConfigurationProperties(prefix = "cefore")
public class ApplicationProperties {

    private final Jwt jwt = new Jwt();
    private final Cors cors = new Cors();
    private final Stockage stockage = new Stockage();
    private final Securite securite = new Securite();
    private final Application application = new Application();

    public Jwt getJwt() {
        return jwt;
    }

    public Cors getCors() {
        return cors;
    }

    public Stockage getStockage() {
        return stockage;
    }

    public Securite getSecurite() {
        return securite;
    }

    public Application getApplication() {
        return application;
    }

    /** Jetons JWT. */
    public static class Jwt {
        private String secret = "change-me-change-me-change-me-change-me-change-me-64";
        private long accessTokenMinutes = 15;
        private long refreshTokenJours = 7;
        private String emetteur = "cefore-rusi";

        public String getSecret() {
            return secret;
        }

        public void setSecret(String secret) {
            this.secret = secret;
        }

        public long getAccessTokenMinutes() {
            return accessTokenMinutes;
        }

        public void setAccessTokenMinutes(long accessTokenMinutes) {
            this.accessTokenMinutes = accessTokenMinutes;
        }

        public long getRefreshTokenJours() {
            return refreshTokenJours;
        }

        public void setRefreshTokenJours(long refreshTokenJours) {
            this.refreshTokenJours = refreshTokenJours;
        }

        public String getEmetteur() {
            return emetteur;
        }

        public void setEmetteur(String emetteur) {
            this.emetteur = emetteur;
        }
    }

    /** Origines autorisées (frontend Angular). */
    public static class Cors {
        private List<String> origines = new ArrayList<>(List.of("http://localhost:4200"));

        public List<String> getOrigines() {
            return origines;
        }

        public void setOrigines(List<String> origines) {
            this.origines = origines;
        }
    }

    /** Stockage documentaire. */
    public static class Stockage {
        private String chemin = "./stockage";
        private long tailleMaxOctets = 20L * 1024 * 1024;

        public String getChemin() {
            return chemin;
        }

        public void setChemin(String chemin) {
            this.chemin = chemin;
        }

        public long getTailleMaxOctets() {
            return tailleMaxOctets;
        }

        public void setTailleMaxOctets(long tailleMaxOctets) {
            this.tailleMaxOctets = tailleMaxOctets;
        }
    }

    /** Sécurité des données. */
    public static class Securite {
        private String cleChiffrement = "";
        private int tentativesMax = 5;
        private int dureeBlocageMinutes = 15;

        public String getCleChiffrement() {
            return cleChiffrement;
        }

        public void setCleChiffrement(String cleChiffrement) {
            this.cleChiffrement = cleChiffrement;
        }

        public int getTentativesMax() {
            return tentativesMax;
        }

        public void setTentativesMax(int tentativesMax) {
            this.tentativesMax = tentativesMax;
        }

        public int getDureeBlocageMinutes() {
            return dureeBlocageMinutes;
        }

        public void setDureeBlocageMinutes(int dureeBlocageMinutes) {
            this.dureeBlocageMinutes = dureeBlocageMinutes;
        }
    }

    /** Identification de l'application. */
    public static class Application {
        private String version = "1.0.0";
        private String environnement = "developpement";
        private String urlFrontend = "http://localhost:4200";

        public String getVersion() {
            return version;
        }

        public void setVersion(String version) {
            this.version = version;
        }

        public String getEnvironnement() {
            return environnement;
        }

        public void setEnvironnement(String environnement) {
            this.environnement = environnement;
        }

        public String getUrlFrontend() {
            return urlFrontend;
        }

        public void setUrlFrontend(String urlFrontend) {
            this.urlFrontend = urlFrontend;
        }
    }
}
