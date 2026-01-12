package com.br.samu.sudoko.domain;

public class Board {

    private final  UniqueField[][] fields;

    public Board(UniqueField[][] fields) {
        this.fields = fields;
    }

    public UniqueField getFields(int row,int col) {
        return fields[row][col];
    }

    public boolean isValid(){
        for (int i = 0; i < 9; i++ ){
            if (Validator.validateLine(fields, i)) return false;
            if (Validator.validateColumn(fields, i)) return false;
        }
        return Validator.validateBoard(fields);
    }

    public boolean isComplete() {
        for (UniqueField[] row : fields) {
            for (UniqueField field : row) {
                if (field.isEpty()) return false;
            }
        }
        return true;
    }

}
