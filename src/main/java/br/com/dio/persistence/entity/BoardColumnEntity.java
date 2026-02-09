package br.com.dio.persistence.entity;

import lombok.Data;

@Data
public class BoardColumnEntity {
    private Long id;
    private String name;
    private int order;
    private BoardColumnKindEnum kindEnum;
    private BoardEntity board = new BoardEntity();
    private BoardColumnKindEnum kind;

    public void setKind(BoardColumnKindEnum kind) {
        this.kind = kind;
    }
}
