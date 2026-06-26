# Run Steps

## Option 1: Simple local run with H2

This prototype is configured to run locally with H2 database by default.

```bash
mvn clean install
```

Run services in this order:

1. `risk-scoring-service` - port 8084
2. `fraud-alert-service` - port 8085
3. `transaction-monitoring-service` - port 8083
4. `transaction-ingestion-service` - port 8082
5. Other services as needed

## Option 2: Start enterprise-style infrastructure

```bash
docker compose up -d
```

This starts SQL Server, Cassandra, Pulsar, and Aerospike containers for demonstration.

## Test APIs

Import Postman collection from:

```text
postman-collection/banking-fraud-system.postman_collection.json
```
