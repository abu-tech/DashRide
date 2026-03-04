CREATE TABLE IF NOT EXISTS exact_location (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    latitude DOUBLE NOT NULL,
    longitude DOUBLE NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE IF NOT EXISTS named_location (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    exact_location_id BIGINT NOT NULL,
    name VARCHAR(255) NOT NULL,
    zip_code VARCHAR(20) NOT NULL,
    city VARCHAR(255) NOT NULL,
    country VARCHAR(255) NOT NULL,
    state VARCHAR(255) NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    CONSTRAINT fk_named_location_exact_location
    FOREIGN KEY (exact_location_id)
    REFERENCES exact_location(id)
    ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS color (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL UNIQUE,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE IF NOT EXISTS dbconstant (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL UNIQUE,
    value VARCHAR(255) NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE IF NOT EXISTS otp (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(4) NOT NULL,
    sent_to_number VARCHAR(20) NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE IF NOT EXISTS car (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    plate_number VARCHAR(20) NOT NULL UNIQUE,
    color_id BIGINT NOT NULL,
    brand VARCHAR(255) NOT NULL,
    model VARCHAR(255) NOT NULL,
    car_type ENUM('XL','SUV','COMPACT_SUV','SEDAN') NOT NULL,
    driver_id BIGINT NOT NULL UNIQUE,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,

    CONSTRAINT fk_car_color
    FOREIGN KEY (color_id)
    REFERENCES color(id),

    CONSTRAINT fk_car_driver
    FOREIGN KEY (driver_id)
    REFERENCES driver(id)
    ON DELETE CASCADE
);

-- CREATE INDEX idx_cars_brand ON cars(brand);
-- CREATE INDEX idx_cars_model ON cars(model);
-- CREATE INDEX idx_named_locations_city ON named_locations(city);
-- CREATE INDEX idx_named_locations_country ON named_locations(country);
-- CREATE INDEX idx_named_locations_state ON named_locations(state);