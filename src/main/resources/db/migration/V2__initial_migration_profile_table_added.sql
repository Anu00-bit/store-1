CREATE TABLE profiles (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          user_id BIGINT NOT NULL UNIQUE,
                          bio VARCHAR(255),
                          phone_number VARCHAR(15),
                          date_of_birth DATE,
                          loyalty_points INT UNSIGNED DEFAULT 0,
                          FOREIGN KEY (user_id) REFERENCES users(id)
);


