-- Review table (Parent table for inheritance)
CREATE TABLE IF NOT EXISTS booking_review (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    content VARCHAR(255) NOT NULL,
    rating DOUBLE NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

-- PassengerReview table (Inherits from Review)
CREATE TABLE IF NOT EXISTS passenger_review (
    id BIGINT PRIMARY KEY,
    passenger_review_content VARCHAR(255) NOT NULL,
    passenger_rating DOUBLE NOT NULL,
    CONSTRAINT fk_passenger_review_parent
    FOREIGN KEY (id)
    REFERENCES booking_review(id)
    ON DELETE CASCADE
);

-- Driver table
CREATE TABLE IF NOT EXISTS driver (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    license_number VARCHAR(255) NOT NULL,
    phone_number VARCHAR(255) NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT uk_driver_license UNIQUE (license_number),
    CONSTRAINT uk_driver_phone UNIQUE (phone_number)
);

-- Passenger table
CREATE TABLE IF NOT EXISTS passenger (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    phone_number VARCHAR(255) NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT uk_passenger_phone UNIQUE (phone_number)
);

-- Booking table
CREATE TABLE IF NOT EXISTS booking (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    booking_status ENUM('SCHEDULED','CANCELLED','CAB_ARRIVED','ASSIGNING_DRIVER','IN_RIDE','COMPLETED') NOT NULL,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP,
    total_distance BIGINT,
    driver_id BIGINT,
    passenger_id BIGINT,
    review_id BIGINT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    -- Foreign key constraints with explicit names and delete behaviors
    CONSTRAINT fk_booking_driver
    FOREIGN KEY (driver_id)
    REFERENCES driver(id)
    ON DELETE SET NULL,    -- If a driver is deleted, keep the booking but remove driver reference

    CONSTRAINT fk_booking_passenger
    FOREIGN KEY (passenger_id)
    REFERENCES passenger(id)
    ON DELETE SET NULL,    -- If a passenger is deleted, keep the booking but remove passenger reference

    CONSTRAINT fk_booking_review
    FOREIGN KEY (review_id)
    REFERENCES booking_review(id)
    ON DELETE SET NULL     -- If a review is deleted, keep the booking but remove review reference
);