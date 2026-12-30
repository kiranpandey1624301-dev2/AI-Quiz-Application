# AI Java Quiz App

An AI-powered Java quiz application built using **Spring Boot, Spring AI, and Ollama (Llama 3.2)**. It generates random Java True/False questions using a locally running LLM and evaluates user answers with automatic score calculation.

## Features
- Generates 5 random Java questions.
- Uses AI to generate questions in JSON format.
- Displays one question at a time.
- Calculates scores automatically.
- Shows final results with correct answers.

## Tech Stack
Java 21, Spring Boot, Spring AI, Ollama, Llama 3.2, Thymeleaf, Maven.

## How to Run
1. Install Ollama and run `ollama pull llama3.2`.
2. Start Ollama.
3. Run `mvnw spring-boot:run`.
4. Open `http://localhost:8080` in your browser.

## AI Integration
Uses Spring AI `ChatClient` to generate questions and Jackson to convert AI-generated JSON into Java objects.
## Author
Kiran Pandey

GitHub: https://github.com/kiranpandey1624301-dev2
