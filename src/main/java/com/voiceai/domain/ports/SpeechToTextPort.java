package com.voiceai.domain.ports;

/**
 * Porta de saída: abstração para transcrição de áudio em texto.
 * Implementada na camada de infraestrutura (WhisperClient).
 */
public interface SpeechToTextPort {

    /**
     * Transcreve um arquivo de áudio para texto.
     *
     * @param audioBytes bytes do arquivo de áudio
     * @return texto transcrito
     */
    String transcribe(byte[] audioBytes);
}
