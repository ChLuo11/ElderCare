CREATE TABLE family_elderly_assignment (
    id INT PRIMARY KEY AUTO_INCREMENT,
    family_id INT NOT NULL,
    elderly_id INT NOT NULL,
    relationship VARCHAR(50) NOT NULL,
    is_primary BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (family_id) REFERENCES user(id),
    FOREIGN KEY (elderly_id) REFERENCES elderly(id)
); 