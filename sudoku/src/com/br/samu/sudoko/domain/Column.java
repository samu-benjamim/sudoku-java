package com.br.samu.sudoko.domain;

public class Column {

    private final int index;

    private final SetOfNine set;

    public Column(int index, SetOfNine set) {
        this.index = index;
        this.set = set;
    }

    public int getIndex() {
        return index;
    }

    public SetOfNine getSet() {
        return set;
    }

}
