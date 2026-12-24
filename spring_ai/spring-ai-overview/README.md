# Spring AI 

### To Run Quen Model
````bash
ollama run qwen2.5:3b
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

````json
{
  "strategy": "SIMPLE",
  "response": "Dependency Injection (DI) is a design pattern that allows us to decouple the dependencies of an object from its creation code. In the context of the Spring framework, Dependency Injection is used to manage the dependencies of Spring-managed beans, such as classes and interfaces, in a loosely coupled manner.\n\nHere are some key points about Dependency Injection in the Spring framework:\n\n1. **Object Creation and Dependency Management**: The Spring framework handles the instantiation of objects and manages their dependencies. Instead of calling a constructor or a method to initialize an object, Spring passes the required dependencies as arguments to the constructor or setter methods of the object being created.\n\n2. **Constructor Injection**: This is the recommended method of dependency injection in Spring. Instead of calling a setter method after the object is instantiated, the Spring framework allows you to inject dependencies directly into the constructor of the object. The constructor is called by the Spring framework when the bean is created.\n\n    ```java\n    public class MyClass {\n        private final Dependency1 dependency1;\n        private final Dependency2 dependency2;\n        \n        public MyClass(Dependency1 dependency1, Dependency2 dependency2) {\n            this.dependency1 = dependency1;\n            this.dependency2 = dependency2;\n        }\n    }\n    ```\n\n3. **Setter Injection**: In this approach, the dependencies are passed to the object using setter methods. Setter injection is still supported in Spring, but constructor injection is generally preferred for better decoupling and readability.\n\n    ```java\n    public class MyClass {\n        private Dependency1 dependency1;\n        private Dependency2 dependency2;\n        \n        public void setDependency1(Dependency1 dependency1) {\n            this.dependency1 = dependency1;\n        }\n        \n        public void setDependency2(Dependency2 dependency2) {\n            this.dependency2 = dependency2;\n        }\n    }\n    ```\n\n4. **Interface Injection**: If you have a factory method that creates a dependency, you can use an interface to inject the dependency. This is useful when you want to inject an interface rather than an implementation, allowing for greater flexibility and testability.\n\n    ```java\n    public interface MyDependency {\n        String someMethod();\n    }\n    \n    public class MyClass {\n        private final MyDependency myDependency;\n        \n        public MyClass(MyDependency myDependency) {\n            this.myDependency = myDependency;\n        }\n    }\n    ```\n\n5. **Property Injection**: In Spring, this is a way to inject properties into a bean's constructor. It's similar to setter injection but is used with XML configuration and the `@PropertySource` annotation for reading properties from a file.\n\n    ```java\n    @Component\n    public class MyClass {\n        private final MyDependency myDependency;\n        \n        @Autowired\n        public MyClass(@Value(\"${dependency.property}\") MyDependency myDependency) {\n            this.myDependency = myDependency;\n        }\n    }\n    ```\n\nBy using Dependency Injection, Spring makes the application’s object graph easier to understand and manage. It allows for easy testing, as dependencies can be mocked or stubbed. Additionally, it promotes better design practices and helps to reduce tight coupling between different parts of the application."
}
````

### 2.2 - System Prompt: definir o comportamento do modelo

