package com.br.samu.sudoko.domain;

public class Game {

    private final Board board;
    private GameState state;

    public Game(Board board) {
        this.board = board;
        this.state = GameState.IN_PROGRESS;
    }

    public void setState(GameState state) {
        this.state = state;
    }

    public ValidationResult applyMove(Move move) {
        UniqueField field = board.getFields(move.getRow(), move.getColumn());

        try {
            if (move.getValue() == null) {
                field.clear();
            } else {
                field.setNumber(move.getValue());
            }
        } catch (IllegalStateException e) {
            return ValidationResult.error(e.getMessage());
        }

        if (!board.isValid()) {
            state = GameState.INVALID;
            return ValidationResult.error("Jogada errada");
        }

        if (board.isComplete()) {
            state = GameState.COMPLETED;
        }

        state = GameState.IN_PROGRESS;
        return ValidationResult.ok();
    }

    public GameState getState() {
        return state;
    }

    public Board getBoard() {
        return board;
    }
}

