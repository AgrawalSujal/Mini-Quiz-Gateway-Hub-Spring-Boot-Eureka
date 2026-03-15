<p align="center">
  <img src="assets/banner.svg" alt="Quiz Microservices Banner" width="100%" />
</p>

<h1 align="center">QuizProject - Spring Boot Microservices</h1>

<p align="center">
  A Java Spring microservices project with service discovery and centralized routing for quiz and question APIs.
</p>

## Tech Stack

<p>
  <img src="https://img.shields.io/badge/Java-21-007396?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21" />
  <img src="https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/Spring_Cloud-Gateway-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Cloud Gateway" />
  <img src="https://img.shields.io/badge/Netflix-Eureka-E50914?style=for-the-badge&logo=netflix&logoColor=white" alt="Netflix Eureka" />
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven" />
  <img src="https://img.shields.io/badge/MySQL-Connector-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL" />
  <img src="https://img.shields.io/badge/H2-In_Memory_DB-0F4C81?style=for-the-badge" alt="H2" />
</p>

- Java 21
- Spring Boot
- Spring Cloud Gateway
- Netflix Eureka (Service Registry + Discovery)
- Spring Data JPA
- H2 (in-memory)
- MySQL connector
- Maven

## Project Structure

- `serviceRegistry` - Eureka server (`port: 8083`)
- `apiGateWay` - API Gateway for routing (`port: 8085`)
- `QuestionService` - Question APIs + DB layer (`port: 8081`)
- `QuizService` - Quiz APIs + DB layer (`port: 8080`)

## Request Flow

1. Client sends request to API Gateway.
2. Gateway routes requests based on path.
3. Gateway discovers target services through Eureka.
4. Question and Quiz services process requests and return responses.

## Gateway Routes

- `/question/**` -> `QuestionService`
- `/quiz/**` -> `QuizService`

## Run Locally

Open a terminal in each module and start services in this order:

1. `serviceRegistry`
2. `QuestionService`
3. `QuizService`
4. `apiGateWay`

### Commands

```bash
cd serviceRegistry
./mvnw spring-boot:run
```

```bash
cd QuestionService
./mvnw spring-boot:run
```

```bash
cd QuizService
./mvnw spring-boot:run
```

```bash
cd apiGateWay
./mvnw spring-boot:run
```

For Windows PowerShell, you can use:

```powershell
.\mvnw.cmd spring-boot:run
```

## Useful Endpoints

- Eureka dashboard: `http://localhost:8083`
- Gateway base URL: `http://localhost:8085`
- Question API via gateway: `http://localhost:8085/question/...`
- Quiz API via gateway: `http://localhost:8085/quiz/...`

## Author

Agrawal Sujal
