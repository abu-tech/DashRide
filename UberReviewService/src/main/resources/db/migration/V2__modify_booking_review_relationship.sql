-- First drop the foreign key constraint from booking table
ALTER TABLE booking
DROP CONSTRAINT fk_booking_review;

-- Remove review_id column from booking table
ALTER TABLE booking
DROP COLUMN review_id;

-- Add booking_id column to booking_review table with foreign key constraint
ALTER TABLE booking_review
    ADD COLUMN booking_id BIGINT NOT NULL,
ADD CONSTRAINT fk_review_booking
    FOREIGN KEY (booking_id)
    REFERENCES booking(id);