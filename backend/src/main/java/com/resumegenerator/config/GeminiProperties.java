package com.resumegenerator.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "app.ai")
public record GeminiProperties(
        boolean enabled,
        String geminiApiKey
) {
}
