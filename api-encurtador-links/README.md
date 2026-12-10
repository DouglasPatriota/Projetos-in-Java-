# Encurtador de Links — projeto de estudo

API simples, em Java com Spring Boot e MySQL, que encurta uma URL longa e
devolve um link curto. Quando alguém abre o link curto, a API redireciona
para a URL original. **Projeto de estudo, de nível iniciante.**

## O que faz

- `POST /links` — encurta uma URL (a URL tem que começar com `http://` ou
  `https://`). A API gera um código curto sozinho.
- `GET /links` — lista todos os links encurtados.
- `GET /{codigo}` — abre o link curto e redireciona para a URL original.

Exemplo de corpo para encurtar um link (POST):

```json
{
  "urlOriginal": "https://www.exemplo.com/pagina-bem-longa"
}
```

Resposta de exemplo:

```json
{
  "id": 1,
  "urlOriginal": "https://www.exemplo.com/pagina-bem-longa",
  "codigo": "aB3x9Q",
  "criadoEm": "2026-12-10T10:00:00"
}
```

O link curto fica `http://localhost:8080/aB3x9Q`.

## Como rodar

1. Instale o Java 17, o Maven e o MySQL.
2. Crie o banco de dados:

```sql
CREATE DATABASE links_db;
```

3. Crie a tabela com o arquivo `src/main/resources/schema.sql` (ou deixe o
   Spring criar a tabela sozinho — o `application.properties` já está com
   `ddl-auto=update` para estudo).
4. Configure o acesso ao banco com variáveis de ambiente (não coloque senha no
   código):

```bash
export DB_URL="jdbc:mysql://localhost:3306/links_db?createDatabaseIfNotExist=true&serverTimezone=UTC"
export DB_USER="root"
export DB_PASSWORD="sua_senha"
```

5. Dentro desta pasta, rode:

```bash
mvn spring-boot:run
```

Na primeira vez, o Maven baixa as dependências — pode demorar alguns minutos.

**Atenção:** as APIs deste repositório usam a porta 8080. Rode uma de cada
vez, ou mude a porta no `application.properties` (`server.port`).

## Como testar

- **No navegador:** abra `http://localhost:8080` — há uma página simples para
  encurtar um link e ver os links encurtados. Clique no link curto para testar
  o redirecionamento.
- **No Postman:** faça um POST para `http://localhost:8080/links` com o JSON
  de exemplo acima, depois um GET para `http://localhost:8080/aB3x9Q` e veja o
  redirecionamento (código 302).
- **No terminal:** `curl http://localhost:8080/links`

## Como o projeto está organizado

- `model/Link.java` — um link encurtado (tabela `links`): id, URL original,
  código curto (único) e data de criação. A URL é validada: tem que começar
  com `http://` ou `https://`.
- `repository/LinkRepository.java` — conversa com o banco e busca o link pelo
  código curto.
- `controller/LinkController.java` — os endpoints da API. O código curto é
  gerado na hora, com 6 letras e números aleatórios, e o redirecionamento
  usa o código 302.
- `EncurtadorApplication.java` — classe principal, que inicia o Spring Boot.
- `schema.sql` — o SQL da tabela, para estudar SELECT, INSERT, UPDATE e DELETE.
- `static/index.html` — página simples para testar a API no navegador.

## O que eu aprendi com este projeto

- Criar um endpoint que devolve redirecionamento (código 302) em vez de JSON.
- Gerar um valor aleatório no Java (o código curto) e garantir que ele não se
  repita no banco.
- Validar o formato de um dado de entrada com expressão regular (a URL tem que
  começar com `http://` ou `https://`).
- Buscar um registro no banco por um campo que não é o id (o código curto).
- Ligar a API ao MySQL com Spring Data JPA e praticar SELECT, INSERT, UPDATE
  e DELETE.
