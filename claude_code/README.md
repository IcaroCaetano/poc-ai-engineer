# Claude Code

##  What is Claude Code?
Claude code is an AI-powered coding tool developed by Anthropic 



## Commands

- ### Ctrl+C
És um comando do teclado que rapidamente interrompe a execução da corrente atividade.

- ## Ctrl+R
É um atalho que abre a busca no histórico de comandos, permitindo encontrar e 
reutilizar rapidamente comandos digitados anteriormente durante a sua sessão.

- ## Ctrl+O
Alterna o visualizador de transcrição, uma visão detalhada de tudo o que aconteceu na sessão.
Exemplo: Mostra o uso e a execução da ferramenta, com carimbo de data e hora e o modelo utilizado 
em cada mensagem do assistente. Ele também expande linhas recolhidas por padrão, 
como chamadas MCP que aparecem como uma única linha "Chamada folga 3 vezes".

- ## Ctrl+B
Envia comandos e processos do Bash que estão em execução para segundo plano. A sessão fica livre 
para o próximo comando, enquanto a tarefa mantém-se processando. Útil para compilações demoradas.

- ## Ctrl+G
Abre o prompt atual no seu editor de texto padrão, permitindo que você escreva ou edite um prompt longo 
num editor completo, em vez de na linha de entrada.
A combinação **Ctrl+X Ctrl+E** realiza a mesma função e é o atalho nativo do readline. Isso também funciona 
ao redigir uma resposta personalizada para uma pergunta feita pelo Claude. Uma configuração em /config 
permite incluir a resposta anterior do Claude como contexto comentado dentro do editor.

- ## Esc  
É um atalho de navegação usado para sair de menus, cancelar entradas ativas ou limpar a linha de comando.

- ## Esc Esc
Esc duas vezes no Claude Code ativa o recurso "Rewind" (retroceder), que funciona como um sistema de navegação 
temporal tanto para o histórico da sua conversa quanto para o estado do seu código. Ao ser acionado, ele abre 
um menu interativo que permite retornar a qualquer prompt anterior na sessão, atuando, na prática, como um 
botão de "desfazer" para o desenvolvimento assistido por IA.

- ## Shift+Tab
Permite alternar entre diferentes modos de permissão, controlando o nível de autonomia que o 
assistente de IA possui sobre o seu computador. Esses modos funcionam como um seletor de segurança: o 
  - "Modo Padrão" (`Default` Mode) exige que o assistente solicite a sua aprovação antes de editar arquivos ou 
executar comandos no terminal; já o 
  - "Modo de Aceitação Automática" (AutoAccept Mode) permite que ele modifique 
arquivos automaticamente, embora ainda solicite confirmação para comandos via terminal. Além disso, há o 
  - "Modo de planejamento" (Plan Mode), um estado de apenas leitura que limita o assistente à busca e 
análise do seu código-fonte, impedindo-o de alterar arquivos ou executar código. 
Ao alternar entre esses modos conforme necessário, você pode transitar de um fluxo de trabalho altamente 
controlado.

- ## Slash Commands (/)
Os comandos de barra são o volante do Claude Code. Eles permitem que você execute meta-ações, 
gerencie a sua sessão e configure o ambiente sem a necessidade de escrever uma solicitação em 
linguagem natural. Ao digitar uma barra / no início do prompt, você obtém acesso a um conjunto de 
ferramentas utilitárias que ajudam a controlar custos, gerir o contexto e ampliar a funcionalidade.

- ## !
O Modo Bash (ativado ao inserir um ponto de exclamação `!` antes do seu comando) é um recurso poderoso 
que permite executar comandos de "shell" diretamente na sua máquina, sem envolver o raciocínio do Claude 
Code nem consumir "tokens".

- ## Multiline "input" ()
A entrada de múltiplas linhas permite formatar instruções complexas ao longo de várias linhas, 
sem enviar o comando (prompt) à IA imediatamente. A maneira mais rápida de criar uma entrada de 
múltiplas linhas é digitar `\` seguido da tecla Enter. Isso funciona por padrão em todos os terminais 
e indica ao sistema que a linha seguinte deve ser tratada como uma continuação da atual.

- ## File Path Mentions (@)
As referências a caminhos de arquivo, acionadas ao digitar o símbolo @ seguido pelo nome de um arquivo 
ou pasta, permitem que você direcione manualmente a IA para partes específicas da sua base de código. 
Isso cria uma referência direta que prioriza esses arquivos na conversa atual, garantindo assim, que
assistente analise exatamente o código que lhe interessa, sem precisar pesquisar todo o seu 
projeto previamente.

- ## Claude command
O comando `claude` é o principal ponto de entrada utilizado para iniciar a "interface" do Claude Code a 
partir do seu terminal. Ao digitar esse comando num diretório de projeto, ele inicializa o 
ambiente baseado em agentes, indexa os seus arquivos locais e estabelece uma conexão segura com o modelo 
de IA, permitindo que você comece a fornecer instruções em linguagem natural.

- ## claude -r
O comando `claude -r` (abreviação de `--resume`) permite retomar uma conversa anterior específica por meio 
do seu "ID" de sessão exclusivo. Ao contrário da flag `-c`, que abre automaticamente a sessão mais recente, 
o `-r` oferece a precisão necessária para retornar a qualquer sessão do seu histórico.

- ## claude "query"
O comando "query" do Claude permite iniciar o REPL (`Read-Eval-Print` "Loop") interativo do Claude Code já com uma 
instrução inicial definida.

- ## claude -p
O comando `claude -p` (abreviação de `--print`) ativa o "Modo de Impressão" (Print Mode), que executa o 
Claude Code como um utilitário de uso único e não interativo, em vez de uma sessão de chat contínua. 
Ao utilizar essa "flag", você fornece um prompt diretamente na linha de comando; o Claude, então, executa 
o seu ciclo de atuação autónoma — pesquisando, editando arquivos ou executando comandos conforme necessário 
— e encerra a execução imediatamente assim que a tarefa é concluída.

