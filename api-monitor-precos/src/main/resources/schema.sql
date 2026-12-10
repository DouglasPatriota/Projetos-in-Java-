-- Tabelas do monitor de preços (projeto de estudo).
-- Para praticar no MySQL: SELECT, INSERT, UPDATE e DELETE.
-- Exemplos:
--   SELECT * FROM produtos;
--   SELECT * FROM precos WHERE produto_id = 1 ORDER BY registrado_em DESC;
--   INSERT INTO produtos (nome, preco_atual) VALUES ('Fone de ouvido', 199.90);
--   INSERT INTO precos (produto_id, valor) VALUES (1, 179.90);
--   UPDATE produtos SET preco_atual = 179.90 WHERE id = 1;
--   DELETE FROM precos WHERE id = 1;

CREATE TABLE IF NOT EXISTS produtos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(200) NOT NULL,
    preco_atual DECIMAL(10, 2) NOT NULL,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS precos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    produto_id BIGINT NOT NULL,
    valor DECIMAL(10, 2) NOT NULL,
    registrado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (produto_id) REFERENCES produtos (id)
);
