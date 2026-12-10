-- Tabela de presentes (projeto de estudo).
-- Para praticar no MySQL: SELECT, INSERT, UPDATE e DELETE.
-- Exemplos:
--   SELECT * FROM presentes;
--   SELECT * FROM presentes WHERE reservado = false;
--   INSERT INTO presentes (item, descricao, reservado, reservado_por) VALUES ('Jogo de panelas', 'Panelas antiaderentes', false, NULL);
--   UPDATE presentes SET reservado = true, reservado_por = 'Maria' WHERE id = 1;
--   DELETE FROM presentes WHERE id = 1;

CREATE TABLE IF NOT EXISTS presentes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    item VARCHAR(200) NOT NULL,
    descricao VARCHAR(500),
    reservado_por VARCHAR(200),
    reservado BOOLEAN NOT NULL DEFAULT FALSE,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
