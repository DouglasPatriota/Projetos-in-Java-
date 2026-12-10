-- Tabela de links encurtados (projeto de estudo).
-- Para praticar no MySQL: SELECT, INSERT, UPDATE e DELETE.
-- Exemplos:
--   SELECT * FROM links;
--   INSERT INTO links (url_original, codigo) VALUES ('https://www.exemplo.com/pagina-bem-longa', 'aB3x9Q');
--   UPDATE links SET url_original = 'https://www.exemplo.com/outra-pagina' WHERE codigo = 'aB3x9Q';
--   DELETE FROM links WHERE codigo = 'aB3x9Q';

CREATE TABLE IF NOT EXISTS links (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    url_original VARCHAR(1000) NOT NULL,
    codigo VARCHAR(10) NOT NULL UNIQUE,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
