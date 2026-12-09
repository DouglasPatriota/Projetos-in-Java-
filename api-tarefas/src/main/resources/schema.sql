-- Tabela de tarefas (projeto de estudo).
-- Para praticar no MySQL: SELECT, INSERT, UPDATE e DELETE.
-- Exemplos:
--   SELECT * FROM tarefas;
--   INSERT INTO tarefas (titulo, descricao, concluida) VALUES ('Estudar Java', 'Revisar classes e métodos', false);
--   UPDATE tarefas SET concluida = true WHERE id = 1;
--   DELETE FROM tarefas WHERE id = 1;

CREATE TABLE IF NOT EXISTS tarefas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    descricao VARCHAR(500),
    concluida BOOLEAN NOT NULL DEFAULT FALSE,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
