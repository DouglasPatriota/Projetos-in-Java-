# API de Lista de Presentes — projeto de estudo

API simples, em Java com Spring Boot e MySQL, para montar uma lista de
presentes (casamento, chá de casa nova, aniversário): cadastra os itens,
mostra os que ainda estão disponíveis e marca os que já foram reservados, para
ninguém repetir o presente. **Projeto de estudo, de nível iniciante.**

## O que faz

- `POST /presentes` — cadastra um presente (item, descrição e, se quiser, o
  nome de quem vai dar).
- `GET /presentes` — lista todos os presentes.
- `GET /presentes/disponiveis` — lista só os presentes que ainda não foram
  reservados.
- `PUT /presentes/{id}/reservar` — reserva um presente, guardando o nome de
  quem vai dar.

Exemplo de corpo para cadastrar um presente (POST):

```json
{
  "item": "Jogo de panelas",
  "descricao": "Panelas antiaderentes"
}
```

Exemplo de corpo para reservar (PUT):

```json
{
  "reservadoPor": "Maria"
}
```

## Como rodar

1. Instale o Java 17, o Maven e o MySQL.
2. Crie o banco de dados:

```sql
CREATE DATABASE presentes_db;
```

3. Crie a tabela com o arquivo `src/main/resources/schema.sql` (ou deixe o
   Spring criar a tabela sozinho — o `application.properties` já está com
   `ddl-auto=update` para estudo).
4. Configure o acesso ao banco com variáveis de ambiente (não coloque senha no
   código):

```bash
export DB_URL="jdbc:mysql://localhost:3306/presentes_db?createDatabaseIfNotExist=true&serverTimezone=UTC"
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
  cadastrar presentes, ver os disponíveis e reservar.
- **No Postman:** faça um POST para `http://localhost:8080/presentes` com o
  JSON de exemplo acima, depois um GET para `/presentes/disponiveis` e um PUT
  para `/presentes/1/reservar` com o nome de quem vai dar.
- **No terminal:** `curl http://localhost:8080/presentes`

## Como o projeto está organizado

- `model/Presente.java` — um presente da lista (tabela `presentes`): id, item,
  descrição, nome de quem vai dar, reservado (começa `false`) e data de
  criação. O item é obrigatório (validação simples).
- `repository/PresenteRepository.java` — conversa com o banco e busca só os
  presentes ainda não reservados.
- `controller/PresenteController.java` — os endpoints da API. A reserva é um
  PUT que marca o presente como reservado e guarda quem vai dar.
- `PresentesApplication.java` — classe principal, que inicia o Spring Boot.
- `schema.sql` — o SQL da tabela, para estudar SELECT, INSERT, UPDATE e DELETE.
- `static/index.html` — página simples para testar a API no navegador.

## O que eu aprendi com este projeto

- Criar um endpoint de filtro (só os disponíveis), buscando por um campo
  booleano no banco.
- Fazer uma ação que muda o estado de um registro (reservar) com PUT, sem
  precisar mandar o objeto inteiro.
- Ligar a API ao MySQL com Spring Data JPA e praticar SELECT, INSERT, UPDATE
  e DELETE.
- Validar os dados de entrada (item obrigatório) e devolver erro claro (400)
  quando o dado é inválido, e 404 quando o presente não existe.
