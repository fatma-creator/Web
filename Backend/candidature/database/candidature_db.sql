-- Microservice CANDIDATURE - database candidature_db (run: mysql -u root -p < candidature_db.sql)
-- No foreign key to candidate / job: they belong to other services (other databases).
CREATE DATABASE IF NOT EXISTS candidature_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE candidature_db;

DROP TABLE IF EXISTS application;

CREATE TABLE application (
    id               BIGINT        NOT NULL AUTO_INCREMENT,
    application_date DATE          NOT NULL,
    motivation       VARCHAR(2000) NULL,
    candidate_id     BIGINT        NOT NULL,
    job_id           BIGINT        NOT NULL,
    CONSTRAINT pk_application PRIMARY KEY (id),
    CONSTRAINT uk_application_candidate_job UNIQUE (candidate_id, job_id)
) ENGINE = InnoDB;

INSERT INTO application (application_date, motivation, candidate_id, job_id) VALUES
  ('2026-09-12', 'Two years of experience with Spring Boot and REST APIs.', 1, 1),
  ('2026-09-14', 'Passionate about front-end development with Angular.',    2, 2),
  ('2026-09-15', 'Interested in backend development as well.',              2, 1),
  ('2026-09-20', 'Strong SQL skills and Power BI certification.',           3, 3),
  ('2026-09-22', 'Hands-on experience with Docker and GitHub Actions.',     1, 5);
