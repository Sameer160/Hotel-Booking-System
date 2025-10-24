CREATE DATABASE hotel_db;
USE hotel_db;

CREATE TABLE hotel (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    location VARCHAR(100),
    rating INT
);

CREATE TABLE room (
    id INT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(20),
    type VARCHAR(50),
    price DOUBLE,
    available BOOLEAN DEFAULT TRUE,
    hotel_id INT,
    FOREIGN KEY (hotel_id) REFERENCES hotel(id)
);
