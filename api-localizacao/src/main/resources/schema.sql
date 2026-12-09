-- Tabela de localizações (projeto de estudo).
-- Para praticar no MySQL: SELECT e INSERT.
-- Exemplos:
--   SELECT * FROM localizacoes ORDER BY registrado_em DESC LIMIT 5;
--   INSERT INTO localizacoes (latitude, longitude) VALUES (-15.7939, -47.8828);

CREATE TABLE IF NOT EXISTS localizacoes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    latitude DOUBLE NOT NULL,
    longitude DOUBLE NOT NULL,
    registrado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
