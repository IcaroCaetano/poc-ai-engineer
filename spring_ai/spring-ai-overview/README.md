# Spring AI 

### To Run Quen Model
````bash
ollama run qwen2.5:3b
````
Se não executar, tente:
````bash
ollama serve
````

## 1- Chat Client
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

## 2 Prompt Engineering
Prompt Engineering é a prática de elaborar instruções para orientar um modelo de linguagem a produzir respostas 
mais úteis, consistentes e adequadas a determinado contexto.

### 2.1 - PROMPT SIMPLES
Nesse exemplo não são exigidos, contexto profissional, estilo da resposta, exemplos, ou qualquer personalização.

```curl
curl --request POST \
  --url http://localhost:8080/api/prompts/simple \
  --header 'content-type: application/json' \
  --data '{
  "message": "Explain what is Dependency Injection in Spring."
}'
```
Response:
````json
{
  "strategy": "SIMPLE",
  "response": "Dependency Injection (DI) is a design pattern that allows us to decouple the dependencies of an object from its creation code. In the context of the Spring framework, Dependency Injection is used to manage the dependencies of Spring-managed beans, such as classes and interfaces, in a loosely coupled manner.\n\nHere are some key points about Dependency Injection in the Spring framework:\n\n1. **Object Creation and Dependency Management**: The Spring framework handles the instantiation of objects and manages their dependencies. Instead of calling a constructor or a method to initialize an object, Spring passes the required dependencies as arguments to the constructor or setter methods of the object being created.\n\n2. **Constructor Injection**: This is the recommended method of dependency injection in Spring. Instead of calling a setter method after the object is instantiated, the Spring framework allows you to inject dependencies directly into the constructor of the object. The constructor is called by the Spring framework when the bean is created.\n\n    ```java\n    public class MyClass {\n        private final Dependency1 dependency1;\n        private final Dependency2 dependency2;\n        \n        public MyClass(Dependency1 dependency1, Dependency2 dependency2) {\n            this.dependency1 = dependency1;\n            this.dependency2 = dependency2;\n        }\n    }\n    ```\n\n3. **Setter Injection**: In this approach, the dependencies are passed to the object using setter methods. Setter injection is still supported in Spring, but constructor injection is generally preferred for better decoupling and readability.\n\n    ```java\n    public class MyClass {\n        private Dependency1 dependency1;\n        private Dependency2 dependency2;\n        \n        public void setDependency1(Dependency1 dependency1) {\n            this.dependency1 = dependency1;\n        }\n        \n        public void setDependency2(Dependency2 dependency2) {\n            this.dependency2 = dependency2;\n        }\n    }\n    ```\n\n4. **Interface Injection**: If you have a factory method that creates a dependency, you can use an interface to inject the dependency. This is useful when you want to inject an interface rather than an implementation, allowing for greater flexibility and testability.\n\n    ```java\n    public interface MyDependency {\n        String someMethod();\n    }\n    \n    public class MyClass {\n        private final MyDependency myDependency;\n        \n        public MyClass(MyDependency myDependency) {\n            this.myDependency = myDependency;\n        }\n    }\n    ```\n\n5. **Property Injection**: In Spring, this is a way to inject properties into a bean's constructor. It's similar to setter injection but is used with XML configuration and the `@PropertySource` annotation for reading properties from a file.\n\n    ```java\n    @Component\n    public class MyClass {\n        private final MyDependency myDependency;\n        \n        @Autowired\n        public MyClass(@Value(\"${dependency.property}\") MyDependency myDependency) {\n            this.myDependency = myDependency;\n        }\n    }\n    ```\n\nBy using Dependency Injection, Spring makes the application’s object graph easier to understand and manage. It allows for easy testing, as dependencies can be mocked or stubbed. Additionally, it promotes better design practices and helps to reduce tight coupling between different parts of the application."
}
````

### 2.2 - System Prompt: definir o comportamento do modelo
Orientando o modelo a expor uma resposta mais elaborada com exemplos.
Nesse caso para um desenvolvedor senior. Onde informo as responsabilidades
dando contexto técnico a resposta.


````curl
curl --request POST \
  --url http://localhost:8080/api/prompts/system \
  --header 'content-type: application/json' \
  --data '{
  "message": "Explain Dependency Injection in Spring with a Java example."
}'
````

