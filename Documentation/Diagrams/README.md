# Diagrammes
- `architecture.png` : architecture globale (version image)
- `architecture.mmd` : source Mermaid (rendu sur https://mermaid.live ou directement dans GitHub)

Ajouter ici : diagramme de cas d'utilisation, diagramme de classes par microservice, séquence « postuler à une offre ».

```mermaid
flowchart LR
  FE[Frontend Angular] --> GW[API Gateway :8080]
  GW --> CAND[Candidat :8081 / H2]
  GW --> JOB[Job :8082 / MySQL]
  GW --> APP[Candidature :8085 / MySQL]
  GW --> MEET[Meeting Node.js :8083]
  GW --> NOTIF[Notification Python :8084]
  CAND -. Feign .-> JOB
  JOB -- RabbitMQ jobQueue --> CAND
  CAND & JOB & APP & MEET & NOTIF & GW -. register .-> EUR[Eureka :8761]
```
