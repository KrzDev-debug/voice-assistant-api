# 🎙️ API Inteligente com Reconhecimento de Fala

Projeto desenvolvido como entrega do desafio **"API Inteligente com Reconhecimento de Fala"** da [DIO](https://www.dio.me/).

> Spring Boot + Clean Architecture + Whisper OpenAI + Gemini AI + JWT

---

## 🎯 Tecnologias

| Tech | Uso |
|---|---|
| **Java 21** | Linguagem principal |
| **Spring Boot 3.2.5** | Framework base |
| **Spring Security + JWT** | Autenticação stateless |
| **OpenFeign** | Clients declarativos para APIs externas |
| **Whisper (OpenAI)** | Transcrição de voz para texto |
| **Gemini (Google AI)** | Geração de respostas inteligentes |
| **PostgreSQL + Flyway** | Banco de dados e migrations |
| **Lombok** | Redução de boilerplate |

---

## 🏛️ Clean Architecture

```
src/main/java/com/voiceai/
├── domain/
│   ├── entities/          → Conversation, Message
│   ├── ports/             → SpeechToTextPort, AIAssistantPort, ConversationRepository
│   └── usecases/          → ProcessVoiceUseCase, GetHistoryUseCase
├── application/
│   └── services/          → VoiceAssistantService
├── infrastructure/
│   ├── openai/            → WhisperClient, WhisperFeignClient
│   ├── gemini/            → GeminiClient, GeminiFeignClient
│   ├── persistence/       → ConversationRepositoryAdapter, ConversationJpaRepository
│   └── security/          → JwtService, JwtAuthFilter, UserEntity
└── interfaces/
    ├── controllers/       → VoiceAssistantController, AuthController
    ├── security/          → SecurityConfig
    └── dto/               → Dtos de entrada e saída
```

### Regras das camadas
- **Domain**: sem dependências externas (apenas Java puro)
- **Application**: orquestra use cases, usa apenas portas do domínio
- **Infrastructure**: implementa as portas; depende de frameworks (Spring, JPA, Feign)
- **Interfaces**: recebe requisições HTTP, converte DTOs, delega para serviços

---

## 🔄 Fluxo de Execução

```
🎙️ Áudio (multipart)
    ↓
🔐 JWT validado (JwtAuthFilter)
    ↓
⚙️ ProcessVoiceUseCase.execute()
    ↓
📝 Whisper transcreve áudio → texto
    ↓
🤖 Gemini gera resposta inteligente
    ↓
💾 Conversa persistida no PostgreSQL
    ↓
✅ { transcription, aiResponse }
```

---

## 🚀 Como Executar

### Pré-requisitos
- Java 21+
- Maven 3.8+
- PostgreSQL rodando localmente
- Chaves de API: OpenAI (Whisper) e Google (Gemini)

### Variáveis de ambiente necessárias

```bash
DATABASE_URL=jdbc:postgresql://localhost:5432/voiceai
DB_USERNAME=postgres
DB_PASSWORD=postgres
JWT_SECRET=sua-chave-secreta-longa-aqui
OPENAI_API_KEY=sk-...
GEMINI_API_KEY=AIza...
```

### Rodando

```bash
# Clonar o repositório
git clone https://github.com/KrzDev-debug/voice-assistant-api.git
cd voice-assistant-api

# Criar banco de dados
createdb voiceai

# Subir a aplicação
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

---

## 📡 Endpoints

### Auth

```
POST /api/v1/auth/register
Content-Type: application/json
{ "username": "joao", "password": "senha123" }

POST /api/v1/auth/login
Content-Type: application/json
{ "username": "joao", "password": "senha123" }
```

### Assistente (requer Bearer token)

```
POST /api/v1/assistant/voice
Authorization: Bearer <token>
Content-Type: multipart/form-data
audio: <arquivo de áudio .webm/.mp3>

GET /api/v1/assistant/history?page=0
Authorization: Bearer <token>
```

---

## 📚 Referências

- [DIO — Digital Innovation One](https://www.dio.me/)
- [OpenAI Whisper API Docs](https://platform.openai.com/docs/guides/speech-to-text)
- [Google Gemini API Docs](https://ai.google.dev/)
- [Clean Architecture — Robert C. Martin](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
