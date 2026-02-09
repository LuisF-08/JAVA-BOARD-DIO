--liquibase formatted sql
--changeset junior:202602011412-create-blocks
--comment: blocks table create

CREATE TABLE blocks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    blocked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    block_reason VARCHAR(255) NOT NULL,
    unblocked_at TIMESTAMP NULL,
    unblock_reason VARCHAR(255),
    card_id BIGINT NOT NULL,

    CONSTRAINT blocks__cards_fk
        FOREIGN KEY (card_id) REFERENCES cards(id)
        ON DELETE CASCADE
) ENGINE=InnoDB;

--rollback DROP TABLE blocks;
