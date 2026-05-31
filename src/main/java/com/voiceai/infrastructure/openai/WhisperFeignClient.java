package com.voiceai.infrastructure.openai;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(name = "whisper-client", url = "${openai.whisper-url}")
public interface WhisperFeignClient {

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    WhisperResponse transcribe(
            @RequestHeader("Authorization") String authorization,
            @RequestPart("file") MultipartFile file,
            @RequestPart("model") String model,
            @RequestPart("language") String language
    );
}
