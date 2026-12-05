# JobBoard – Plateforme de recrutement (microservices)

Projet final AWD – Année universitaire 2026-2027

## Auteur
Projet réalisé individuellement par : **Prénom NOM** (GitHub : fatma-creator)

| Partie | Microservices / tâches |
|---|---|
| Infrastructure | Eureka + Gateway |
| Backend métier | Candidat, Job, Candidature (Feign + RabbitMQ) |
| Services polyglottes | Meeting (Node.js) + Notification (Python) |
| Frontend | Angular |

## Problématique
Le recrutement est éclaté entre plusieurs outils (offres, candidatures, entretiens, notifications).
JobBoard réunit tout dans une seule plateforme basée sur une architecture microservices.

## Architecture
![architecture](Documentation/Diagrams/architecture.png)

| Service | Techno | Port | Nom Eureka |
|---|---|---|---|
| Eureka Server | Spring Boot | 8761 | – |
| API Gateway | Spring Cloud Gateway | 9000 | GATEWAY |
| Candidat | Spring Boot + H2 | 8081 | CANDIDAT |
| Job | Spring Boot + MySQL | 8082 | JOB |
| Candidature | Spring Boot + MySQL + OpenFeign | 8085 | CANDIDATURE |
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
Branches : `main` (stable), `develop`, `feature/<nom>`. Travail sur `feature/*`, fusion vers `develop`, puis vers `main` quand c'est stable.
Gestion de projet : GitHub Projects (ou Trello).
