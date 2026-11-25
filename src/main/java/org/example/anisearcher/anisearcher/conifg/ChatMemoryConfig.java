package org.example.anisearcher.anisearcher.conifg;

import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatMemoryConfig {
    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return memoryID -> MessageWindowChatMemory.builder()
                .id(memoryID)
                .maxMessages(10)
                .build();
    }
}
