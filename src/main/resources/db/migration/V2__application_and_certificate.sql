-- Réinitialisation (dev) du schéma pour coller aux entités Application/Certificate
DROP TABLE IF EXISTS certificates;
DROP TABLE IF EXISTS applications;

CREATE TABLE applications (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE certificates (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    application_id BIGINT NOT NULL,
    CONSTRAINT fk_certificates_application
        FOREIGN KEY (application_id) REFERENCES applications(id)
);

CREATE INDEX idx_certificates_application_id ON certificates(application_id);
