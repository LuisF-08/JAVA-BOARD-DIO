--liquibase formatted sql
--changeset junior:202603021400-create-boards
--comment: boards table create

CREATE TABLE boards (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

--rollback DROP TABLE boards;
