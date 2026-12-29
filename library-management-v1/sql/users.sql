-- CREATE TABLE users (
-- id INTEGER PRIMARY KEY AUTO_INCREMENT,
-- user_name VARCHAR(40) NOT NULL,
-- password VARCHAR(60) NOT NULL,
-- email VARCHAR(60) UNIQUE NOT NULL,
-- wallet_amount DECIMAL(13,2) NULL DEFAULT 0,
-- enabled TINYINT NOT NULL DEFAULT TRUE,
-- is_registration_completed boolean DEFAULT FALSE,
-- institution_name VARCHAR(60),
-- employee_id VARCHAR(40),
-- faculty_verification VARCHAR(20),
-- created_at TIMESTAMP NOT NULL,
-- updated_at TIMESTAMP NOT NULL,
-- created_by INTEGER,
-- updated_by INTEGER,
-- CONSTRAINT fk_users_created_by
-- FOREIGN KEY(created_by) REFERENCES users(id),
-- CONSTRAINT fk_users_updated_by
-- FOREIGN KEY(updated_by) REFERENCES users(id),
-- CONSTRAINT chk_deposit_type
-- CHECK (faculty_verification IN (
-- 		"PENDING",
-- 		"APPROVED",
-- 		"REJECTED"
-- 	)
-- )
-- );

-- CREATE TABLE roles (
-- id INTEGER PRIMARY KEY AUTO_INCREMENT,
-- role VARCHAR(40) UNIQUE NOT NULL,
-- created_at TIMESTAMP NOT NULL,
-- updated_at TIMESTAMP NOT NULL,
-- created_by INTEGER NOT NULL,
-- updated_by INTEGER NOT NULL
-- );

-- CREATE TABLE user_roles(
-- id INTEGER PRIMARY KEY AUTO_INCREMENT,
-- user_id INTEGER NOT NULL,
-- role_id INTEGER NOT NULL,
-- enabled TINYINT NOT NULL DEFAULT TRUE,
-- created_at TIMESTAMP NOT NULL,
-- updated_at TIMESTAMP NOT NULL,
-- created_by INTEGER NOT NULL,
-- updated_by INTEGER NOT NULL,
-- CONSTRAINT fk_user_roles_user_id
-- FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE RESTRICT,
-- CONSTRAINT fk_user_roles_role_id
-- FOREIGN KEY(role_id) REFERENCES roles(id) ON DELETE RESTRICT
-- );


-- INSERT INTO users(id,user_name,password,email,wallet_amount,is_registration_completed,created_at,updated_at,created_by,updated_by)
-- VALUES (1,"ADMIN","$2a$12$rlFR3wzhvPlJ/Yhf4Kpe8evvoPhaVZaDgb5dbe8ff7oEbjxBYZBsi",
-- "admin@yopmail.com",300,1,NOW(),NOW(),NULL,NULL);

-- INSERT INTO roles(id,role,created_at,updated_at,created_by,updated_by)
-- VALUES (1,"ADMIN",NOW(),NOW(),1,1);

-- INSERT INTO user_roles(id,user_id,role_id,created_at,updated_at,created_by,updated_by)
-- VALUES (1,1,1,NOW(),NOW(),1,1);

-- USERS CRUD
-- SELECT user_name,password FROM users where enabled = TRUE;
-- INSERT INTO users(id,user_name,password,email,wallet_amount,created_at,updated_at,created_by,updated_by)
-- VALUES (5,"temp","$2a$12$rlFR3wzhvPlJ/Yhf4Kpe8evvoPhaVZaDgb5dbe8ff7oEbjxBYZBsi",
-- "temp@yopmail.com",250,NOW(),NOW(),1,1);
-- UPDATE users
-- SET user_name = "temp_user_name",updated_at = NOW(),updated_by = 1
-- WHERE id=5;

-- AUTH
-- SELECT email,password,enabled FROM users;
-- SELECT users.email,roles.role FROM user_roles
-- JOIN roles
-- ON roles.id = user_roles.role_id
-- JOIN users
-- ON users.id = user_roles.user_id
-- WHERE user_roles.enabled = 1 AND users.email = "moorthy@yopmail.com";

-- USE library_management;
-- DROP TABLE users
