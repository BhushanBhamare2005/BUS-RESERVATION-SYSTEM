-- Create Database
CREATE DATABASE IF NOT EXISTS bus_reservation_db;
USE bus_reservation_db;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15) NOT NULL,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Buses Table
CREATE TABLE IF NOT EXISTS buses (
    bus_id INT AUTO_INCREMENT PRIMARY KEY,
    bus_name VARCHAR(100) NOT NULL,
    bus_number VARCHAR(20) UNIQUE NOT NULL,
    source VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    departure_time TIME NOT NULL,
    arrival_time TIME NOT NULL,
    total_seats INT NOT NULL,
    available_seats INT NOT NULL,
    fare DECIMAL(10, 2) NOT NULL,
    bus_type VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Reservations Table
CREATE TABLE IF NOT EXISTS reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    bus_id INT NOT NULL,
    reservation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    number_of_seats INT NOT NULL,
    total_fare DECIMAL(10, 2) NOT NULL,
    seat_numbers VARCHAR(255),
    status VARCHAR(20) DEFAULT 'CONFIRMED',
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (bus_id) REFERENCES buses(bus_id) ON DELETE CASCADE
);

-- Transactions Table (Payment Records)
CREATE TABLE IF NOT EXISTS transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    bus_id INT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    payment_method VARCHAR(50) NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',
    transaction_reference VARCHAR(100) UNIQUE,
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (bus_id) REFERENCES buses(bus_id) ON DELETE CASCADE
);

-- Insert Sample Buses
INSERT INTO buses (bus_name, bus_number, source, destination, departure_time, arrival_time, total_seats, available_seats, fare, bus_type)
VALUES 
('Express Bus Ltd', 'EXP-001', 'New York', 'Boston', '08:00:00', '12:00:00', 50, 50, 45.50, 'AC'),
('City Coach', 'CC-002', 'New York', 'Philadelphia', '09:30:00', '13:30:00', 45, 45, 35.75, 'Non-AC'),
('Premium Travel', 'PT-003', 'Boston', 'Washington DC', '07:00:00', '14:00:00', 40, 40, 65.00, 'AC Sleep'),
('Quick Routes', 'QR-004', 'Philadelphia', 'New York', '10:00:00', '13:00:00', 50, 50, 38.50, 'AC'),
('Comfort Journey', 'CJ-005', 'Boston', 'New York', '11:00:00', '15:00:00', 42, 42, 42.25, 'AC');

-- Create Index for better query performance
CREATE INDEX idx_user_email ON users(email);
CREATE INDEX idx_bus_route ON buses(source, destination);
CREATE INDEX idx_reservation_user ON reservations(user_id);
CREATE INDEX idx_reservation_bus ON reservations(bus_id);
CREATE INDEX idx_transaction_user ON transactions(user_id);
CREATE INDEX idx_transaction_method ON transactions(payment_method);
CREATE INDEX idx_transaction_status ON transactions(status);


