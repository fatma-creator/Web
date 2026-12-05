# Atelier 4 – API Gateway
## Q2.b – Algorithme de load balancing par défaut (observé dans les logs)
Réponse :
(joindre capture logs : logs-default.png – 2 instances de Candidat, 4-6 requêtes)

## Q3 – Autres algorithmes + Random pour Candidat uniquement
Autres algorithmes : (Round Robin, Random, Weighted Response Time, Zone Avoidance...)
Configuration : voir Backend/gateway/.../CandidatLoadBalancerConfig.java
Capture logs : logs-random.png

## Partie 4
- [ ] capture portail Swagger unifié : swagger-unifie.png (http://localhost:8080/swagger-ui.html)
- [ ] collection Postman exportée : postman-collection.json (>= 1 requête par microservice, via la Gateway)
