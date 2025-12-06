-- Insert test admin user (password: admin123)
INSERT INTO users (username, email, password, first_name, last_name, role, active, created_at, updated_at)
VALUES ('admin', 'admin@abctelecom.com', '$2a$10$YourEncodedPasswordHere', 'Admin', 'User', 'ADMIN', true, NOW(), NOW());

-- Insert test customer service user (password: service123)
INSERT INTO users (username, email, password, first_name, last_name, role, active, created_at, updated_at)
VALUES ('service', 'service@abctelecom.com', '$2a$10$YourEncodedPasswordHere', 'Service', 'Representative', 'CUSTOMER_SERVICE', true, NOW(), NOW());

-- Insert test finance user (password: finance123)
INSERT INTO users (username, email, password, first_name, last_name, role, active, created_at, updated_at)
VALUES ('finance', 'finance@abctelecom.com', '$2a$10$YourEncodedPasswordHere', 'Finance', 'Manager', 'FINANCE', true, NOW(), NOW());

-- Insert test customer users
INSERT INTO users (username, email, password, first_name, last_name, phone_number, role, active, created_at, updated_at)
VALUES 
('customer1', 'customer1@email.com', '$2a$10$YourEncodedPasswordHere', 'John', 'Doe', '+1234567890', 'CUSTOMER', true, NOW(), NOW()),
('customer2', 'customer2@email.com', '$2a$10$YourEncodedPasswordHere', 'Jane', 'Smith', '+1987654321', 'CUSTOMER', true, NOW(), NOW()),
('customer3', 'customer3@email.com', '$2a$10$YourEncodedPasswordHere', 'Bob', 'Johnson', '+1555666777', 'CUSTOMER', true, NOW(), NOW());

-- Insert test customers
INSERT INTO customers (account_number, user_id, first_name, last_name, email, phone_number, billing_address, city, country, postal_code, registration_date, status, billing_cycle_day, payment_method)
VALUES 
('ACC-A1B2C3D4', 4, 'John', 'Doe', 'customer1@email.com', '+1234567890', '123 Main St', 'New York', 'USA', '10001', CURDATE(), 'ACTIVE', 1, 'CREDIT_CARD'),
('ACC-E5F6G7H8', 5, 'Jane', 'Smith', 'customer2@email.com', '+1987654321', '456 Oak Ave', 'Los Angeles', 'USA', '90001', CURDATE(), 'ACTIVE', 15, 'BANK_TRANSFER'),
('ACC-I9J0K1L2', 6, 'Bob', 'Johnson', 'customer3@email.com', '+1555666777', '789 Pine Rd', 'Chicago', 'USA', '60601', CURDATE(), 'ACTIVE', 20, 'DIGITAL_WALLET');

-- Insert test services
INSERT INTO services (phone_number, customer_id, plan_name, plan_type, monthly_charge, data_limit_gb, minutes_limit, sms_limit, status, activation_date)
VALUES 
('+1234567890', 1, 'Premium Plus', 'VOICE_AND_DATA', 99.99, 50, 3000, 1000, 'ACTIVE', NOW()),
('+1234567891', 1, 'Data Max', 'DATA', 49.99, 100, 0, 0, 'ACTIVE', NOW()),
('+1987654321', 2, 'Standard', 'VOICE_AND_DATA', 79.99, 30, 2000, 500, 'ACTIVE', NOW()),
('+1555666777', 3, 'Unlimited', 'UNLIMITED', 149.99, 200, 5000, 2000, 'ACTIVE', NOW());
