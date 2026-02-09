--liquibase formatted sql
--changeset junior:202602011411-create-cards
--comment: cards table create

CREATE TABLE cards (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description VARCHAR(255) NOT NULL,
    `order` INT NOT NULL,
    board_column_id BIGINT NOT NULL,

    CONSTRAINT cards__boards_columns_fk
        FOREIGN KEY (board_column_id) REFERENCES boards_columns(id)
        ON DELETE CASCADE
) ENGINE=InnoDB;

--rollback DROP TABLE cards;
