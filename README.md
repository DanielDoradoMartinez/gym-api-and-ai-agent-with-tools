# 🏋️ Gym Management System with AI Agent

This project demonstrates how a traditional **Spring Boot backend** can be combined with a **tool-based AI agent** to enable natural language interaction with a gym management system.

The repository is structured into two main components:

* `backend/` → Spring Boot REST API
* `agent/` → AI agent (Jupyter Notebook using LangChain)

---

## 📂 Project Structure

```text
gym-management-system/
├── backend/   # Spring Boot backend (Java)
└── agent/     # AI agent (Python / Jupyter)
```

---

## 🚀 Features

### Backend (Spring Boot)

* REST API for:

  * Members
  * Activities
  * Enrollments
* MVC architecture
* DTO-based data transfer
* Basic security configuration (demo purposes)
* In-memory database (H2)

### AI Agent

* Built with LangChain
* Uses custom tools to call backend endpoints
* Answers natural language queries
* Integrates with Hugging Face models
* Designed to run easily in Google Colab

---

## 🧠 Example Use Case

You can ask the agent questions like:

> "List all members"
> "Get the details of member with ID 2"
> "Show all available activities"

The agent will:

1. Select the appropriate tool
2. Call the backend API
3. Process the response
4. Return a natural language answer

---

## 🛠️ Tech Stack

### Backend

* Java 17
* Spring Boot
* Maven
* Spring Security
* H2 Database

### Agent

* Python
* Jupyter Notebook
* LangChain
* Hugging Face Inference API
* Requests
* Pyngrok (optional)

---

## ⚙️ Getting Started

## 1. Clone the repository

```bash
git clone https://github.com/your-username/gym-management-system.git
cd gym-management-system
```

---

## 2. Run the backend

```bash
cd backend
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The API will start at:

```text
http://localhost:2021
```

---

## 3. Run the AI agent

```bash
cd agent
```

Open the notebook:

```text
gym-ai-agent-server.ipynb
```

---

## ☁️ Running with Google Colab

The AI agent is designed to run easily in Google Colab.

### Steps:

1. Upload the notebook to Colab or open it from GitHub
2. Install dependencies:

```python
!pip install langchain langchain-community requests python-dotenv huggingface_hub pyngrok
```

3. Set environment variables:

```python
import os

os.environ["HUGGINGFACEHUB_API_TOKEN"] = "YOUR_API_KEY"
os.environ["API_BASE_URL"] = "http://your-api-url"
os.environ["NGROK_AUTH_TOKEN"] = "YOUR_NGROK_TOKEN"
```

4. Run all cells

---

## 🔐 Environment Variables

Create a `.env` file in the `agent/` folder:

```env
HUGGINGFACEHUB_API_TOKEN=your_token_here
API_BASE_URL=http://localhost:2021
NGROK_AUTH_TOKEN=your_ngrok_token_here


## 🔗 How Backend and Agent Work Together

* The backend exposes REST endpoints
* The agent uses tools to call those endpoints
* The agent translates natural language into API calls

This separation allows:

* clean backend design
* flexible AI interaction layer

---

## 📌 Notes

* This project is designed for **demo and educational purposes**
* Security configuration is simplified
* Data is generated for testing (no real user data)

