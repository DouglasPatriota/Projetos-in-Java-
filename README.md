# Projetos Iniciantes em Java

Cinco projetos **de estudo, de nível iniciante**, feitos para aprender desenvolvimento
backend com Java, Spring Boot e MySQL — e para praticar API REST e banco de dados.

## Os cinco projetos

| Pasta | O que faz | Tecnologias |
|---|---|---|
| [api-tarefas](./api-tarefas) | API de tarefas (to-do): criar, listar, atualizar e concluir tarefas | Java 17, Spring Boot, MySQL |
| [api-localizacao](./api-localizacao) | API de localização em tempo real: recebe e mostra a última localização | Java 17, Spring Boot, MySQL |
| [api-encurtador-links](./api-encurtador-links) | Encurtador de links: cria um link curto e redireciona para a URL original | Java 17, Spring Boot, MySQL |
| [api-lista-presentes](./api-lista-presentes) | Lista de presentes: cadastra itens e marca os que já foram reservados | Java 17, Spring Boot, MySQL |
| [api-monitor-precos](./api-monitor-precos) | Monitor de preços: guarda o histórico de preços de um produto e avisa quando o preço cai | Java 17, Spring Boot, MySQL |

Cada projeto tem o seu próprio `README.md`, com o que ele faz, como rodar e o que
foi aprendido com ele. Cada um tem uma página simples (HTML) para testar no
navegador, sem precisar instalar nada além do Java e do MySQL.

## Como rodar (resumo)

1. Instale o Java 17, o Maven e o MySQL.
2. Crie o banco de dados de cada projeto (o `schema.sql` de cada pasta mostra como).
3. Configure o acesso ao banco com variáveis de ambiente — **nunca coloque senha
   no código** (veja o `application.properties` de cada projeto):
   - `DB_URL` — endereço do banco (ex.: `jdbc:mysql://localhost:3306/tarefas_db`)
   - `DB_USER` — usuário do MySQL
   - `DB_PASSWORD` — senha do MySQL
4. Dentro da pasta do projeto, rode: `mvn spring-boot:run`
   (na primeira vez, o Maven baixa as dependências).
5. Abra `http://localhost:8080` no navegador para testar pela página simples,
   ou use o Postman (cada README mostra os endpoints).

## Segurança, termos e privacidade (básico de iniciante)

- Nenhuma senha, chave ou dado pessoal está no código. O acesso ao banco vem de
  variáveis de ambiente.
- As APIs validam os dados de entrada (por exemplo: título obrigatório, latitude
  entre -90 e 90, longitude entre -180 e 180) e devolvem erro claro quando o
  dado é inválido.
- Os dados são **só de teste, no banco local** de quem roda o projeto. Nada é
  enviado para nenhum servidor externo nem compartilhado com ninguém.
- Veja também [TERMS.md](./TERMS.md) e [PRIVACY.md](./PRIVACY.md).

## O que foi aprendido com estes projetos

- Criar uma API REST com Spring Boot (GET, POST, PUT e DELETE).
- Ligar a API a um banco MySQL com Spring Data JPA.
- Criar tabelas e praticar SELECT, INSERT, UPDATE e DELETE.
- Validar dados de entrada e tratar erros de forma simples.
- Organizar um projeto em camadas: modelo, repositório e controlador.
- Fazer uma página simples para testar a API no navegador.
