package com.project.spring_ai_overview.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class PromptEngineeringService {

    private final ChatClient chatClient;

    public PromptEngineeringService(ChatClient.Builder builder) {

        this.chatClient = builder.build();
    }

    public String simplePrompt(String message) {

        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    public String systemPrompt(String message) {

        return chatClient.prompt()
                .system("""
                        Você é um desenvolvedor senior especializado
                        em spring boot.

                        Suas responsabilidades:
                        - Explicar conceitos claramente.
                        - Disponibilizar exemplos práticos de Java.
                        - Uso de linguagens técnicas.
                        - Prefira código limpo e boas práticas.
                        - Mantenha as respostas concisas.
                        """)
                .user(message)
                .call()
                .content();
    }

    public String dynamicPrompt(String role, String message) {

        return chatClient.prompt()
                .system(s -> s.text("""
                    Você é um {role}.

                    Explique o tópico solicitado
                   de acordo com a especialidade do profissional.

                    Sempre disponha de exemplos de Boas práticas.
                    """)
                        .param("role", role))
                .user(message)
                .call()
                .content();
    }
}