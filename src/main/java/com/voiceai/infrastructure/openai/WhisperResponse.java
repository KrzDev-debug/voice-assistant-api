package com.voiceai.infrastructure.openai;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

// DTO de resposta da API Whisper
@Data
public class WhisperResponse {

    @JsonProperty("text")
    private String text;
}
