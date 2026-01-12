package com.br.samu.sudoko.ui;

import com.br.samu.sudoko.aplication.BoardInitializer;
import com.br.samu.sudoko.domain.Board;
import com.br.samu.sudoko.domain.Game;
import com.br.samu.sudoko.domain.GameState;
import com.br.samu.sudoko.domain.Move;
import com.br.samu.sudoko.domain.UniqueField;

import java.util.Scanner;

public class SudokuConsoleUI {

    private final Game game;
    private final Scanner scanner = new Scanner(System.in);

    public SudokuConsoleUI(Game game) {
        this.game = game;
    }

    public void start() {
        while (game.getState() == GameState.IN_PROGRESS) {
            printBoard();
            printMenu();

            int option = scanner.nextInt();

            switch (option) {
                case 1 -> handleMove();
                case 2 -> handleClear();
                case 0 -> {
                    System.out.println("Encerrando o jogo.");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }

        printBoard();
        System.out.println("🎉 Parabéns! Sudoku resolvido.");
    }

    // ======================
    // MENU
    // ======================
    private void printMenu() {
        System.out.println();
        System.out.println("1 - Inserir número");
        System.out.println("2 - Remover número");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    // ======================
    // JOGADA
    // ======================
    private void handleMove() {
        System.out.print("Linha (1-9): ");
        int row = scanner.nextInt() - 1;

        System.out.print("Coluna (1-9): ");
        int col = scanner.nextInt() - 1;

        System.out.print("Valor (1-9): ");
        int value = scanner.nextInt();

        Move move = new Move(row, col, value);
        game.applyMove(move);

        if (game.getState() == GameState.INVALID) {
            System.out.println("❌ Jogada inválida!");
        }
    }

    private void handleClear() {
        System.out.print("Linha (1-9): ");
        int row = scanner.nextInt() - 1;

        System.out.print("Coluna (1-9): ");
        int col = scanner.nextInt() - 1;

        Move move = new Move(row, col, null);
        game.applyMove(move);
    }

    // ======================
    // TABULEIRO
    // ======================
    private void printBoard() {
        Board board = game.getBoard();

        System.out.println();
        System.out.println("    1 2 3   4 5 6   7 8 9");

        for (int row = 0; row < 9; row++) {
            if (row % 3 == 0) {
                System.out.println("  +-------+-------+-------+");
            }

            System.out.print((row + 1) + " | ");

            for (int col = 0; col < 9; col++) {
                UniqueField field = board.getFields(row, col);

                if (field.isEpty()) {
                    System.out.print(". ");
                } else {
                    System.out.print(field.getNumber() + " ");
                }

                if ((col + 1) % 3 == 0) {
                    System.out.print("| ");
                }
            }
            System.out.println();
        }

        System.out.println("  +-------+-------+-------+");
    }

    // ======================
    // MAIN
    // ======================
    public static void main(String[] args) {
        Board board = BoardInitializer.createInitialBoard();
        Game game = new Game(board);

        SudokuConsoleUI ui = new SudokuConsoleUI(game);
        ui.start();
    }
}
