package com.br.samu.sudoko.service;

import java.util.List;

public class Game extends SetOfNine {

    List<SetOfNine> Game;

    public Game(SetOfNine... lines) {
        this.Game.addAll(List.of(lines));
    }


    public List<SetOfNine> getGame() {
        return Game;
    }

    public void setGame(List<SetOfNine> game) {
        Game = game;
    }


    public static void main(String[] args) {
        addGameTest();
    }

    public static void addGameTest() {

        SetOfNine lineOne = SetOfNine.of(
                new UniqueField(3, true),
                new UniqueField(5, true),
                new UniqueField(4, false),
                new UniqueField(6, false),
                new UniqueField(7, true),
                new UniqueField(8, false),
                new UniqueField(9, false),
                new UniqueField(1, false),
                new UniqueField(2, false));

        SetOfNine lineTwo = SetOfNine.of(
                new UniqueField(6, true),
                new UniqueField(7, false),
                new UniqueField(2, false),
                new UniqueField(1, true),
                new UniqueField(9, true),
                new UniqueField(5, true),
                new UniqueField(3, false),
                new UniqueField(4, false),
                new UniqueField(8, false));

        SetOfNine lineThree = SetOfNine.of(
                new UniqueField(1, false),
                new UniqueField(9, true),
                new UniqueField(8, true),
                new UniqueField(3, false),
                new UniqueField(4, false),
                new UniqueField(2, false),
                new UniqueField(5, false),
                new UniqueField(6, true),
                new UniqueField(7, false));

        SetOfNine lineFour = SetOfNine.of(
                new UniqueField(8, true),
                new UniqueField(5, false),
                new UniqueField(9, false),
                new UniqueField(7, false),
                new UniqueField(6, true),
                new UniqueField(1, false),
                new UniqueField(4, false),
                new UniqueField(2, false),
                new UniqueField(3, true)
        );

        SetOfNine lineFive = SetOfNine.of(
                new UniqueField(4, true),
                new UniqueField(2, false),
                new UniqueField(6, false),
                new UniqueField(8, true),
                new UniqueField(5, false),
                new UniqueField(3, true),
                new UniqueField(7, false),
                new UniqueField(9, false),
                new UniqueField(1, true)
        );

        SetOfNine lineSix = SetOfNine.of(
                new UniqueField(7, true),
                new UniqueField(1, false),
                new UniqueField(3, false),
                new UniqueField(9, false),
                new UniqueField(2, true),
                new UniqueField(4, false),
                new UniqueField(8, false),
                new UniqueField(5, false),
                new UniqueField(6, true)
        );

        SetOfNine lineSeven = SetOfNine.of(
                new UniqueField(9, false),
                new UniqueField(6, true),
                new UniqueField(1, false),
                new UniqueField(5, false),
                new UniqueField(3, false),
                new UniqueField(7, false),
                new UniqueField(2, true),
                new UniqueField(8, true),
                new UniqueField(4, false)
        );

        SetOfNine lineEight = SetOfNine.of(
                new UniqueField(2, false),
                new UniqueField(8, false),
                new UniqueField(7, false),
                new UniqueField(4, true),
                new UniqueField(1, true),
                new UniqueField(9, true),
                new UniqueField(6, false),
                new UniqueField(3, false),
                new UniqueField(5, true)
        );

        SetOfNine lineNine = SetOfNine.of(
                new UniqueField(3, false),
                new UniqueField(4, false),
                new UniqueField(5, false),
                new UniqueField(2, false),
                new UniqueField(8, true),
                new UniqueField(6, false),
                new UniqueField(1, false),
                new UniqueField(7, false),
                new UniqueField(9, true)
        );

        System.out.println(lineOne.toString());
        System.out.println("--------------------------------------------");
        System.out.println(lineTwo.toString());
        System.out.println("--------------------------------------------");
        System.out.println(lineThree.toString());
        System.out.println("--------------------------------------------");
        System.out.println("--------------------------------------------");
        System.out.println(lineFour.toString());
        System.out.println("--------------------------------------------");
        System.out.println(lineFive.toString());
        System.out.println("--------------------------------------------");
        System.out.println(lineSix.toString());
        System.out.println("--------------------------------------------");
        System.out.println("--------------------------------------------");
        System.out.println(lineSeven.toString());
        System.out.println("--------------------------------------------");
        System.out.println(lineEight.toString());
        System.out.println("--------------------------------------------");
        System.out.println(lineNine.toString());
        Game newGame = new Game(lineOne, lineTwo, lineThree, lineFour, lineFive, lineSix, lineSeven, lineEight, lineNine);
    }


//    public static void setGuessNumber(Integer line, Integer column, Integer number) {
//        var field =
//    }
}
