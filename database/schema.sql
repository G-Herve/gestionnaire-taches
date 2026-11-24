CREATE TABLE utilisateur (
    id BIGSERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    mot_de_passe VARCHAR(255) NOT NULL
);

CREATE TABLE tache (
    id BIGSERIAL PRIMARY KEY,
    titre VARCHAR(150) NOT NULL,
    description TEXT,
    statut VARCHAR(20) NOT NULL DEFAULT 'A_FAIRE',
    date_creation TIMESTAMP NOT NULL DEFAULT NOW(),
    utilisateur_id BIGINT NOT NULL,
    CONSTRAINT fk_utilisateur
        FOREIGN KEY (utilisateur_id)
        REFERENCES utilisateur(id)
        ON DELETE CASCADE,
    CONSTRAINT chk_statut
        CHECK (statut IN ('A_FAIRE', 'EN_COURS', 'TERMINE'))
);

CREATE INDEX idx_tache_utilisateur ON tache(utilisateur_id);