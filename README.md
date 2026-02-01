# 🚀 Distributed Notification Service

A high-throughput, scalable notification system engineered with **Spring Boot**, **Kafka**, **Redis**, and **MongoDB**. Designed to handle **100k+ concurrent requests** using an event-driven architecture to decouple ingestion from processing.

## 🏗 System Architecture

**Flow:** `Client` -> `API Gateway` -> `Kafka` -> `Consumer Workers` -> `3rd Party Providers`

### **Core Components**

1.  **Producer Service (API Gateway):**

    - **Tech:** Spring Boot Web, Redis, Kafka Producer.
    - **Role:** Validates requests and implements **Rate Limiting** (Fixed Window Counter) to prevent abuse.
    - **Performance:** Returns `202 Accepted` immediately (Non-blocking I/O).

2.  **Message Broker (Kafka):**

    - **Role:** Acts as a persistent buffer/shock absorber during traffic spikes.
    - **Topic:** `notification.send`

3.  **Consumer Service (Worker):**
    - **Tech:** Spring Boot (Non-Web), MongoDB, JavaMailSender.
    - **Role:** Asynchronously processes messages, sends emails/SMS, and handles retries.
    - **Persistence:** Logs every transaction status (`SENT`/`FAILED`) to MongoDB for audit trails.

## 🛠 Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot 3.x
- **Messaging:** Apache Kafka (Confluent)
- **Caching/Limiting:** Redis (Alpine)
- **Database:** MongoDB (NoSQL)
- **DevOps:** Docker & Docker Compose

## 🚀 How to Run Locally

### Prerequisites

- Docker Desktop installed & running.
- Java 17+ installed.

### 1. Start Infrastructure

Spin up Kafka, Zookeeper, Redis, and MongoDB using Docker Compose:

```bash
docker-compose up -d
```
