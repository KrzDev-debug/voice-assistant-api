package com.voiceai.infrastructure.gemini;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "gemini-client", url = "${gemini.url}")
public interface GeminiFeignClient {

    @PostMapping("/models/gemini-pro:generateContent")
    GeminiResponse generateContent(
            @RequestParam("key") String apiKey,
            @RequestBody GeminiRequest request
    );
}
