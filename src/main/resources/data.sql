INSERT INTO user (email, password, first_name, last_name, enabled, confirmation_token, gender, authority, lastseen)
VALUES
('admin@medical.com', '$2a$10$UqAYH1nKmY.sW.5Y4a6rB.Z6.5q5Q5Q5Q5Q5Q5Q5Q5Q5Q5Q5Q5Q5', 'System', 'Admin', true, 'ByAdmin-Panel', 'MALE', 'ROLE_ADMIN', '28/08/2024 18:00:00'),
('doctor@medical.com', '$2a$10$UqAYH1nKmY.sW.5Y4a6rB.Z6.5q5Q5Q5Q5Q5Q5Q5Q5Q5Q5Q5Q5Q5', 'John', 'Doctor', true, 'ByAdmin-Panel', 'MALE', 'ROLE_DOCTOR', '28/08/2024 18:00:00'),
('user@medical.com', '$2a$10$UqAYH1nKmY.sW.5Y4a6rB.Z6.5q5Q5Q5Q5Q5Q5Q5Q5Q5Q5Q5Q5Q5', 'Test', 'User', true, 'user-token-123', 'MALE', 'ROLE_USER', '28/08/2024 18:00:00');