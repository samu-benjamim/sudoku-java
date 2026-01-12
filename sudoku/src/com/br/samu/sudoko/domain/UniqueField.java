package com.br.samu.sudoko.domain;

public class UniqueField {

    private Integer number; // foi usado Integer e não int, pq Integer aceita receber o valor null

    private final boolean fixed;

    public UniqueField(Integer number, boolean fixed) {
        this.number = number;
        this.fixed = fixed;
    }

    public Integer getNumber() {
        return number;
    }

    public boolean isFixed() {
        return fixed;
    }

    public boolean isEpty() {
        return number == null;
    }

    public void setNumber(Integer value) {
        if (fixed){
            throw new IllegalStateException("Campo fixo não pode ser alterado"); //  caso execute o set, e o status seja fixo para o processo e apresenta uma msg
        }
        this.number = value;
    }

    public void clear() {
        if (fixed){
            throw new IllegalStateException("Campo fixo não pode ser limpo");
        }
        this.number = null;
    }
}
