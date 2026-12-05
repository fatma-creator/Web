const pptxgen = require("pptxgenjs");
const pres = new pptxgen();
pres.layout = "LAYOUT_16x9";
pres.title = "JobBoard – Séance 4";
const NAVY = "1E3A5F", TEAL = "0F766E", LIGHT = "F3F4F6", TXT = "111827";

function titleSlide(t, sub) {
  const s = pres.addSlide(); s.background = { color: NAVY };
  s.addText(t, { x: 0.7, y: 1.6, w: 8.6, h: 1.2, fontSize: 40, bold: true, color: "FFFFFF", isTextBox: true });
  s.addText(sub, { x: 0.7, y: 2.9, w: 8.6, h: 1.4, fontSize: 18, color: "BFDBFE", isTextBox: true });
}
function bulletSlide(title, items) {
  const s = pres.addSlide(); s.background = { color: "FFFFFF" };
  s.addShape(pres.ShapeType.rect, { x: 0, y: 0, w: 10, h: 0.9, fill: { color: NAVY } });
  s.addText(title, { x: 0.5, y: 0.1, w: 9, h: 0.7, fontSize: 26, bold: true, color: "FFFFFF", isTextBox: true });
  s.addText(items.map((t, i) => ({ text: t, options: { bullet: true, breakLine: i < items.length - 1 } })),
    { x: 0.6, y: 1.2, w: 8.8, h: 4, fontSize: 18, color: TXT, valign: "top", paraSpaceAfter: 8, isTextBox: true });
  return s;
}

titleSlide("JobBoard", "Plateforme de recrutement en microservices\nProjet final AWD – Séance 4 – 2026-2027\nRéalisé par : Prénom NOM (projet individuel)");

bulletSlide("1. Idée et problématique", [
  "Recrutement éclaté : offres, candidatures, entretiens, notifications dans des outils séparés",
  "Objectif : une seule plateforme pour candidats et recruteurs",
  "Pourquoi les microservices : évolution indépendante, montée en charge, équipes en parallèle",
]);
bulletSlide("2. Fonctionnalités principales", [
  "Gestion des candidats et de leurs profils",
  "Offres d'emploi classées par catégorie",
  "Postuler, modifier et retirer une candidature",
  "Offres favorites d'un candidat",
  "Planification d'entretiens (Meeting)",
  "Notifications lors d'une nouvelle offre",
]);
const a = pres.addSlide(); a.background = { color: "FFFFFF" };
a.addShape(pres.ShapeType.rect, { x: 0, y: 0, w: 10, h: 0.9, fill: { color: NAVY } });
a.addText("3. Architecture globale", { x: 0.5, y: 0.1, w: 9, h: 0.7, fontSize: 26, bold: true, color: "FFFFFF", isTextBox: true });
a.addImage({ path: "../Diagrams/architecture.png", x: 0.9, y: 1.0, w: 8.2, h: 4.4 });

const t = pres.addSlide(); t.background = { color: "FFFFFF" };
t.addShape(pres.ShapeType.rect, { x: 0, y: 0, w: 10, h: 0.9, fill: { color: NAVY } });
t.addText("4. Microservices et responsabilités", { x: 0.5, y: 0.1, w: 9, h: 0.7, fontSize: 26, bold: true, color: "FFFFFF", isTextBox: true });
const H = (x) => ({ text: x, options: { bold: true, color: "FFFFFF", fill: { color: TEAL } } });
const rows = [
  [H("Service"), H("Port"), H("Responsabilité")],
  ["Eureka", "8761", "Annuaire des services (discovery)"],
  ["Gateway", "9000", "Point d'entrée unique, routage, load balancing"],
  ["Candidat", "8081", "Profils candidats, favoris (Feign vers Job)"],
  ["Job", "8082", "Offres et catégories, publie les événements"],
  ["Candidature", "8085", "Postuler, modifier, retirer"],
  ["Meeting", "8083", "Entretiens (Node.js)"],
  ["Notification", "8084", "Alertes (Python)"],
];
t.addTable(rows, { x: 0.5, y: 1.1, w: 9, colW: [1.8, 0.9, 6.3], fontSize: 14, color: TXT, border: { type: "solid", color: "D1D5DB", pt: 0.75 }, rowH: 0.5, valign: "middle" });

bulletSlide("5. Technologies choisies", [
  "Spring Boot 3.5, Spring Cloud (Eureka, Gateway, OpenFeign), Actuator",
  "RabbitMQ : communication asynchrone Job vers Candidat",
  "MySQL et H2 ; Node.js / Express ; Python / FastAPI",
  "Angular pour le Frontend",
  "Swagger / OpenAPI et Postman pour documenter et tester",
]);
bulletSlide("6. Organisation du travail (projet individuel)", [
  "Projet réalisé seul : toutes les parties sont prises en charge par moi",
  "Priorité 1 : Eureka + Gateway",
  "Priorité 2 : Candidat, Job, Candidature",
  "Priorité 3 : communication Feign et RabbitMQ",
  "Priorité 4 : Meeting (Node.js), Notification (Python), puis Frontend",
]);
bulletSlide("7. Organisation Git et gestion de projet", [
  "Dépôt public unique : Backend / Frontend / Documentation",
  "Branches : main (stable), develop, feature/<nom>",
  "Travail sur feature/*, fusion vers develop puis main",
  "Commits clairs, tag Git après chaque atelier",
  "Suivi des tâches : GitHub Projects (ou Trello)",
]);
bulletSlide("8. Planning prévisionnel et risques", [
  "Semaine 1 : conception, dépôt, diagrammes",
  "Semaine 2 : microservices de base + Eureka",
  "Semaine 3 : Gateway, Feign, RabbitMQ",
  "Semaine 4 : Frontend et tests d'intégration",
  "Risques : conflits de ports, dépendances entre services, retard d'intégration, 3 langages (Java, Node, Python), charge de travail individuelle (prioriser le cœur)",
]);
pres.writeFile({ fileName: "Presentation_Seance4.pptx" }).then(() => console.log("done"));
