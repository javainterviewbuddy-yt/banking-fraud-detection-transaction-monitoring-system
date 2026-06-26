CREATE KEYSPACE IF NOT EXISTS fraud_monitoring
WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1};

USE fraud_monitoring;

CREATE TABLE IF NOT EXISTS transaction_events (
    customer_id text,
    transaction_time timestamp,
    transaction_id text,
    account_number text,
    transaction_amount decimal,
    transaction_type text,
    transaction_channel text,
    beneficiary_account text,
    device_id text,
    ip_address text,
    location text,
    event_status text,
    PRIMARY KEY ((customer_id), transaction_time, transaction_id)
) WITH CLUSTERING ORDER BY (transaction_time DESC);

CREATE TABLE IF NOT EXISTS transaction_risk_history (
    transaction_id text PRIMARY KEY,
    customer_id text,
    risk_score int,
    risk_reason text,
    rule_matched text,
    action_taken text,
    created_at timestamp
);
