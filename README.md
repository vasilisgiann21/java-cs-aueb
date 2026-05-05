# Javagotchi: An AI-Driven Discord Cyber-Daemon

**Javagotchi** is a stateful, multi-threaded virtual pet daemon that lives within a Discord server. It moves beyond simple console scripts by integrating a **local Large Language Model (LLM)** to give each pet a unique, sentient personality. The system is built on a non-blocking, asynchronous architecture to ensure high performance and system stability.

## 🛠 Technical Highlights
*   **Neural Link (Local AI):** Integrates with a locally hosted `llama3.2:1b` model to provide private, air-gapped conversational capabilities.
*   **Asynchronous Processing:** Utilizes `CompletableFuture` to prevent the AI's processing time from blocking the Discord gateway, keeping the bot responsive at all times.
*   **Polymorphic Brain:** Uses an abstract `GeneralPet` core that enforces unique species behaviors (sounds and identity prompts) through method overriding.
*   **Biological Heartbeat:** A background `ScheduledExecutorService` manages pet vitals (Hunger/Happiness) on a 12-hour cycle independently of user interaction.
*   **State-Machine Logic:** Orchestrates a 5-stage setup and interaction flow (State 0-4) to manage complex user sessions.

---

## 📂 Project Structure
```text
.
├── pom.xml                 # Maven configuration and dependencies (JDA, Gson)
├── src/main/java/com/elliot/petbot/
│   ├── Main.java           # Entry point and Discord JDA initialization
│   ├── CommandListener.java# Global event dispatcher and state machine
│   ├── OllamaClient.java   # REST client for local AI with stateful memory
│   ├── GeneralPet.java     # Abstract core for background logic and vitals
│   ├── Stat.java           # Encapsulated stat management and level logic
│   └── (Species).java      # Dog, Cat, Dragon, Slime implementations
└── README.md
```

## 🚀 Deployment Guide
Follow these steps to deploy the daemon on your local machine.

### 1. Prerequisites
*   Java 17 or higher
*   Maven (for dependency management)
*   Ollama (for local AI processing)
*   Discord Bot Token (from the Discord Developer Portal)

### 2. Install & Configure Ollama
Javagotchi requires a local instance of Ollama to handle the "Neural Link."
*   **Download Ollama:** Visit [ollama.com](https://ollama.com) and install it for your OS.
*   **Pull the Model:** Open your terminal and run the following command to download the specific 1-billion parameter model used by the daemon:
```bash
ollama pull llama3.2:1b
```
*   **Verify:** Ensure Ollama is running in the background. The bot connects to `http://localhost:11434`.

### 3. Setup Environment Variables
To keep the bot token secure, the system retrieves it from your environment variables.
*   **Windows (PowerShell):** `$env:Discord_Token="your_token_here"`
*   **Linux/macOS:** `export Discord_Token="your_token_here"`
*   **IntelliJ IDEA:** Go to Run > Edit Configurations, find your Main class, and add `Discord_Token=your_token_here` to the "Environment Variables" field.

### 4. Build and Run
Navigate to the project root directory and execute:
```bash
# Clean and compile the project
mvn clean compile

# Run the Main class
mvn exec:java -Dexec.mainClass="com.elliot.petbot.Main"
```

## 🎮 How to Use
Once the bot is online (Status: Online), use the following commands in your Discord server:

| Command | Action |
| :--- | :--- |
| `!start` | Initializes the setup wizard to choose your daemon species. |
| `!status` | Displays a report of the pet's current Hunger and Happiness levels. |
| `!feed` | Restores the pet's Hunger stat to maximum. |
| `!sound` | Triggers the species-specific sound (e.g., a Dragon's roar). |
| `!chat` | **Neural Link:** Enters a dedicated chat mode where the AI adopts the pet's persona. |
| `!stop` | Severs the Neural Link, wipes the AI's short-term memory, and returns to standard mode. |

> **Note on Passive Interaction:** You do not need to use `!play` manually. The bot is programmed to "play" with your pet automatically every time you send a message in the server, keeping its Happiness levels stable through your presence.

## 🧠 Concepts Applied
*   **Concurrency:** Non-blocking asynchronous task execution.
*   **AI Orchestration:** System-prompt injection and stateful context windows.
*   **Object-Oriented Design:** Deep use of Abstraction and Polymorphism.
*   **System Integrity:** Environment-variable based credential management.