Response:
````json
{
  "strategy": "SYSTEM",
  "response": "Dependency Injection (DI) is a design pattern that allows us to manage dependencies between objects through a framework or a tool rather than through the objects themselves. In Spring, DI is a core concept that helps to decouple objects and makes the application more testable and maintainable.\n\nHere's an example in Java using Spring to demonstrate Dependency Injection:\n\n### 1. Define a component class (bean):\n\nLet's say we have a `Car` class that depends on a `Tire`:\n\n```java\npublic class Car {\n    private Tire tire;\n\n    public Car(Tire tire) {\n        this.tire = tire;\n    }\n\n    public void drive() {\n        System.out.println(\"Car is driving using \" + tire);\n    }\n}\n```\n\n### 2. Create the Tire class (service):\n\n```java\npublic class Tire {\n    public void inflate() {\n        System.out.println(\"Tire is inflated\");\n    }\n}\n```\n\n### 3. Configure the Bean:\n\nSpring uses XML configuration to define how objects are created and their dependencies are injected.\n\n```xml\n<beans xmlns=\"http://www.springframework.org/schema/beans\"\n       xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n       xsi:schemaLocation=\"http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd\">\n\n    <!-- Bean definition for Tire -->\n    <bean id=\"tire\" class=\"com.example.Tire\"/>\n\n    <!-- Bean definition for Car, specifying the tire dependency -->\n    <bean id=\"car\" class=\"com.example.Car\">\n        <constructor-arg ref=\"tire\"/>\n    </bean>\n\n    <!-- To access Car, inject it where needed -->\n    <bean id=\"carInstance\" class=\"com.example.Car\">\n        <constructor-arg ref=\"tire\"/>\n    </bean>\n\n</beans>\n```\n\n### 4. Accessing the Bean:\n\nYou can access these beans anywhere in your application:\n\n```java\nimport org.springframework.beans.factory.annotation.Autowired;\nimport org.springframework.context.ApplicationContext;\nimport org.springframework.context.support.ClassPathXmlApplicationContext;\n\npublic class Main {\n    public static void main(String[] args) {\n        ApplicationContext context = new ClassPathXmlApplicationContext(\"beans.xml\");\n        Tire tire = context.getBean(\"tire\", Tire.class);\n        Tire tireInstance = context.getBean(\"tire\", Tire.class);\n        System.out.println(tire == tireInstance);  // This will print true\n\n        Car car = context.getBean(\"car\", Car.class);\n        Car carInstance = context.getBean(\"car\", Car.class);\n        System.out.println(car == carInstance);  // This will print true\n\n        tire.inflate();\n        car.drive();  // This will print: \"Car is driving using Tire is inflated\"\n    }\n}\n```\n\n### Explanation:\n- **`<bean id=\"tire\" class=\"com.example.Tire\"/>`**: Defines a bean named `tire`.\n- **`<bean id=\"car\" class=\"com.example.Car\">`**: Defines a bean named `car`. The `constructor-arg` tag is used to inject the dependency `tire`.\n- **`<constructor-arg ref=\"tire\"/>`**: Refers to the `tire` bean we defined.\n- **`<bean id=\"carInstance\" class=\"com.example.Car\">`**: Another `Car` bean that is also injected with the `tire`.\n- **`ApplicationContext context = new ClassPathXmlApplicationContext(\"beans.xml\");`**: Loads the XML configuration file.\n- **`Car car = context.getBean(\"car\", Car.class);`**: Retrieves the `Car` bean by its ID and class type.\n\nThis is a basic example of how Spring DI works. You can also use dependency injection through setters, fields, or constructor. The `@Autowired` annotation in Spring Java configuration is another way to inject dependencies.\n\nThis approach makes the application cleaner, more testable, and easier to maintain."
}
````

### 2.3 Dynamic Prompt: Personalização de instruções
Nesse terceiro damos um contexto mais técnico a resposta. Pois foi indicado que o papel
trata-se de um Arquiteto de Software.

````curl
curl --request POST \
  --url 'http://localhost:8080/api/prompts/dynamic?role=Software%2520Architect' \
  --header 'content-type: application/json' \
  --data '{
  "message": "Explain the benefits of Microservices Architecture."
}'
````

