package com.br.samu.sudoko.domain;

import java.util.HashSet;
import java.util.Set;

public class Validator {

    public static  boolean validateLine(UniqueField[][] board, int row){
        Set<Integer> seen = new HashSet<>();
        for (int col = 0; col < 9; col++) {
            UniqueField field = board[row][col];

            if (!field.isEpty()) {
                if (!seen.add(field.getNumber())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static  boolean validateColumn(UniqueField[][] board, int col){
        Set<Integer> seen = new HashSet<>();
        for (int row = 0; row < 9; row++) {
            UniqueField field = board[row][col];

            if (!field.isEpty()) {
                if (!seen.add(field.getNumber())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean validateBlock(UniqueField[][] board, int startRow, int startCol) {
        Set<Integer> seen = new HashSet<>();

        for (int row = startRow; row < startRow + 3; row++) {
            for (int col = startCol; col < startCol + 3; col++) {
                UniqueField field = board[row][col];

                if (!field.isEpty()) {
                    if (!seen.add(field.getNumber())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean validateAllBlocks(UniqueField[][] board) {
        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {
                if (!validateBlock(board, row, col)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean validateBoard(UniqueField[][] board) {
        for (int i = 0; i < 9; i++) {
            if (validateLine(board, i)) return false;
            if (validateColumn(board, i)) return false;
        }
        return validateAllBlocks(board);
    }

}
