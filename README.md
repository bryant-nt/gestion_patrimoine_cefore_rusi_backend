# CEFORE-RUSI — Backend Spring Boot

Java 17 · Spring Boot 3.3 · Spring Security (JWT) · JPA/Hibernate · JdbcTemplate · MySQL 8 · Flyway · OpenAPI.

```bash
mvn spring-boot:run                       # profil dev par défaut
mvn -DskipTests package && java -jar target/cefore-rusi-backend-1.0.0.jar --spring.profiles.active=prod
```

Variables d'environnement : voir `.env.example`. Documentation interactive : `/swagger-ui.html` (désactivée en production).

## Organisation du code (`bi.cefore.rusi`)

- `config` — sécurité, CORS, JPA, Jackson, stockage, tâches asynchrones et planifiées, propriétés `cefore.*`
- `security` — JWT, authentification, MFA, sessions, mots de passe, autorisations (`PermissionChecker`, périmètre par entité)
- `shared` — entité de base, CRUD générique (service, contrôleur, spécifications de recherche), réponses, exceptions, utilitaires, exports
- un paquet par module (`organisation`, `referentiel`, `exercice`, `comptabilite`, `budget`, `tresorerie`, `achats`, `ventes`, `stocks`,
  `patrimoine`, `rh`, `paie`, `declaration`, `analytique`, `projets`, `previsions`, `ged`, `workflow`, `signature`, `notification`,
  `audit`, `journalisation`, `reporting`) avec `entity`, `dto/request`, `dto/response`, `mapper`, `repository`, `service`, `controller`
  et, pour les opérations métier, des services et contrôleurs `*Operations*`.

API CRUD : `/api/v1/{module}/{table}` (+ `/options`, `/export`, `/{id}/restaurer`). Opérations métier : `/api/v1/{module}/operations/...`,
saisie comptable `/api/v1/comptabilite/saisie`, états `/api/v1/comptabilite/etats`, tableau de bord `/api/v1/reporting/tableau-de-bord`.

Migrations : `src/main/resources/db/migration/V1..V21` (V20 données initiales, V21 permissions et rôles).
