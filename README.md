# Banking Fraud Detection and Transaction Monitoring System

**Client:** NorthBridge Bank, Australia  
**Domain:** Banking / Finance  
**Project Type:** Java Spring Boot Microservices Prototype

This is a GitHub-ready educational project created for interview preparation. It demonstrates how a banking fraud detection and transaction monitoring system can be designed using Java, Spring Boot microservices, event-driven communication concepts, risk scoring, rule evaluation, caching concepts, and fraud alert/case management.

> Disclaimer: All project names, client names, business flows, and examples are fictional and created only for educational and interview preparation purposes.

---

## Important Note

This is a simplified runnable prototype. Real banking fraud systems are much larger and include advanced ML models, real-time streaming platforms, strict compliance controls, high availability, production-grade security, and large-scale data pipelines.

To keep this project easy to run locally, each service uses H2 database by default. The repository also contains Docker Compose files for the enterprise-style supporting tools mentioned in the explanation: Apache Pulsar, Cassandra, Aerospike, and SQL Server.

---

## Microservices Included

| Service | Port | Responsibility |
|---|---:|---|
| customer-profile-service | 8081 | Customer and risk profile APIs |
| transaction-ingestion-service | 8082 | Receives transaction events and publishes/forwards them |
| transaction-monitoring-service | 8083 | Enriches and evaluates transaction patterns |
| risk-scoring-service | 8084 | Calculates fraud risk score using rule logic |
| fraud-alert-service | 8085 | Creates and manages fraud alerts |
| case-management-service | 8086 | Manages investigation cases |
| rule-management-service | 8087 | Manages fraud rules |
| device-intelligence-service | 8088 | Maintains device risk profile |
| notification-service | 8089 | Simulates customer/analyst notifications |
| audit-service | 8090 | Stores audit and compliance logs |

---

## Tech Stack Demonstrated

- Java 17
- Spring Boot 3.3.6
- Spring Web MVC
- Spring Data JPA
- H2 database for local runnable prototype
- Microsoft SQL Server concept for relational fraud/case/rule data
- Cassandra/ScyllaDB concept for high-volume transaction events
- Apache Pulsar concept for real-time event streaming
- Aerospike concept for customer/device/rule/velocity cache
- Drools-style fraud rule engine concept
- Okta OAuth2/JWT concept for security
- Docker Compose for supporting infrastructure
- Postman collection for API testing

---

## How to Run Locally

### 1. Build all modules

```bash
mvn clean install
```

### 2. Run required services

Open each service in IntelliJ and run its main application class, or use terminal:

```bash
cd customer-profile-service && mvn spring-boot:run
cd transaction-ingestion-service && mvn spring-boot:run
cd transaction-monitoring-service && mvn spring-boot:run
cd risk-scoring-service && mvn spring-boot:run
cd fraud-alert-service && mvn spring-boot:run
cd case-management-service && mvn spring-boot:run
cd rule-management-service && mvn spring-boot:run
cd device-intelligence-service && mvn spring-boot:run
cd notification-service && mvn spring-boot:run
cd audit-service && mvn spring-boot:run
```

### 3. Test transaction ingestion

```http
POST http://localhost:8082/transactions/ingest
Content-Type: application/json
```

```json
{
  "transactionId": "TXN10001",
  "customerId": "CUST1001",
  "accountNumber": "ACC998877",
  "amount": 250000,
  "currency": "AUD",
  "channel": "MOBILE_BANKING",
  "beneficiaryAccount": "BEN445566",
  "newBeneficiary": true,
  "deviceId": "DEV-NEW-001",
  "newDevice": true,
  "ipAddress": "45.11.22.33",
  "location": "Singapore",
  "homeCountry": "Australia"
}
```

---

## Project Flow

1. Transaction event comes to Transaction Ingestion Service.
2. Ingestion service validates mandatory fields.
3. It publishes a Pulsar-style event and forwards the event to Transaction Monitoring Service.
4. Monitoring service calculates velocity count and enriches the request.
5. Risk Scoring Service calculates risk score using rule logic.
6. If risk is high, Fraud Alert Service creates an alert.
7. Case Management Service can create an investigation case for the alert.
8. Notification Service simulates customer/analyst notifications.
9. Audit Service stores important actions for compliance.

---

## Interview Highlights

You can explain this project in interviews using these points:

- Real-time banking transaction monitoring
- Fraud risk scoring
- Velocity check using cache concept
- New device and new beneficiary risk detection
- Location mismatch detection
- Rule-engine-style fraud evaluation
- Event-driven microservices design
- Fraud alert and case investigation flow
- Audit and compliance tracking
- Production debugging using transaction ID and correlation ID
