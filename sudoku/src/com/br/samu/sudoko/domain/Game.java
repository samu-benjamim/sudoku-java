package com.br.samu.sudoko.domain;

public class Game {

    private final Board board;
    private GameState state;

    public Game(Board board) {
        this.board = board;
        this.state = GameState.IN_PROGRESS;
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
            return ValidationResult.error("Jogada inválida");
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






//
//
//public class Game extends SetOfNine {
//
//    List<SetOfNine> Game;
//
//    public Game(SetOfNine... lines) {
//        super();
//        this.Game.addAll(List.of(lines));
//    }
//
//
//    public List<SetOfNine> getGame() {
//        return Game;
//    }
//
//    public void setGame(List<SetOfNine> game) {
//        Game = game;
//    }
//
//
//    public static void main(String[] args) {
//                var gam = addGameTest();
//            try {
//                System.out.println("o jogo é real");
//            }finally {
//                System.out.println("OK");
//            }
//    }
//
//    public static Game addGameTest() {
//
//        SetOfNine lineOne = SetOfNine.of(
//                new UniqueField(3, true),
//                new UniqueField(5, true),
//                new UniqueField(4, false),
//                new UniqueField(6, false),
//                new UniqueField(7, true),
//                new UniqueField(8, false),
//                new UniqueField(9, false),
//                new UniqueField(1, false),
//                new UniqueField(2, false));
//
//        SetOfNine lineTwo = SetOfNine.of(
//                new UniqueField(6, true),
//                new UniqueField(7, false),
//                new UniqueField(2, false),
//                new UniqueField(1, true),
//                new UniqueField(9, true),
//                new UniqueField(5, true),
//                new UniqueField(3, false),
//                new UniqueField(4, false),
//                new UniqueField(8, false));
//
//        SetOfNine lineThree = SetOfNine.of(
//                new UniqueField(1, false),
//                new UniqueField(9, true),
//                new UniqueField(8, true),
//                new UniqueField(3, false),
//                new UniqueField(4, false),
//                new UniqueField(2, false),
//                new UniqueField(5, false),
//                new UniqueField(6, true),
//                new UniqueField(7, false));
//
//        SetOfNine lineFour = SetOfNine.of(
//                new UniqueField(8, true),
//                new UniqueField(5, false),
//                new UniqueField(9, false),
//                new UniqueField(7, false),
//                new UniqueField(6, true),
//                new UniqueField(1, false),
//                new UniqueField(4, false),
//                new UniqueField(2, false),
//                new UniqueField(3, true)
//        );
//
//        SetOfNine lineFive = SetOfNine.of(
//                new UniqueField(4, true),
//                new UniqueField(2, false),
//                new UniqueField(6, false),
//                new UniqueField(8, true),
//                new UniqueField(5, false),
//                new UniqueField(3, true),
//                new UniqueField(7, false),
//                new UniqueField(9, false),
//                new UniqueField(1, true)
//        );
//
//        SetOfNine lineSix = SetOfNine.of(
//                new UniqueField(7, true),
//                new UniqueField(1, false),
//                new UniqueField(3, false),
//                new UniqueField(9, false),
//                new UniqueField(2, true),
//                new UniqueField(4, false),
//                new UniqueField(8, false),
//                new UniqueField(5, false),
//                new UniqueField(6, true)
//        );
//
//        SetOfNine lineSeven = SetOfNine.of(
//                new UniqueField(9, false),
//                new UniqueField(6, true),
//                new UniqueField(1, false),
//                new UniqueField(5, false),
//                new UniqueField(3, false),
//                new UniqueField(7, false),
//                new UniqueField(2, true),
//                new UniqueField(8, true),
//                new UniqueField(4, false)
//        );
//
//        SetOfNine lineEight = SetOfNine.of(
//                new UniqueField(2, false),
//                new UniqueField(8, false),
//                new UniqueField(7, false),
//                new UniqueField(4, true),
//                new UniqueField(1, true),
//                new UniqueField(9, true),
//                new UniqueField(6, false),
//                new UniqueField(3, false),
//                new UniqueField(5, true)
//        );
//
//        SetOfNine lineNine = SetOfNine.of(
//                new UniqueField(3, false),
//                new UniqueField(4, false),
//                new UniqueField(5, false),
//                new UniqueField(2, false),
//                new UniqueField(8, true),
//                new UniqueField(6, false),
//                new UniqueField(1, false),
//                new UniqueField(7, false),
//                new UniqueField(9, true)
//        );
//
//        System.out.println(lineOne.toString());
//        System.out.println("--------------------------------------------");
//        System.out.println(lineTwo.toString());
//        System.out.println("--------------------------------------------");
//        System.out.println(lineThree.toString());
//        System.out.println("--------------------------------------------");
//        System.out.println("--------------------------------------------");
//        System.out.println(lineFour.toString());
//        System.out.println("--------------------------------------------");
//        System.out.println(lineFive.toString());
//        System.out.println("--------------------------------------------");
//        System.out.println(lineSix.toString());
//        System.out.println("--------------------------------------------");
//        System.out.println("--------------------------------------------");
//        System.out.println(lineSeven.toString());
//        System.out.println("--------------------------------------------");
//        System.out.println(lineEight.toString());
//        System.out.println("--------------------------------------------");
//        System.out.println(lineNine.toString());
//        Game newGame = new Game(lineOne, lineTwo, lineThree, lineFour, lineFive, lineSix, lineSeven, lineEight, lineNine);
//        return newGame;
//    }
//
//
////    public static void setGuessNumber(Integer line, Integer column, Integer number) {
////        var field =
////    }
//}
