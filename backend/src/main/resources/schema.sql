CREATE DATABASE IF NOT EXISTS campus360_db;
USE campus360_db;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(160) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('PRINCIPAL', 'HOD', 'FACULTY', 'STUDENT') NOT NULL,
    department VARCHAR(80) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS events (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_code VARCHAR(40) NOT NULL UNIQUE,
    title VARCHAR(200) NOT NULL,
    department VARCHAR(80) NOT NULL,
    category VARCHAR(80) NOT NULL,
    description TEXT,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    poster_url VARCHAR(500),
    status VARCHAR(40) NOT NULL DEFAULT 'PENDING_HOD',
    lifecycle_stage INT NOT NULL DEFAULT 1,
    attendance_count INT DEFAULT 0,
    report_summary TEXT,
    faculty_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    archived_at TIMESTAMP NULL,
    CONSTRAINT fk_events_faculty FOREIGN KEY (faculty_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS approvals (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id BIGINT NOT NULL,
    reviewer_id BIGINT NOT NULL,
    stage ENUM('HOD', 'PRINCIPAL') NOT NULL,
    decision ENUM('APPROVED', 'REJECTED', 'FORWARDED') NOT NULL,
    comments TEXT,
    decided_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_approvals_event FOREIGN KEY (event_id) REFERENCES events(id),
    CONSTRAINT fk_approvals_reviewer FOREIGN KEY (reviewer_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS progress_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id BIGINT NOT NULL,
    day_number INT NOT NULL,
    session_title VARCHAR(200) NOT NULL,
    notes TEXT,
    photo_url VARCHAR(500),
    session_attendance INT DEFAULT 0,
    logged_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_logs_event FOREIGN KEY (event_id) REFERENCES events(id)
);
