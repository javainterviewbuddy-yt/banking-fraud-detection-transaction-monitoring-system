# Architecture Overview

```text
Angular Fraud Dashboard
        |
 Envoy / AWS API Gateway
        |
 ---------------------------------------------------------------
 | Customer Profile Service   | Transaction Ingestion Service  |
 | Device Intelligence Service| Transaction Monitoring Service|
 | Risk Scoring Service       | Rule Management Service       |
 | Fraud Alert Service        | Case Management Service       |
 | Notification Service       | Audit Service                 |
 ---------------------------------------------------------------
        |
 Data Layer: SQL Server + Cassandra/ScyllaDB
 Cache: Aerospike
 Stream: Apache Pulsar
 Stream Processing: Apache Flink
 Rule Engine: Drools-style rules
 Observability: Datadog + CloudWatch
 Security: Okta OAuth2 / JWT
```

## Important Runtime Flow

1. Transaction arrives from banking channel.
2. Transaction Ingestion Service validates and stores event.
3. Event is published to `transaction.incoming.topic`.
4. Transaction Monitoring Service enriches transaction.
5. Risk Scoring Service calculates risk score.
6. High-risk transaction creates fraud alert.
7. Case can be created for manual investigation.
8. Notification and Audit Services process supporting events.
