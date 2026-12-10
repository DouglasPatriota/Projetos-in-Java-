# Monitor de Preços — projeto de estudo

API simples, em Java com Spring Boot e MySQL, que guarda o histórico de
preços de um produto e mostra quando o preço cai. **Projeto de estudo, de
nível iniciante.**

O preço novo é digitado à mão na página de teste — esta API **não busca
preços em sites de lojas e não faz web scraping**. Ela só guarda os preços
que alguém registra e compara com o preço anterior.

## O que faz

- `POST /produtos` — cadastra um produto com o preço atual. O primeiro preço
  já entra no histórico.
- `GET /produtos` — lista todos os produtos monitorados.
- `POST /produtos/{id}/precos` — registra um preço novo para o produto e
  atualiza o preço atual dele.
- `GET /produtos/{id}/historico` — mostra o histórico de preços do produto,
  do mais recente para o mais antigo.

Exemplo de corpo para cadastrar um produto (POST):

```json
{
  "nome": "Fone de ouvido",
  "precoAtual": 199.90
}
```

Exemplo de corpo para registrar um preço novo (POST):

```json
{
  "valor": 179.90
}
```

## Como rodar

1. Instale o Java 17, o Maven e o MySQL.
2. Crie o banco de dados:

```sql
CREATE DATABASE precos_db;
```

3. Crie as tabelas com o arquivo `src/main/resources/schema.sql` (ou deixe o
   Spring criar as tabelas sozinho — o `application.properties` já está com
   `ddl-auto=update` para estudo).
4. Configure o acesso ao banco com variáveis de ambiente (não coloque senha no
   código):

```bash
export DB_URL="jdbc:mysql://localhost:3306/precos_db?createDatabaseIfNotExist=true&serverTimezone=UTC"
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
  cadastrar produtos, registrar um preço novo e ver o histórico. Quando o
  preço novo é menor que o anterior, aparece o aviso "Preço caiu!".
- **No Postman:** faça um POST para `http://localhost:8080/produtos` com o
  JSON de exemplo acima, depois um POST para `/produtos/1/precos` com um
  valor menor e um GET para `/produtos/1/historico`.
- **No terminal:** `curl http://localhost:8080/produtos`

## Como o projeto está organizado

- `model/Produto.java` — um produto monitorado (tabela `produtos`): id, nome,
  preço atual e data de criação. O nome é obrigatório e o preço tem que ser
  maior que zero.
- `model/Preco.java` — um preço do histórico (tabela `precos`): id, produto,
  valor e data/hora do registro. Cada produto tem vários preços.
- `repository/ProdutoRepository.java` e `repository/PrecoRepository.java` —
  conversam com o banco. O de preços busca o histórico de um produto, do mais
  recente para o mais antigo.
- `controller/ProdutoController.java` — os endpoints da API. Ao registrar um
  preço novo, ele também atualiza o preço atual do produto.
- `PrecosApplication.java` — classe principal, que inicia o Spring Boot.
- `schema.sql` — o SQL das tabelas, para estudar SELECT, INSERT, UPDATE e
  DELETE.
- `static/index.html` — página simples para testar a API no navegador.

## O que eu aprendi com este projeto

- Trabalhar com duas tabelas ligadas (um produto tem vários preços) usando
  `@ManyToOne`.
- Guardar valores de dinheiro com `BigDecimal` em vez de `double`.
- Buscar registros de uma tabela por um campo de outra (o histórico de um
  produto), ordenando do mais recente para o mais antigo.
- Fazer um endpoint que muda dois registros de uma vez (registra o preço novo
  e atualiza o preço atual do produto).
- Ligar a API ao MySQL com Spring Data JPA e praticar SELECT, INSERT, UPDATE
  e DELETE.
