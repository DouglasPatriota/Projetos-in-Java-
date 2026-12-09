# Política de privacidade (projetos de estudo)

Estes projetos são **de estudo, de nível iniciante**. Esta página explica, de
forma simples, o que acontece com os dados.

## O que os projetos guardam

- **API de tarefas:** título e descrição da tarefa, se está concluída, e a data
  de criação. São dados de teste digitados por quem está estudando.
- **API de localização:** latitude, longitude e a data/hora do registro. São
  valores de teste (por exemplo, digitados à mão na página de teste). **Não há
  coleta automática de GPS** e nenhum dado de localização real de ninguém.

## Para onde vão os dados

Para lugar nenhum: os dados ficam **só no banco MySQL local** de quem roda o
projeto no próprio computador. Nada é enviado para servidor externo, não há
rastreamento, não há anúncios e os dados não são compartilhados com ninguém.

## Senhas e dados sensíveis

- Não coloque senhas, chaves ou dados pessoais nos projetos.
- O acesso ao banco é configurado com variáveis de ambiente (`DB_URL`, `DB_USER`
  e `DB_PASSWORD`) e nunca deve ser escrito no código nem enviado junto com ele.

## Como apagar os dados

Apague as linhas da tabela no MySQL ou apague o banco de dados do projeto.
Como é tudo local e de teste, apagar o banco apaga todos os dados.
