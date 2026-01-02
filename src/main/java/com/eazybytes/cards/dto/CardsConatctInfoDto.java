package com.eazybytes.cards.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "cards")
public record CardsConatctInfoDto(
        String message,
        java.util.Map<String, String> contactDetails,
        java.util.List<String> onCallSupport) {
}
