# Backend

Microservices (générés à partir du monolithe `awd-monolith` de l'Atelier 1) :

| Dossier | Techno | Port | Base | Nom Eureka |
|---|---|---|---|---|
| eureka | Spring Boot | 8761 | – | – |
| gateway | Spring Cloud Gateway | 9000 | – | GATEWAY |
| candidat | Spring Boot | 8081 | H2 (mémoire, données dans `data.sql`) | CANDIDAT |
| job | Spring Boot | 8082 | MySQL `job_db` (`job/database/job_db.sql`) | JOB |
| candidature | Spring Boot + OpenFeign | 8085 | MySQL `candidature_db` (`candidature/database/candidature_db.sql`) | CANDIDATURE |
| meeting | Node.js / Express | 8083 | – | MEETING |
| notification | Python / FastAPI | 8084 | – | NOTIFICATION |

## Ordre de lancement
1. MySQL, puis importer `job/database/job_db.sql` et `candidature/database/candidature_db.sql`
2. Eureka
3. Candidat, Job, puis Candidature (Candidature appelle les deux autres avec Feign)
4. Meeting, Notification
5. Gateway

## Ce qui change par rapport au monolithe
- Plus de clés étrangères entre services : `application` stocke seulement `candidate_id` et `job_id`.
- Candidature vérifie le candidat et le job avec **OpenFeign** (404 si inconnu, 503 si un service est arrêté).
- La suppression d'un candidat ou d'un job **ne vérifie plus** les candidatures existantes (règle du monolithe supprimée, car elle lisait la table d'un autre service).
- Chaque service a sa base : l'ancienne base unique `awd_db` n'est plus utilisée.

Les ateliers suivants (Actuator, Gateway, Feign Candidat→Job, RabbitMQ) : voir `CONFIG-SNIPPETS.md`.
Eureka et Actuator sont déjà configurés dans les `application.properties` de candidat, job et candidature.

## Chapitre 8 – Sécurité (Keycloak)
- Keycloak : http://localhost:8080 (realm `JobBoardKeycloak`, client `apiGateway`).
- Gateway : **port 9000** (8080 est pris par Keycloak). `SecurityConfig` = Resource Server JWT.
- Sans token : 401. Token : POST http://localhost:8080/realms/JobBoardKeycloak/protocol/openid-connect/token
  puis `Authorization: Bearer <access_token>` sur http://localhost:9000/api/jobs.
