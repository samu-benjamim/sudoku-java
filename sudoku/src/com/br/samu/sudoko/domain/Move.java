package com.br.samu.sudoko.domain;

public class Move {

    private  final int row;
    private  final int column;
    private  final Integer value;

    public Move(int row, int column, Integer value) {
        this.row = row;
        this.column = column;
        this.value = value;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public Integer getValue() {
        return value;
    }
}
