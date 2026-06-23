CREATE DATABASE SmartCareerTracker;

USE SmartCareerTracker;

-- Users Table
CREATE TABLE Users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);

-- Applications Table
CREATE TABLE Applications (
    application_id INT PRIMARY KEY AUTO_INCREMENT,
    company_name VARCHAR(100) NOT NULL,
    role VARCHAR(100) NOT NULL,
    application_date DATE NOT NULL,
    status VARCHAR(50) NOT NULL,
    notes TEXT,
    user_id INT,
    
    FOREIGN KEY (user_id)
    REFERENCES Users(user_id)
    ON DELETE CASCADE
);

-- Interview Notes Table
CREATE TABLE InterviewNotes (
    note_id INT PRIMARY KEY AUTO_INCREMENT,
    application_id INT,
    question TEXT,
    answer TEXT,
    feedback TEXT,

    FOREIGN KEY (application_id)
    REFERENCES Applications(application_id)
    ON DELETE CASCADE
);