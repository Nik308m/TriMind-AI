# 🧠 TriMind AI

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-brightgreen?logo=springboot)
![Spring AI](https://img.shields.io/badge/Spring%20AI-1.1.5-6DB33F?logo=spring)
![Ollama](https://img.shields.io/badge/Ollama-Local%20LLM-black)
![Mistral](https://img.shields.io/badge/Model-Mistral%207B-yellow)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Planned-blue?logo=postgresql)
![Status](https://img.shields.io/badge/Status-Work%20In%20Progress-yellow)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

**TriMind AI** is a multi-persona AI assistant platform that runs a **locally-hosted Mistral 7B model via Ollama**, orchestrated through **Spring AI** on a **Java 21 + Spring Boot** backend. Instead of one generic chatbot, it exposes three specialized AI personas — a general assistant, an email-writing assistant, and a coding assistant — each with tuned system prompts and conversational memory. 🚀

No external AI API keys, no cloud LLM costs — everything runs locally through Ollama. 🖥️

---

## 🚧 Project Status

This project is **actively in development**, and I'm being upfront about where things stand:

**✅ Working:**
- Three functional AI persona endpoints (Nik GPT, Email Assistant, Code Assistant) powered by Spring AI + Ollama + Mistral 7B
- Per-request conversational memory via Spring AI's `MessageWindowChatMemory`
- Clean REST API layer with CORS configured
- Tabbed browser chat UI (Thymeleaf + vanilla JS/CSS) wired to the live backend

**🔧 In progress:**
- PostgreSQL persistence for chat history (dependencies configured, not yet wired in)
- RAG (Retrieval-Augmented Generation) with vector search for context-aware responses
- An enterprise-style dashboard UI (currently a front-end concept, not yet backend-connected)

I'd rather ship this honestly mid-build than pretend it's finished — feedback and PRs are genuinely welcome. 🙌

---

## ✨ Features

- 🤖 **Nik GPT** — general-purpose conversational assistant
- 📧 **Email Assistant** — generates structured, professional emails
- 💻 **Code Assistant** — writes and explains code across multiple languages
- 🧠 Conversation memory within each session
- 🔌 Runs entirely on a **local LLM** — no external API costs
- 🌐 REST API + browser-based chat UI

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.5 |
| AI Orchestration | Spring AI 1.1.5 |
| LLM Runtime | Ollama (local) |
| Model | Mistral 7B |
| Database | PostgreSQL *(planned integration)* |
| Frontend | Thymeleaf, HTML, CSS, JavaScript |

---

## 🛠️ Installation

1. ☕ Install **Java 21**
2. 🦙 Install **[Ollama](https://ollama.com)** and pull the model:
   ```bash
   ollama pull mistral
   ```
3. 🐘 Install **PostgreSQL** (used for upcoming persistence features)
4. ⬇️ Clone the repository:
   ```bash
   git clone https://github.com/Nik308m/TriMind-AI.git
   cd TriMind-AI
   ```
5. 🔐 Set your database credentials as environment variables (never commit real passwords):
   ```bash
   export DB_PASSWORD=your_password_here
   ```
6. 🖥️ Open the project in **IntelliJ IDEA** (preferred), Eclipse, or NetBeans
7. ▶️ Run the application (or `mvn spring-boot:run`)
8. 🌐 Open your browser and navigate to:
   ```
   http://localhost:8083
   ```

---

## 📝 Usage

### Via the browser
Open the app and switch between the **Email**, **Code**, and **Nik** tabs to chat with each persona.

### Via the REST API
```bash
curl -X POST http://localhost:8083/api/nik-gpt \
  -H "Content-Type: application/json" \
  -d '{"message": "Explain dependency injection in one sentence"}'
```

Available endpoints:
- `POST /api/nik-gpt`
- `POST /api/email-assistant`
- `POST /api/code-assistant`

Each accepts `{ "message": "your text here" }` and returns the model's plain-text response.

---

## 🗺️ Roadmap

- [ ] Persist chat history to PostgreSQL
- [ ] Add RAG with vector similarity search for context-aware answers
- [ ] Connect the enterprise dashboard UI to live endpoints
- [ ] Add authentication for multi-user support
- [ ] Add unit and integration tests

---

## 🤝 Contributing

Contributions are welcome, especially given the project is still evolving:

- 🐛 Open an issue for bugs or suggestions
- 🛠️ Submit a pull request for improvements
- 💬 Feel free to discuss ideas via issues

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).

---

## 📧 Contact

Built by **Nikhil**. Questions or feedback welcome:

- 📧 Email: *nik.308m@gmail.com*
- 💼 LinkedIn: *https://www.linkedin.com/in/nikhil-patil-308k/*
- 🐙 GitHub: *https://github.com/Nik308m*




