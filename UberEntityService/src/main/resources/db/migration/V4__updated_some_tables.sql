ALTER TABLE driver
    ADD COLUMN driver_approval_status ENUM('APPROVED','DENIED','PENDING') NULL,
    ADD COLUMN last_known_location_id BIGINT NULL,
    ADD COLUMN home_location_id BIGINT NOT NULL,
    ADD COLUMN active_city VARCHAR(255) NOT NULL,
    ADD COLUMN is_available BIT(1) NOT NULL,
    ADD COLUMN rating DOUBLE NULL DEFAULT 0.00,

    ADD CONSTRAINT check_rating CHECK (rating >= 0.00 AND rating <= 5.00),
    ADD CONSTRAINT fk_driver_last_known_location
        FOREIGN KEY (last_known_location_id)
        REFERENCES exact_location(id),
    ADD CONSTRAINT fk_driver_home_location
        FOREIGN KEY (home_location_id)
        REFERENCES exact_location(id);

ALTER TABLE passenger
    ADD COLUMN active_booking_id BIGINT NULL,
    ADD COLUMN rating DOUBLE NULL DEFAULT 0.00,
    ADD COLUMN last_known_location_id BIGINT NULL,
    ADD COLUMN home_location_id BIGINT NOT NULL,

    ADD CONSTRAINT check_passenger_rating CHECK (rating >= 0.00 AND rating <= 5.00),
    ADD CONSTRAINT fk_passenger_active_booking
        FOREIGN KEY (active_booking_id)
        REFERENCES booking(id)
        ON DELETE SET NULL,
    ADD CONSTRAINT fk_passenger_last_known_location
        FOREIGN KEY (last_known_location_id)
        REFERENCES exact_location(id),
    ADD CONSTRAINT fk_passenger_home_location
        FOREIGN KEY (home_location_id)
        REFERENCES exact_location(id);

ALTER TABLE booking
    ADD COLUMN start_location_id BIGINT NOT NULL,
    ADD COLUMN end_location_id BIGINT NOT NULL,

    ADD CONSTRAINT fk_booking_start_location
        FOREIGN KEY (start_location_id)
        REFERENCES exact_location(id),
    ADD CONSTRAINT fk_booking_end_location
        FOREIGN KEY (end_location_id)
        REFERENCES exact_location(id);