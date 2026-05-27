# 🚀 GCP Demo Project

This project demonstrates a cloud-based application built using **Google Cloud Platform (GCP)** services with a focus on event-driven architecture, messaging, and data persistence.

It showcases how modern backend systems can integrate **Spring Boot APIs, Pub/Sub messaging, and MongoDB ** for scalable and decoupled microservice-style communication.

---

## 📌 Features

- Spring Boot REST APIs
- Google Cloud Pub/Sub integration
- MongoDB Atlas for data storage
- Publisher–Subscriber messaging model
- Multiple subscribers for message processing
- API endpoint to fetch stored messages
- Postman support for testing

---

## 🏗️ Architecture

Client (Postman / UI)
        |
        v
Spring Boot REST API
        |
        v
Google Cloud Pub/Sub Topic
        |
   -------------------
   |                 |
Subscriber 1     Subscriber 2
   |                 |
   v                 v
MongoDB    Message Logger / Processor

---

## ⚙️ Tech Stack

- Java 17+
- Spring Boot
- Google Cloud Platform (Pub/Sub)
- MongoDB Atlas
- Maven
- Postman

---

## 🚀 Getting Started

### 1. Clone the repository

git clone https://github.com/srividyatalluri01/gcpdemo.git
cd gcpdemo

---

### 2. Configure application properties

Create `application.properties` file:

spring.data.mongodb.uri=YOUR_MONGODB_CONNECTION_STRING
spring.cloud.gcp.project-id=YOUR_GCP_PROJECT_ID
spring.cloud.gcp.credentials.location=classpath:service-account.json

⚠️ Never commit credentials or service account JSON files.

---

### 3. Build the project

mvn clean install

---

### 4. Run the application

mvn spring-boot:run

---

## 📬 API Endpoints

### Publish Message

POST /api/publish

Request Body:
{
  "message": "Hello GCP Pub/Sub"
}

---

### Get All Messages

GET /api/messages

---

## 🔄 Pub/Sub Flow

1. Client sends request to API
2. Message is published to Pub/Sub topic
3. Subscribers receive messages
4. Data is stored in MongoDB Atlas
5. Additional processing/logging happens in subscribers

---

## 🧪 Testing

curl -X POST http://localhost:8080/api/publish \
-H "Content-Type: application/json" \
-d '{"message":"Test GCP PubSub"}'

---

## 🔐 Security Best Practices

- Never store service account keys in GitHub
- Use GCP Secret Manager for secrets
- Apply least privilege IAM roles
- Enable audit logging

---

## 📈 Future Enhancements

- Kafka integration option
- Retry & dead-letter queue handling
- JWT authentication
- Docker & Kubernetes deployment
- Centralized logging (Stackdriver / ELK)

---

## 👩‍💻 Author

Srividya Talluri  
GCP | Spring Boot | Backend Developer

---

## 📄 License

This project is open-source under the MIT License.
