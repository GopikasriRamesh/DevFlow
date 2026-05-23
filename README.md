# 🚀 DevFlow — Developer Productivity Toolkit

**DevFlow** is a modular, standalone command-line interface (CLI) productivity application engineered in Core Java. Designed as a lightweight utility suite for developers, it automates repetitive file operations, handles text storage workflows, generates cryptographically secure credentials, and integrates concurrent time management utilities—all packaged into a single, distributable execution layer.

---

## 🛠️ Core Features & Technical Implementation

*   **Smart Extension-Based Renamer:** Automates directory-wide batch renames by mapping unique file extensions to independent, synchronized counters using a `HashMap<String, Integer>` data structure.
*   **Automated Folder Organizer:** Scans chaotic root directories and dynamically maps files to structured sub-folders (e.g., `/Images`, `/Documents`) using physical filesystem transactions via the `java.io.File` API.
*   **Multi-Threaded Pomodoro Timer:** Utilizes Java concurrency paradigms to spin down countdown processes onto isolated worker threads while retaining an active listener on the main application execution thread for instant user interruption. Features synchronized hardware-level audio-visual alerts (`java.awt.Toolkit`).
*   **Secure Password Generator:** Implements `java.security.SecureRandom` combined with a Fisher-Yates array shuffling algorithm to guarantee high-entropy, unpredictable password generation matching custom character constraints.
*   **Persistent Note & Snippet Saver:** Implements high-performance local data stream persistence using buffered characters handlers (`BufferedReader` / `BufferedWriter`), complete with target tokenized search queries.

---

🚀 Getting Started & Execution
Prerequisites
Java Development Kit (JDK) 8 or higher installed on your local environment variable path.

Running the Pre-compiled Executable
Download the production release asset DevFlow.jar and launch it cleanly from your terminal shell:
java -jar DevFlow.jar

Local Manual Build Instructions
To compile the absolute source layout and output a fresh deployment artifact manually, clone the tree structure and execute the custom automated pipeline:

# Clone the repository
git clone [https://github.com/yourusername/DevFlow.git](https://github.com/yourusername/DevFlow.git)
cd DevFlow

# Run the build pipeline (Windows)
run.bat

