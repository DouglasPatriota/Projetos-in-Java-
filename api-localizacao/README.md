# API de Localização em Tempo Real — projeto de estudo

API simples, em Java com Spring Boot e MySQL, que recebe atualizações de
localização e mostra a última localização numa página simples.
**Projeto de estudo, de nível iniciante** — baseado no projeto mobile da
faculdade, no qual foi testada uma API de localização que pega a localização
em tempo real e vai atualizando.

## O que faz

- `POST /localizacoes` — registra uma localização (latitude e longitude).
- `GET /localizacoes` — lista as localizações registradas (mais recentes primeiro).
- `GET /localizacoes/ultima` — mostra só a última localização registrada.

Exemplo de corpo para registrar uma localização (POST):

```json
{
  "latitude": -15.7939,
  "longitude": -47.8828
}
```

Os valores acima são um exemplo de teste (Brasília). A API **não coleta GPS
sozinha**: ela só guarda os valores que alguém envia para ela — na página de
teste, os valores são digitados à mão.

## Como fica

A página de teste no navegador, com uma localização de teste (Brasília):

![API de Localização](print-localizacao.svg)

## Como rodar

1. Instale o Java 17, o Maven e o MySQL.
2. Crie o banco de dados:

```sql
CREATE DATABASE localizacao_db;
```

3. Crie a tabela com o arquivo `src/main/resources/schema.sql` (ou deixe o
   Spring criar a tabela sozinho — o `application.properties` já está com
   `ddl-auto=update` para estudo).
4. Configure o acesso ao banco com variáveis de ambiente (não coloque senha no
   código):

```bash
export DB_URL="jdbc:mysql://localhost:3306/localizacao_db?createDatabaseIfNotExist=true&serverTimezone=UTC"
export DB_USER="root"
export DB_PASSWORD="sua_senha"
```

5. Dentro desta pasta, rode:

```bash
mvn spring-boot:run
```

Na primeira vez, o Maven baixa as dependências — pode demorar alguns minutos.

**Atenção:** esta API e a API de tarefas usam a porta 8080. Rode uma de cada
vez, ou mude a porta no `application.properties` (`server.port`).

## Como testar

- **No navegador:** abra `http://localhost:8080` — há uma página simples para
  enviar uma localização de teste e ver a última registrada.
- **No Postman:** faça um POST para `http://localhost:8080/localizacoes` com o
  JSON de exemplo, depois um GET para `/localizacoes/ultima`.
- **No terminal:** `curl http://localhost:8080/localizacoes/ultima`

## Como o projeto está organizado

- `model/Localizacao.java` — um registro de localização (tabela `localizacoes`):
  id, latitude, longitude e data/hora do registro. A latitude é validada entre
  -90 e 90, e a longitude entre -180 e 180.
- `repository/LocalizacaoRepository.java` — conversa com o banco e busca a
  última localização.
- `controller/LocalizacaoController.java` — os endpoints da API.
- `LocalizacaoApplication.java` — classe principal, que inicia o Spring Boot.
- `schema.sql` — o SQL da tabela, para estudar SELECT e INSERT.
- `static/index.html` — página simples para testar a API no navegador.

## Privacidade

Os dados são **só de teste, no banco local**. Nenhuma localização real de
ninguém é coletada, enviada ou compartilhada. Veja o `PRIVACY.md` na raiz do
repositório.

## O que eu aprendi com este projeto

- Receber dados de uma API (POST) e guardar no MySQL com Spring Data JPA.
- Buscar o registro mais recente no banco (a "última localização").
- Validar números de entrada: latitude entre -90 e 90, longitude entre -180
  e 180, e devolver erro 400 quando o valor é inválido.
- Mostrar dados da API numa página simples, com JavaScript buscando os
  endpoints (fetch).
- Entender como uma API de localização funciona por trás: o aplicativo envia a
  posição, o servidor guarda, e quem consulta vê a última posição — sem o
  aplicativo precisar mostrar o mapa.
