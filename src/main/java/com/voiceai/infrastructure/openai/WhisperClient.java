package com.voiceai.infrastructure.openai;

import com.voiceai.domain.ports.SpeechToTextPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Component;

/**
 * Implementação de SpeechToTextPort usando a API Whisper da OpenAI via OpenFeign.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class WhisperClient implements SpeechToTextPort {

    private final WhisperFeignClient feignClient;

    @Value("${openai.api-key}")
    private String apiKey;

    @Override
    public String transcribe(byte[] audioBytes) {
        log.debug("Enviando áudio para transcrição Whisper ({} bytes)", audioBytes.length);

        MockMultipartFile audioFile = new MockMultipartFile(
                "file",
                "audio.webm",
                "audio/webm",
                audioBytes
        );

        WhisperResponse response = feignClient.transcribe(
                "Bearer " + apiKey,
                audioFile,
                "whisper-1",
                "pt"
        );

        log.debug("Transcrição recebida: {}", response.getText());
        return response.getText();
    }
}
