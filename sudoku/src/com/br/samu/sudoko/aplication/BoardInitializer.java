package com.br.samu.sudoko.aplication;


import com.br.samu.sudoko.domain.Board;
import com.br.samu.sudoko.domain.UniqueField;

public class BoardInitializer {

    public static Board createInitialBoard() {
        UniqueField[][] fields = new UniqueField[9][9];

        fields[0][0] = new UniqueField(3, true);
        fields[0][1] = new UniqueField(5, true);
        fields[0][2] = new UniqueField(null, false);
        fields[0][3] = new UniqueField(null, false);
        fields[0][4] = new UniqueField(7, true);
        fields[0][5] = new UniqueField(null, false);
        fields[0][6] = new UniqueField(null, false);
        fields[0][7] = new UniqueField(null, false);
        fields[0][8] = new UniqueField(null, false);


        fields[1][0] =new UniqueField(6, true);
        fields[1][1] =new UniqueField(null, false);
        fields[1][2] =new UniqueField(null, false);
        fields[1][3] =new UniqueField(1, true);
        fields[1][4] =new UniqueField(9, true);
        fields[1][5] =new UniqueField(5, true);
        fields[1][6] =new UniqueField(null, false);
        fields[1][7] =new UniqueField(null, false);
        fields[1][8] =new UniqueField(null, false);


        fields[2][0] =new UniqueField(null, false);
        fields[2][1] =new UniqueField(9, true);
        fields[2][2] =new UniqueField(8, true);
        fields[2][3] =new UniqueField(null, false);
        fields[2][4] =new UniqueField(null, false);
        fields[2][5] =new UniqueField(null, false);
        fields[2][6] =new UniqueField(null, false);
        fields[2][7] =new UniqueField(6, true);
        fields[2][8] =new UniqueField(null, false);


        fields[3][0] =new UniqueField(8, true);
        fields[3][1] =new UniqueField(null, false);
        fields[3][2] =new UniqueField(null, false);
        fields[3][3] =new UniqueField(null, false);
        fields[3][4] =new UniqueField(6, true);
        fields[3][5] =new UniqueField(null, false);
        fields[3][6] =new UniqueField(null, false);
        fields[3][7] =new UniqueField(null, false);
        fields[3][8] =new UniqueField(3, true);


        fields[4][0] =new UniqueField(4, true);
        fields[4][1] =new UniqueField(null, false);
        fields[4][2] =new UniqueField(null, false);
        fields[4][3] =new UniqueField(8, true);
        fields[4][4] =new UniqueField(null, false);
        fields[4][5] =new UniqueField(3, true);
        fields[4][6] =new UniqueField(null, false);
        fields[4][7] =new UniqueField(null, false);
        fields[4][8] =new UniqueField(1, true);


        fields[5][0] =new UniqueField(7, true);
        fields[5][1] =new UniqueField(null, false);
        fields[5][2] =new UniqueField(null, false);
        fields[5][3] =new UniqueField(null, false);
        fields[5][4] =new UniqueField(2, true);
        fields[5][5] =new UniqueField(null, false);
        fields[5][6] =new UniqueField(null, false);
        fields[5][7] =new UniqueField(null, false);
        fields[5][8] =new UniqueField(6, true);


        fields[6][0] =new UniqueField(null, false);
        fields[6][1] =new UniqueField(6, true);
        fields[6][2] =new UniqueField(null, false);
        fields[6][3] =new UniqueField(null, false);
        fields[6][4] =new UniqueField(null, false);
        fields[6][5] =new UniqueField(null, false);
        fields[6][6] =new UniqueField(2, true);
        fields[6][7] =new UniqueField(8, true);
        fields[6][8] =new UniqueField(null, false);


        fields[7][0] =new UniqueField(null, false);
        fields[7][1] =new UniqueField(null, false);
        fields[7][2] =new UniqueField(null, false);
        fields[7][3] =new UniqueField(4, true);
        fields[7][4] =new UniqueField(1, true);
        fields[7][5] =new UniqueField(9, true);
        fields[7][6] =new UniqueField(null, false);
        fields[7][7] =new UniqueField(null, false);
        fields[7][8] =new UniqueField(5, true);


        fields[8][0] =new UniqueField(null, false);
        fields[8][1] =new UniqueField(null, false);
        fields[8][2] =new UniqueField(null, false);
        fields[8][3] =new UniqueField(null, false);
        fields[8][4] =new UniqueField(8, true);
        fields[8][5] =new UniqueField(null, false);
        fields[8][6] =new UniqueField(null, false);
        fields[8][7] =new UniqueField(null, false);
        fields[8][8] =new UniqueField(9, true);

        return new Board(fields);
    }
}
