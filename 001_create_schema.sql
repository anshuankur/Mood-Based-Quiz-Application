-- Create database
CREATE DATABASE IF NOT EXISTS quizdb;
USE quizdb;

-- Questions table
CREATE TABLE IF NOT EXISTS questions (
  id INT AUTO_INCREMENT PRIMARY KEY,
  question_text VARCHAR(500) NOT NULL,
  option1 VARCHAR(255) NOT NULL,
  option2 VARCHAR(255) NOT NULL,
  option3 VARCHAR(255) NOT NULL,
  option4 VARCHAR(255) NOT NULL,
  correct_option TINYINT NOT NULL, -- 1..4
  mode VARCHAR(16) NOT NULL CHECK (mode IN ('NORMAL','STORY'))
);
