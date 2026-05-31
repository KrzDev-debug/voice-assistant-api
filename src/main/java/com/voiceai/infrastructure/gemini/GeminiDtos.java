package com.voiceai.infrastructure.gemini;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

// ---------- Request ----------

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class GeminiRequest {
    private List<GeminiContent> contents;

    @JsonProperty("system_instruction")
    private GeminiContent systemInstruction;
}

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class GeminiContent {
    private String role;
    private List<GeminiPart> parts;

    static GeminiContent ofText(String role, String text) {
        return GeminiContent.builder()
                .role(role)
                .parts(List.of(new GeminiPart(text)))
                .build();
    }
}

@Data
@NoArgsConstructor
@AllArgsConstructor
class GeminiPart {
    private String text;
}

// ---------- Response ----------

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
class GeminiResponse {
    private List<GeminiCandidate> candidates;
}

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
class GeminiCandidate {
    private GeminiContent content;
}
