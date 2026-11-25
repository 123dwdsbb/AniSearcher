package org.example.anisearcher;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@MapperScan("org.example.anisearcher.anisearcher.Mapper")
public class AniSearcherApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(AniSearcherApplication.class, args);
        String apiKey = ctx.getEnvironment().getProperty("langchain4j.open-ai.chat-model.api-key");
        System.out.println("API KEY = " + mask(apiKey));
        System.out.println("BASE URL = " + ctx.getEnvironment().getProperty("langchain4j.open-ai.chat-model.base-url"));
    }

    private static String mask(String key) {
        if (key == null || key.length() < 8) {
            return "<not set or too short>";
        }
        return key.substring(0, 4) + "****" + key.substring(key.length() - 4);
    }
}
