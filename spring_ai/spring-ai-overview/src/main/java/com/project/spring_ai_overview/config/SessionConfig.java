package com.project.spring_ai_overview.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.session.DefaultSessionService;
import org.springframework.ai.session.InMemorySessionRepository;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.compaction.ChatModelSummarizer;
import org.springframework.ai.session.compaction.TurnCountTrigger;
import org.springframework.ai.session.compaction.WindowCompactionStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SessionConfig {

    @Bean
    public SessionService sessionService() {

        return DefaultSessionService.builder()
                .sessionRepository(
                        InMemorySessionRepository.builder().build()
                )
                .build();
    }

    @Bean
    public ChatClient sessionChatClient(
            ChatModel chatModel,
            SessionService sessionService) {

        return ChatClient.builder(chatModel)
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService)
                                .compaction(
                                        //	Define quando compactar.
                                        new TurnCountTrigger(6),
                                        // Define quanto do histórico recente manter.
                                        WindowCompactionStrategy.builder()
                                                .lastTurns(3)
                                                .summarizer(
                                                        //	Resume o conteúdo antigo.
                                                        ChatModelSummarizer
                                                                .builder(chatModel)
                                                                .build()
                                                )
                                                .build()
                                )
                                .build()
                )
                .build();
    }
}