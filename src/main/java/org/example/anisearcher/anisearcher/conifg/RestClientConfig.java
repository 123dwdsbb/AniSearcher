package org.example.anisearcher.anisearcher.conifg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
    @Bean
    public RestClient restClient() {
        return RestClient.builder()
                .baseUrl("https://api.bgm.tv/v0")
                .defaultHeader("User-Agent", "AniAgent-App/1.0 (Java-SpringBoot-Study)")
                .defaultHeader("content-type", "application/json")
                .build();

    }
    @Bean
    public RestClient traceMoeClient() {
        return RestClient.builder()
                .baseUrl("https://api.trace.moe")
                .defaultHeader("User-Agent", "AniAgent-App/1.0 (Java-SpringBoot-Study)")
                .build();
    }
}