Response:
````json
{
  "strategy": "DYNAMIC",
  "response": "Microservices Architecture is a design approach where an application is composed of small, loosely coupled services, each running its own process and communicating through APIs (Application Programming Interfaces) over a network. This approach is particularly beneficial in today's highly dynamic and rapidly changing software development landscape. Here are some of the key benefits of Microservices Architecture:\n\n### 1. **Scalability**\n   - **Horizontal Scaling:** Each microservice can scale independently. A service that needs more resources (like CPU or memory) can be scaled up. Conversely, if a service is not required, it can be scaled down or even removed.\n   - **Independent Teams:** Services can be developed, deployed, and scaled by their respective teams. This can lead to increased efficiency and faster development cycles, as teams can focus on a single service without worrying about impacting others.\n\n### 2. **Resilience**\n   - **Failover Mechanisms:** Microservices can be designed with failover mechanisms. If one service fails, another can take over without causing a cascading failure through the system. This improves system reliability and availability.\n   - **Load Balancing:** Services can be load balanced to handle varying loads. This ensures that no single service gets overloaded and crashes, leading to a better user experience.\n\n### 3. **Improved Agility**\n   - **Development Speed:** Microservices allow for faster development cycles since services are self-contained and can be updated or deployed independently.\n   - **Continuous Deployment:** Changes to a microservice can be deployed incrementally and in parallel, enabling continuous deployment strategies.\n   - **Reduced Maintenance Overhead:** Smaller, independent services are easier to maintain and update, leading to reduced maintenance costs and quicker problem resolution.\n\n### 4. **Easier Component Replacement and Upgrades**\n   - **Component Independence:** Since services are isolated and loosely coupled, replacing or upgrading a component in one service doesn’t require any coordination with other services, making the process simpler and faster.\n\n### 5. **Easier Component Testing**\n   - **Isolation:** Testing a single service is simpler because the service is isolated from other services. Services can be tested in isolation, ensuring each service is functioning correctly before moving on to integration tests.\n\n### 6. **Easier to Manage Data**\n   - **Data Aggregation:** Services can manage their own data and databases, which can be customized for the specific needs of the service, avoiding the complexity of managing a monolithic database.\n   - **Data Partitioning:** Data can be partitioned across different services, which is especially useful in large, complex systems where data management becomes a critical issue.\n\n### 7. **Improved Security**\n   - **Separation of Concerns:** By isolating concerns (like authentication, logging, etc.) into separate services, each service can have better security controls, reducing attack surfaces.\n   - **Least Privilege:** Services can be designed to only have access to the data and functionality they need, reducing the potential for security breaches.\n\n### 8. **Easier To Develop and Maintain Specific Features**\n   - **Feature Isolation:** Each feature can be developed and maintained in its own service. This allows for dedicated teams to work on specific features, making development and maintenance of complex features much more manageable and efficient.\n\n### 9. **Better Resilience**\n   - **High Availability:** If one service fails, the rest of the system can still function. This is because services often have fallback strategies, such as using a different service for the same function.\n   - **Health Checks:** Services can be designed to communicate health status to each other, ensuring that if one service fails, the system can still operate.\n\n### 10. **Easier to Update**\n   - **Versioning:** Each microservice can be in different versions, making it easier to test and deploy updates without affecting other parts of the application.\n\n### **Example of a Good Practice:**\n   - **RESTful APIs:** Microservices often expose their functionality via RESTful APIs. This approach is well-understood and widely adopted, making it easy for teams to work together and understand the interface between services.\n   - **Service Discovery:** Services communicate with each other using a service discovery mechanism. This helps in managing the runtime configuration of the system, such as the location of a service, and the dependencies between services.\n   - **Event-Driven Communication:** Instead of services directly calling each other, they can publish events and have other services subscribe to these events. This decouples services and makes the system more modular and flexible.\n\nThese are just a few of the benefits of Microservices Architecture. While it offers many benefits, it also comes with challenges such as increased complexity, difficulty in testing, and the need for robust infrastructure. Therefore, the choice to adopt Microservices should be well-considered based on the specific needs of the application and its environment."
}
````

|Critério|	Simple|	System|	Dynamic|
|---------|----------|-------|---------|
|Contexto profissional|	Não definido|	Java Senior|	Dinâmico|
|Estilo de resposta|	Livre|	Técnico|	Conforme o papel|
|Exemplos práticos|	Não exigidos|	Exigidos|	Exigidos|
|Personalização|	Baixa|	Fixa|	Variável|


## 3. Structured Output
O Spring AI permite converter a resposta do modelo diretamente para uma classe Java.

Usando o entity:
````java
.entity(TechnicalExplanation.class);
````
Permite receber um objeto Java em vez de uma String.

Chamada:
````curl
curl --request GET \
  --url 'http://localhost:8080/api/structured/explain?topic=Java%2520Virtual%2520Threads'
````

