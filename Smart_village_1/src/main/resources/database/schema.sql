CREATE DATABASE IF NOT EXISTS smartgram_bhayale;
USE smartgram_bhayale;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(30) NOT NULL DEFAULT 'MEMBER',
    enabled BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS members (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255),
    gender VARCHAR(20),
    date_of_birth DATE,
    age INT,
    mobile_number VARCHAR(20),
    email VARCHAR(255),
    address TEXT,
    ward_number INT,
    house_number VARCHAR(50),
    family_id VARCHAR(100),
    number_of_family_members INT,
    number_of_women INT,
    number_of_children INT,
    number_of_senior_citizens INT,
    occupation VARCHAR(100),
    is_farmer BOOLEAN DEFAULT FALSE,
    land_area VARCHAR(100),
    land_type VARCHAR(100),
    soil_type VARCHAR(100),
    irrigation_type VARCHAR(100),
    current_crop VARCHAR(100),
    registration_status VARCHAR(30) DEFAULT 'PENDING',
    user_id BIGINT,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS village (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    village_name VARCHAR(255) DEFAULT 'Bhayale',
    taluka VARCHAR(255),
    district VARCHAR(255),
    population INT,
    total_families INT,
    total_area VARCHAR(100),
    agricultural_area VARCHAR(100),
    number_of_wards INT,
    number_of_farmers INT,
    women_population INT,
    children_population INT,
    senior_citizens INT,
    schools INT,
    anganwadi INT,
    health_centre INT,
    water_sources VARCHAR(255),
    roads VARCHAR(255),
    electricity VARCHAR(255),
    important_places TEXT
);

CREATE TABLE IF NOT EXISTS complaints (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    complaint_id VARCHAR(50) UNIQUE,
    member_id BIGINT,
    title VARCHAR(255),
    category VARCHAR(50),
    description TEXT,
    ward INT,
    location VARCHAR(255),
    photo_url VARCHAR(255),
    created_date DATE,
    status VARCHAR(30) DEFAULT 'PENDING',
    sarpanch_response TEXT,
    resolution_date DATE,
    FOREIGN KEY (member_id) REFERENCES members(id)
);

CREATE TABLE IF NOT EXISTS schemes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    scheme_name VARCHAR(255),
    category VARCHAR(50),
    description TEXT,
    eligibility TEXT,
    benefits TEXT,
    required_documents TEXT,
    application_process TEXT,
    last_date DATE,
    official_website_link VARCHAR(255),
    status VARCHAR(30) DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS notices (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    notice_title VARCHAR(255),
    description TEXT,
    notice_date DATE,
    category VARCHAR(50),
    priority VARCHAR(30),
    attachment_url VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS events (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_name VARCHAR(255),
    event_date DATE,
    event_time TIME,
    location VARCHAR(255),
    description TEXT,
    event_type VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS water_bills (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    member_id BIGINT,
    house_number VARCHAR(50),
    bill_number VARCHAR(50),
    billing_month VARCHAR(50),
    previous_amount DECIMAL(10,2),
    current_amount DECIMAL(10,2),
    due_date DATE,
    payment_status VARCHAR(20) DEFAULT 'UNPAID',
    FOREIGN KEY (member_id) REFERENCES members(id)
);

CREATE TABLE IF NOT EXISTS payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    bill_id BIGINT,
    payment_date DATE,
    amount DECIMAL(10,2),
    payment_method VARCHAR(50),
    transaction_reference VARCHAR(100),
    FOREIGN KEY (bill_id) REFERENCES water_bills(id)
);

CREATE TABLE IF NOT EXISTS funds (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fund_source VARCHAR(255),
    fund_received DECIMAL(12,2),
    received_date DATE,
    purpose VARCHAR(255),
    project VARCHAR(255),
    amount_spent DECIMAL(12,2),
    remaining_amount DECIMAL(12,2),
    description TEXT,
    receipt_url VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS development_projects (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    project_name VARCHAR(255),
    description TEXT,
    budget DECIMAL(12,2),
    amount_spent DECIMAL(12,2),
    remaining_amount DECIMAL(12,2),
    start_date DATE,
    expected_completion_date DATE,
    progress_percentage INT,
    status VARCHAR(30) DEFAULT 'PLANNED',
    project_images VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS water_status (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    main_tank_level VARCHAR(50),
    other_tank_levels TEXT,
    water_supply_timing VARCHAR(255),
    water_availability VARCHAR(100),
    water_issues TEXT,
    maintenance_notices TEXT,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS emergency_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    member_id BIGINT,
    emergency_type VARCHAR(50),
    description TEXT,
    location VARCHAR(255),
    contact_number VARCHAR(20),
    photo_url VARCHAR(255),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (member_id) REFERENCES members(id)
);

INSERT INTO users (username, password, role, enabled) VALUES
('sarpanch', 'Sarpanch@123', 'SARPANCH', TRUE);

INSERT INTO village (
    village_name, taluka, district, population, total_families, total_area,
    agricultural_area, number_of_wards, number_of_farmers, women_population,
    children_population, senior_citizens, schools, anganwadi, health_centre,
    water_sources, roads, electricity, important_places
) VALUES (
    'Bhayale', 'Chandwad', 'Nashik', 1965, 363, '3.30 sq km', '2.57 sq km', 6, 430,
    936, 264, 215, 1, 1, 1, 'Borewell, Tank, Hand Pumps, Well', 'Village Roads, National Highway',
    'Fully electrified, MSEDCL', 'Gram Panchayat, Bhayale Branch Post Office, School, Temple, Water Tank'
);
