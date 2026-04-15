# weather-platform-app
A reactive Spring Boot microservices-based Weather Platform using WebClient, Spring WebFlux, and API Gateway for scalable weather data aggregation.

# 🌦️ Weather Platform App

A **reactive microservices-based weather backend system** built using Spring Boot and Spring WebFlux.  
This project demonstrates real-world backend engineering concepts such as reactive programming, external API integration, DTO-based architecture, and scalable service design.

---

## 🚀 Overview

The Weather Platform App fetches real-time weather data from an external API (OpenWeather) and returns a **clean, structured response** using a reactive, non-blocking architecture.

It is designed as a foundation for a **microservices-based system**, with future support for API Gateway, caching, resilience patterns, and containerization.

---

## 🧱 Architecture

Client → Weather Service → OpenWeather API → DTO Mapping → Clean JSON Response

---

## 📦 Modules

### 1. Weather Service
- Fetches real-time weather data using WebClient
- Uses Spring WebFlux for non-blocking I/O
- Converts raw API response into a clean DTO

---

### 2. API Gateway (Planned)
- Request routing
- Rate limiting
- Authentication & filtering
- Central entry point for microservices

---

## ⚙️ Tech Stack

- Java 17+
- Spring Boot
- Spring WebFlux
- WebClient
- Maven
- OpenWeather API

---

## 🔥 Key Features

- 🌐 Reactive non-blocking API calls
- 📦 DTO-based clean response structure
- 🔗 External API integration
- 🧠 Layered architecture (Controller → Service → Client → DTO)
- ⚡ Microservices-ready design

---

## 📡 API Endpoint

### Get Weather by City

GET /weather?city={cityName}

Example:
GET /weather?city=Mumbai

---

## 📤 Sample Response

{
  "city": "Mumbai",
  "temperature": 31.5,
  "feelsLike": 37.2,
  "humidity": 62,
  "weather": "Haze",
  "windSpeed": 5.1
}

---

## 🏗️ Project Structure

com.kshitij.weather
 ├── controller
 ├── service
 ├── client
 ├── dto
 └── config

---

## 🧠 What I Learned

- Reactive programming using Spring WebFlux
- Non-blocking HTTP calls using WebClient
- DTO design and API response transformation
- External API integration
- Clean architecture principles
- Microservices design fundamentals

---

## 🚀 Future Improvements

- Spring Cloud API Gateway integration
- Redis caching for performance optimization
- Resilience4j (retry, circuit breaker, fallback)
- Docker containerization
- CI/CD pipeline using GitHub Actions
- Observability (logging, metrics, tracing)

---

## 🧠 Why This Project Matters

This project demonstrates:
- Real-world backend architecture thinking
- Microservices-ready system design
- Reactive programming skills
- External system integration
- Clean separation of concerns

---

## 👨‍💻 Author

Built by: Kshitij  
Purpose: Learning Spring Boot, Microservices, and Production-Level Backend Design
