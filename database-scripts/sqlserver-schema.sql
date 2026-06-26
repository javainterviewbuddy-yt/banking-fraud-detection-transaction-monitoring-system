CREATE TABLE customer_profile (
    id BIGINT IDENTITY PRIMARY KEY,
    customer_id VARCHAR(50) UNIQUE NOT NULL,
    customer_name VARCHAR(150),
    account_number VARCHAR(50),
    customer_segment VARCHAR(50),
    kyc_status VARCHAR(50),
    home_country VARCHAR(50),
    risk_category VARCHAR(50),
    registered_mobile VARCHAR(30),
    registered_email VARCHAR(150),
    status VARCHAR(30),
    created_at DATETIME2,
    updated_at DATETIME2
);

CREATE TABLE fraud_rule (
    id BIGINT IDENTITY PRIMARY KEY,
    rule_name VARCHAR(150),
    rule_type VARCHAR(80),
    rule_condition VARCHAR(2000),
    risk_score INT,
    priority INT,
    status VARCHAR(30),
    created_by VARCHAR(80),
    created_at DATETIME2
);

CREATE TABLE fraud_alert (
    id BIGINT IDENTITY PRIMARY KEY,
    alert_id VARCHAR(100) UNIQUE,
    transaction_id VARCHAR(100),
    customer_id VARCHAR(50),
    alert_type VARCHAR(100),
    risk_score INT,
    alert_status VARCHAR(50),
    alert_reason VARCHAR(2000),
    assigned_to VARCHAR(100),
    created_at DATETIME2,
    updated_at DATETIME2
);

CREATE TABLE fraud_case (
    id BIGINT IDENTITY PRIMARY KEY,
    case_id VARCHAR(100) UNIQUE,
    alert_id VARCHAR(100),
    customer_id VARCHAR(50),
    case_status VARCHAR(50),
    investigation_notes VARCHAR(2000),
    assigned_analyst VARCHAR(100),
    decision VARCHAR(80),
    closed_by VARCHAR(100),
    closed_at DATETIME2,
    created_at DATETIME2
);
