DROP TABLE IF EXISTS appointment;
DROP TABLE IF EXISTS user;

CREATE TABLE user (
  id INT AUTO_INCREMENT PRIMARY KEY,
  email VARCHAR(255) NOT NULL UNIQUE,
  password VARCHAR(255),
  first_name VARCHAR(255),
  last_name VARCHAR(255),
  enabled BOOLEAN,
  confirmation_token VARCHAR(255),
  gender VARCHAR(50),
  authority VARCHAR(50),
  lastseen VARCHAR(255)
);

CREATE TABLE appointment (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255),
  appointment_date VARCHAR(255),
  appointment_time VARCHAR(255),
  description TEXT,
  reg_time VARCHAR(255)
);