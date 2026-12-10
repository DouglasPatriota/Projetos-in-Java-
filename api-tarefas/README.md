# API de Tarefas (to-do) — projeto de estudo

API REST simples, em Java com Spring Boot e MySQL, para criar, listar, atualizar
e concluir tarefas. **Projeto de estudo, de nível iniciante.**

## O que faz

- `GET /tarefas` — lista todas as tarefas.
- `GET /tarefas/{id}` — busca uma tarefa pelo id.
- `POST /tarefas` — cria uma tarefa (título obrigatório).
- `PUT /tarefas/{id}` — atualiza título, descrição, conclusão e confirmação.
- `PUT /tarefas/{id}/confirmar` — confirma um agendamento (o campo
  `confirmado` começa `false` e vira `true`). Na página, cada agendamento tem
  um botão "Confirmar" e os confirmados mostram "Confirmado" na lista.
- `DELETE /tarefas/{id}` — apaga uma tarefa.

Exemplo de corpo para criar uma tarefa (POST):

```json
{
  "titulo": "Ana Silva",
  "descricao": "Corte de cabelo"
}
```

## Como fica

A página de teste no navegador, como uma agenda de salão de beleza:

![Agenda do Salão de Beleza](print-agenda-salao.svg)

## Como rodar

1. Instale o Java 17, o Maven e o MySQL.
2. Crie o banco de dados:

```sql
CREATE DATABASE tarefas_db;
```

3. Crie a tabela com o arquivo `src/main/resources/schema.sql` (ou deixe o
   Spring criar a tabela sozinho — o `application.properties` já está com
   `ddl-auto=update` para estudo).
4. Configure o acesso ao banco com variáveis de ambiente (não coloque senha no
   código):

```bash
export DB_URL="jdbc:mysql://localhost:3306/tarefas_db?createDatabaseIfNotExist=true&serverTimezone=UTC"
export DB_USER="root"
export DB_PASSWORD="sua_senha"
```

5. Dentro desta pasta, rode:

```bash
mvn spring-boot:run
```

Na primeira vez, o Maven baixa as dependências — pode demorar alguns minutos.

## Como testar

- **No navegador:** abra `http://localhost:8080` — há uma página simples para
  criar e listar tarefas.
- **No Postman:** faça um POST para `http://localhost:8080/tarefas` com o JSON
  de exemplo acima, depois um GET para o mesmo endereço e veja a tarefa criada.
- **No terminal:** `curl http://localhost:8080/tarefas`

## Como o projeto está organizado

- `model/Tarefa.java` — a tarefa (tabela `tarefas`): id, título, descrição,
  concluída, confirmada e data de criação. O título é obrigatório (validação simples).
- `repository/TarefaRepository.java` — conversa com o banco (Spring Data JPA).
- `controller/TarefaController.java` — os endpoints da API (GET, POST, PUT, DELETE).
- `TarefasApplication.java` — classe principal, que inicia o Spring Boot.
- `schema.sql` — o SQL da tabela, para estudar SELECT, INSERT, UPDATE e DELETE.
- `static/index.html` — página simples para testar a API no navegador.

## O que eu aprendi com este projeto

- Criar uma API REST com Spring Boot, com os métodos GET, POST, PUT e DELETE.
- Ligar a API ao MySQL com Spring Data JPA, sem escrever SQL à mão no Java.
- Criar a tabela e praticar SELECT, INSERT, UPDATE e DELETE no MySQL.
- Validar os dados de entrada (título obrigatório) e devolver erro claro
  (400) quando o dado é inválido, e 404 quando a tarefa não existe.
- Separar o código em camadas: modelo, repositório e controlador.
- Fazer uma ação que muda só um campo de um registro (confirmar o
  agendamento) com PUT, sem precisar mandar o objeto inteiro.
- Testar a API no navegador e no Postman.
