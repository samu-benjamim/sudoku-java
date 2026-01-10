package com.br.samu.sudoko.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;


public class SetOfNine {

    private List<UniqueField> conjunto;

    public SetOfNine() {
        this.conjunto = new ArrayList<>();
    }

    public SetOfNine(ArrayList<UniqueField> conjunto) {
        if (conjunto != null) {
            this.conjunto = new ArrayList<>(conjunto);
        } else {
            this.conjunto = new ArrayList<>();
        }
    }

    public ArrayList<UniqueField> getConjunto() {
        return new ArrayList<>(conjunto);
    }

    public void setConjunto(ArrayList<UniqueField> conjunto) {
        this.conjunto = conjunto;
    }

    @Override
    public String toString() {
        return conjunto.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SetOfNine setOfNine = (SetOfNine) o;
        return Objects.equals(conjunto, setOfNine.conjunto);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(conjunto);
    }

//    public static void addGameTest() {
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
//    }

    public static SetOfNine of(UniqueField... fields) {
        SetOfNine s = new SetOfNine();
        if (fields != null && fields.length > 0) {
            s.conjunto.addAll(Arrays.asList(fields));
        }
        return s;
    }

//    public static void main(String[] args) {
//        try {
//            addGameTest();
//        } catch (RuntimeException text) {
//            System.out.println("O conjunto é null");
//        }
//    }

}
