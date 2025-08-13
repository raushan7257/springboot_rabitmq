# RabbitMQ Microservices Example – UserService & EmailService

This project demonstrates **inter-service communication** between two Spring Boot microservices (`UserService` and `EmailService`) using **RabbitMQ** with **JSON message conversion**.

## 📌 Architecture

## (UserService) --> [RabbitMQ Exchange] --> (EmailService)


- **UserService** – Handles user registration and publishes a message to RabbitMQ.
- **EmailService** – Listens to RabbitMQ and sends a welcome email (simulated via logs).
- **RabbitMQ** – Acts as a message broker for asynchronous communication.

---

## 🚀 Features

- Two independent Spring Boot microservices
- RabbitMQ for event-driven communication
- JSON serialization/deserialization with `Jackson2JsonMessageConverter`
- REST API to trigger message publishing
- Local RabbitMQ setup via Docker

---

## 🛠 Prerequisites

- **Java 17+**
- **Maven**
- **Docker** (for local RabbitMQ)
- **Postman** (optional, for testing APIs)

---

## 📦 RabbitMQ Setup (Local)

1. **Run RabbitMQ with Management Plugin:**
   ```bash
   docker run -d --hostname my-rabbit \
   --name rabbitmq \
   -p 5672:5672 \
   -p 15672:15672 \
   rabbitmq:3-management
2. Access RabbitMQ Dashboard:

- URL: http://localhost:15672
- Username: guest
- Password: guest

## ⚙️ Application Properties
- Example (for both services):

  spring.rabbitmq.host=localhost  
  spring.rabbitmq.port=5672  
spring.rabbitmq.username=guest  
spring.rabbitmq.password=guest

# Service-specific settings
spring.application.name=userservice  # or emailservice


## ▶️ Running the Services
Start RabbitMQ (see setup above)

Run UserService:
cd userservice
mvn spring-boot:run

Run EmailService:
cd emailservice
mvn spring-boot:run

##  📬 API Usage  
   Register a New User

POST http://localhost:8080/register
Content-Type: application/json

{
    "email": "test@example.com",
    "password": "password123"
}
✅ Expected Flow:

UserService saves user (mock logic).

Publishes a message to RabbitMQ.

EmailService consumes message and logs a simulated email send.

## 📝 Example Log Output (EmailService)
Received User: User(email=test@example.com, password=password123)
![alt text](image.png)
![alt text](image-1.png)
Simulating sending:  welcome email to test@example.com