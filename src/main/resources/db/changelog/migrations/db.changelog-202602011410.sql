--liquibase formatted sql
--changeset junior:202602011410
--comment: boards table create

CREATE TABLE BOARD(
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   name VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

--rollback DROP TABLE BOARD;