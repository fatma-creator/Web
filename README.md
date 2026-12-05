# JobBoard – Plateforme de recrutement (microservices)

Projet final AWD – Année universitaire 2026-2027

## Équipe
| Membre | Rôle / microservices |
|---|---|
| Nom 1 | Eureka + Gateway |
| Nom 2 | Candidat + OpenFeign |
| Nom 3 | Job + RabbitMQ |
| Nom 4 | Meeting + Notification + Frontend |

## Problématique
Le recrutement est éclaté entre plusieurs outils (offres, candidatures, entretiens, notifications).
JobBoard réunit tout dans une seule plateforme basée sur une architecture microservices.

## Architecture
![architecture](Documentation/Diagrams/architecture.png)

| Service | Techno | Port | Nom Eureka |
|---|---|---|---|
| Eureka Server | Spring Boot | 8761 | – |
| API Gateway | Spring Cloud Gateway | 8080 | GATEWAY |
| Candidat | Spring Boot + H2 | 8081 | CANDIDAT |
| Job | Spring Boot + MySQL | 8082 | JOB |
| Candidature | Spring Boot + MySQL | 8085 | CANDIDATURE |
| Meeting | Node.js / Express | 8083 | MEETING |
| Notification | Python / FastAPI | 8084 | NOTIFICATION |
| Frontend | Angular | 4200 | – |

## Ordre de lancement
MySQL → RabbitMQ → Eureka → Candidat / Job / Candidature → Meeting / Notification → Gateway → Frontend

## Captures (à ajouter au fur et à mesure)
- Dashboard Eureka : `Documentation/Ateliers/atelier2-eureka/`
- Actuator : `Documentation/Ateliers/atelier3-actuator/`
- Swagger unifié : `Documentation/Ateliers/atelier4-gateway/`

## Organisation Git
Branches : `main` (stable), `develop`, `feature/<nom>`. Pull Request obligatoire vers `develop`.
Gestion de projet : GitHub Projects (ou Trello).
