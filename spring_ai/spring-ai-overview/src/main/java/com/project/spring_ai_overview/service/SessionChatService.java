package com.project.spring_ai_overview.service;

import com.project.spring_ai_overview.dto.ChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

@Service
public class SessionChatService {

    private final ChatClient chatClient;
    private final org.springframework.ai.session.SessionService sessionService;

    public SessionChatService(
            ChatClient sessionChatClient,
            org.springframework.ai.session.SessionService sessionService) {

        this.chatClient = sessionChatClient;
        this.sessionService = sessionService;
    }

    public ChatResponse chat(String sessionId, String message) {

        String response = chatClient.prompt()
                .system("""
                        You are a helpful Java software engineer.
                        Answer clearly and provide practical examples.
                        """)
                .user(message)
                // Informa ao Spring AI qual sessão de conversa deve ser utilizada naquela chamada ao LLM.
                .advisors(SessionAdvisors.session(sessionId))
                .call()
                .content();

        return new ChatResponse(sessionId, response);

        // Experimento A
        /**
         * {
         *   "sessionId": "user-001",
         *   "response": "That's great to hear, Icaro! As a Java developer, you're part of a growing community of professionals who create robust, scalable, and maintainable software applications. Here are some key areas and best practices you might want to focus on to enhance your skills and contributions to your projects:\n\n1. **Java Version Updates**: Keep your Java environment up-to-date with the latest versions. This includes JDK, Spring Boot, Hibernate, and other libraries you might be using.\n\n2. **Microservices Architecture**: As microservices become more popular, understanding how to design, implement, and manage microservices is crucial. Tools like Docker and Kubernetes can help in deploying and managing these services.\n\n3. **Cloud Integration**: Familiarize yourself with cloud platforms like AWS, Azure, or Google Cloud. This includes services like EC2, S3, and Lambda, as well as containerization technologies like Docker and Kubernetes.\n\n4. **RESTful APIs**: Work on mastering RESTful APIs, as they are widely used for building web services. Use frameworks like Spring Boot to develop APIs quickly.\n\n5. **Design Patterns**: Proficiency in design patterns can make your code more maintainable and scalable. Examples include Singleton, Factory, Observer, and Command patterns.\n\n6. **Data Persistence**: Understand how to use different data storage technologies. Examples include SQL databases (like MySQL, PostgreSQL), NoSQL databases (like MongoDB, Cassandra), and key-value stores (like Redis).\n\n7. **Security Practices**: Always prioritize security in your projects. This includes understanding how to secure your application against common vulnerabilities like SQL injection, cross-site scripting (XSS), and cross-site request forgery (CSRF).\n\n8. **Testing and Automation**: Implement unit testing, integration testing, and end-to-end testing. Tools like JUnit, Mockito, and Selenium can be very helpful. Additionally, consider automating your testing and CI/CD pipelines.\n\n9. **Code Reviews and Pair Programming**: Engaging in code reviews and pair programming can help improve your code quality and learn from others.\n\n10. **Documentation and Community**: Keep your code well-documented. Also, stay informed about the latest trends and technologies by following blogs, subscribing to newsletters, and participating in online communities like Stack Overflow and GitHub.\n\nLet me know if you need any more specific advice or if you want to dive deeper into any of these topics!"
         * }
         */

        // Experimento B
        /**
         * {
         *   "sessionId": "user-001",
         *   "response": "Your name is Icaro, and you use the Java programming language. Java is a popular programming language known for its platform independence, which allows code to run on any platform (like Windows, macOS, or Linux) that has a Java Virtual Machine (JVM) installed."
         * }
         */

        // Experimento C
        /**
         * {
         *   "sessionId": "user-002",
         *   "response": "Your name is [Your Name]. Please provide more details for me to assist you better."
         * }
         */
    }

    public void deleteSession(String sessionId) {

        sessionService.delete(sessionId);
    }
}