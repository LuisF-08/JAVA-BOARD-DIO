--liquibase formatted sql
--changeset junior:202602011410-create-boards-columns
--comment: boards_columns table create

CREATE TABLE boards_columns (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    `order` INT NOT NULL,
    kind VARCHAR(7) NOT NULL,
    board_id BIGINT NOT NULL,

    CONSTRAINT boards_columns__boards_fk
        FOREIGN KEY (board_id) REFERENCES boards(id)
        ON DELETE CASCADE,

    CONSTRAINT uk_board_id_order
        UNIQUE (board_id, `order`)
) ENGINE=InnoDB;

--rollback DROP TABLE boards_columns;
