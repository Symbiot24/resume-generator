package com.resumegenerator.config;

import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Configuration
public class EnvironmentValidationConfig {

    private static final Map<String, String> REQUIRED_PROPERTIES = new LinkedHashMap<>();
    private static final List<String> UNSAFE_PLACEHOLDER_VALUES = List.of(
            "change-me",
            "change-root-password",
            "password",
            "replace-with-at-least-256-bit-secret",
            "replace-when-ai-module-is-implemented",
            "your-mysql-user",
            "your-mysql-password",
            "your-mysql-root-password",
            "your-jwt-secret",
            "your-gemini-api-key",
            "your_mysql_user",
            "your_mysql_password",
            "your_mysql_root_password",
            "your_32_plus_character_jwt_signing_secret",
            "your_gemini_api_key"
    );

    static {
        REQUIRED_PROPERTIES.put("spring.datasource.url", "SPRING_DATASOURCE_URL");
        REQUIRED_PROPERTIES.put("spring.datasource.username", "SPRING_DATASOURCE_USERNAME");
        REQUIRED_PROPERTIES.put("spring.datasource.password", "SPRING_DATASOURCE_PASSWORD");
        REQUIRED_PROPERTIES.put("app.jwt.secret", "JWT_SECRET");
    }

    @Bean
    static BeanFactoryPostProcessor validateRequiredEnvironment(Environment environment) {
        return beanFactory -> {
            List<String> invalidVariables = REQUIRED_PROPERTIES.entrySet().stream()
                    .filter(entry -> isMissingOrUnsafe(environment.getProperty(entry.getKey())))
                    .map(Map.Entry::getValue)
                    .toList();

            if (environment.getProperty("app.ai.enabled", Boolean.class, false)
                    && isMissingOrUnsafe(environment.getProperty("app.ai.gemini-api-key"))) {
                invalidVariables = new java.util.ArrayList<>(invalidVariables);
                invalidVariables.add("GEMINI_API_KEY");
            }

            if (!invalidVariables.isEmpty()) {
                throw new IllegalStateException(
                        "Missing or unsafe environment configuration: " + String.join(", ", invalidVariables)
                );
            }
        };
    }

    private static boolean isMissingOrUnsafe(String value) {
        if (value == null || value.isBlank()) {
            return true;
        }

        String normalized = value.trim().toLowerCase(Locale.ROOT);
        return UNSAFE_PLACEHOLDER_VALUES.stream().anyMatch(normalized::equals);
    }
}
