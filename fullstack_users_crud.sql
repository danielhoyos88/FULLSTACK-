CREATE DATABASE IF NOT EXISTS fullstack_users_crud;
USE fullstack_users_crud;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(30),
    role VARCHAR(50) NOT NULL,
    status VARCHAR(20) NOT NULL
);
