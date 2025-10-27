-- Health Appointment Booking System - Database Setup Script
-- PostgreSQL Database

-- Create Database
CREATE DATABASE health_booking_db;

-- Connect to the database
\c health_booking_db;

-- Note: Tables will be auto-created by Hibernate on application startup
-- This script is provided for reference and manual setup if needed

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    phone_number VARCHAR(50),
    role VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- Patients Table
CREATE TABLE IF NOT EXISTS patients (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id),
    date_of_birth DATE,
    gender VARCHAR(20),
    address VARCHAR(500),
    blood_group VARCHAR(10),
    medical_history TEXT
);

-- Doctors Table
CREATE TABLE IF NOT EXISTS doctors (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id),
    specialization VARCHAR(255) NOT NULL,
    qualification VARCHAR(255),
    experience_years INTEGER,
    consultation_fee VARCHAR(50),
    available_days VARCHAR(255),
    available_time_start VARCHAR(10),
    available_time_end VARCHAR(10),
    is_available BOOLEAN DEFAULT TRUE
);

-- Appointments Table
CREATE TABLE IF NOT EXISTS appointments (
    id BIGSERIAL PRIMARY KEY,
    patient_id BIGINT NOT NULL REFERENCES patients(id),
    doctor_id BIGINT NOT NULL REFERENCES doctors(id),
    appointment_date_time TIMESTAMP NOT NULL,
    status VARCHAR(50) NOT NULL,
    reason_for_visit VARCHAR(500),
    doctor_notes TEXT,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- Indexes for better query performance
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_patients_user_id ON patients(user_id);
CREATE INDEX idx_doctors_user_id ON doctors(user_id);
CREATE INDEX idx_doctors_specialization ON doctors(specialization);
CREATE INDEX idx_appointments_patient ON appointments(patient_id);
CREATE INDEX idx_appointments_doctor ON appointments(doctor_id);
CREATE INDEX idx_appointments_datetime ON appointments(appointment_date_time);
CREATE INDEX idx_appointments_status ON appointments(status);

-- Sample Data for Testing (Optional)

-- Insert a sample patient user
INSERT INTO users (email, password, full_name, phone_number, role, created_at, updated_at)
VALUES ('patient@example.com', '$2a$10$YourHashedPasswordHere', 'John Doe', '+1234567890', 'PATIENT', NOW(), NOW())
ON CONFLICT (email) DO NOTHING;

-- Insert a sample doctor user
INSERT INTO users (email, password, full_name, phone_number, role, created_at, updated_at)
VALUES ('doctor@example.com', '$2a$10$YourHashedPasswordHere', 'Dr. Jane Smith', '+0987654321', 'DOCTOR', NOW(), NOW())
ON CONFLICT (email) DO NOTHING;

-- Note: Use the application's registration feature to create users with properly hashed passwords
-- The passwords above are placeholders and won't work for login

-- Grant necessary permissions (adjust username as needed)
-- GRANT ALL PRIVILEGES ON DATABASE health_booking_db TO your_username;
-- GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO your_username;
-- GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO your_username;
