# Spring AI 

## Chat Client
Conectando ao modelo através do chat client. Url http://localhost:11434

````curl
curl --request GET \
  --url 'http://localhost:8080/api/ai/chat?message=Explique%2520Java%252025'
````
Response:
````text
Java é uma linguagem de programação orientada a objetos que foi desenvolvida inicialmente pela empresa Sun Microsystems (agora parte da Oracle). Aqui está uma explicação de alguns pontos-chave sobre Java:

1. Orientada a Objetos: Java é uma linguagem de programação completamente orientada a objetos. Isso significa que as classes são a base de tudo o que pode ser feito em Java.

2. Cross-Platform: Java foi projetada para ser executável em qualquer sistema operacional (ou seja, "cross-platform"). Isso ocorre devido ao mecanismo de compilação do Java, que transforma o código fonte em bytecode que é interpretado pelo interpretador Java, o cual está disponível em qualquer sistema operacional.

3. Garbage Collection: Java possui um mecanismo de coleta de lixo incorporado. Isso significa que o interpretador Java tem um mecanismo para gerenciar e libertar memória que não está sendo usada.

4. Modular: Java é uma linguagem muito modular, permitindo que a escrita de código seja feita em partes pequenas e individualmente testadas. Este é feito com o uso de pacotes e importações.

5. Security: O mecanismo de segurança de Java fornece uma camada de segurança adicional. Este mecanismo fornece uma maneira de garantir que as aplicações Java só possam executar código que é apropriado.

6. Garantia de Sobreposição de Implementação: Java fornece uma garantia que todas as implementações públicas da mesma classe ou interface são idênticas, o que permite ao compilador realizar algumas otimizações.

7. JRE e JDK: JRE (Java Runtime Environment) é o conjunto de ferramentas que executa o código Java, enquanto o JDK (Java Development Kit) inclui todos os elementos do JRE, além de ferramentas de desenvolvimento.

Espero que isso lhe forneça uma ideia clara de como a linguagem de programação Java funciona. Se você tiver mais perguntas, é sempre bom perguntar!
````

## Prompt Engineering
Prompt Engineering é a prática de elaborar instruções para orientar um modelo de linguagem a produzir respostas 
mais úteis, consistentes e adequadas a determinado contexto.