Saida:
````json
{
  "concept": "Lightweight threads in Java 9+",
  "description": "Java Virtual Threads (JVT) are a feature introduced in Java 9 that allows the JVM to create multiple lightweight threads in a single native OS thread, providing higher concurrency and better performance. JVTs are particularly useful in multi-threaded applications where traditional threads can consume significant resources.",
  "benefits": [
    "Improved performance",
    "Better debugging",
    "Enhanced scalability"
  ],
  "disadvantages": [
    "Understanding of JVM internals is required",
    "May not be compatible with all existing libraries"
  ],
  "difficultyLevel": "INTERMEDIATE"
}
````
## 4. Session Memory

A resposta de IA foi transformada em objetos Java tipados.

#### A Session API trabalha com:
- Session: identifica uma conversa.
- Session Events: registra os acontecimentos da conversa.
- Session Memory: recupera o contexto relevante para enviar ao LLM.
- Session Repository: armazena os eventos.
- Compaction: controla o tamanho do contexto mantendo os turnos completos.

Uma vantagem é que a sessão pode ser compartilhada entre diferentes instâncias da aplicação

### Fluxo Session Memory
````plantuml
HTTP Request
sessionId: user-001
    ||
    \/
ChatClient
.advisors(SessionAdvisors.session(sessionId))
    ||
    \/
Session Advisor
Recupera o contexto e registra os novos eventos.
    ||
    \/
Ollama — Qwen 2.5
Recebe a mensagem junto ao contexto disponível.
    ||
    \/
Resposta + atualização da sessão
````

## 5. Session Compaction
Compaction é o processo de reduzir o contexto ativo de uma sessão, preservando as informações importantes da conversa.
Em vez de enviar todas as mensagens antigas ao modelo, o Spring AI pode compactar parte do histórico e manter um 
contexto mais enxuto.


### Os dois componentes principais
O Spring AI separa a configuração em duas responsabilidades:

|Componente|	Responsabilidade|
|----------|--------------------|
|CompactionTrigger|	Decide quando compactar.|
|CompactionStrategy|	Decide o que manter e o que retirar da visão ativa|

Na versão 2.1.0 temos, entre outros:
- TurnCountTrigger: dispara com base na quantidade de turnos.
- TokenCountTrigger: dispara com base na quantidade estimada de tokens.
- WindowCompactionStrategy: mantém uma janela recente da conversa.
- ChatModelSummarizer: utiliza um LLM para resumir o conteúdo antigo.

### Config

#### 1. TurnCountTrigger
````text
new TurnCountTrigger(6)
````
Define o limite de turnos da visão ativa.
Quando houver mais de 6 turnos, o mecanismo poderá iniciar a compactação.

#### 2. WindowCompactionStrategy
````text
WindowCompactionStrategy.builder()
    .lastTurns(3)
````
Determina que queremos preservar os últimos 3 turnos da conversa.

#### 3. ChatModelSummarizer
```
ChatModelSummarizer.builder(chatModel).build()
```
Estamos a utilizar um modelo de IA para produzir um resumo das informações que deixarão de fazer parte da visão ativa.


## 6. RAG (Retrieval-Augmented Generation)
RAG permite que um LLM responda utilizando informações de documentos externos, 
como PDFs, arquivos de texto, documentação técnica e bases de conhecimento.

Imagine construir um chatbot que conhece:
- A documentação interna de uma empresa.
- Os manuais de seus sistemas.
- Os padrões de arquitetura utilizados pela equipe.
- Os documentos técnicos de um projeto Java.

### 6.1 Embeddings
Um modelo de Embeddings transforma cada texto em uma sequência de números, chamada vetor (vector).
A ideia é que textos semanticamente semelhantes produzam vetores próximos em um espaço matemático.

Imagine que você tenha estas três frases:
1. "I am a Java developer."
2. "I work with Java programming."
3. "I like cooking Italian food."

As frases 1 e 2 possuem significados muito próximos, mesmo utilizando palavras diferentes.

Já a frase 3 possui um significado completamente diferente.

#### Fluxo de preparação dos documentos:
1. A aplicação recebe documentos.
2. Divide os documentos em trechos menores.
3. O modelo de Embeddings transforma cada trecho em vetor.
4. Os vetores são armazenados em um Vector Database.

####   Fluxo de consulta:
1. O usuário faz uma pergunta.
2. A pergunta também é transformada em embedding.
3. O Vector Database procura os vetores mais semelhantes.
4. Os trechos encontrados são enviados ao LLM.
5. O LLM formula a resposta com base no contexto recuperado.

#### Para o nosso ambiente iremos utilizar o EmbbegingGemma
O Qwen 2.5:3b continuará responsável por gerar respostas. O EmbeddingGemma terá apenas a função de transformar textos em vetores.

Preparando o Ollama para Embbeding
````bash
ollama pull embeddinggemma
````

##