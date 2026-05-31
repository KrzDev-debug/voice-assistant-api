package com.voiceai.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Message {

    private String role;      // "user" ou "model"
    private String content;
}
