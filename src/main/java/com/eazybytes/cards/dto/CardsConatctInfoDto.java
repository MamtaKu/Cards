package com.eazybytes.cards.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "cards")
@Getter
@Setter
//public record CardsConatctInfoDto(
//        String message,
//        java.util.Map<String, String> contactDetails,
//        java.util.List<String> onCallSupport) {
//}
public class CardsConatctInfoDto{
        private String message;
        private Map<String, String> contactDetails;
        private List<String> onCallSupport;
}
