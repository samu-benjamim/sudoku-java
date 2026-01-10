package com.br.samu.sudoko.service;

public class UniqueField {

    private Integer number;

    private Integer guessNumber;

    private boolean status;

    public UniqueField(Integer number, boolean status) {
        if (status) {
            this.guessNumber = number;
        } else {
            this.guessNumber = null;
        }
        this.number = number;
        this.status = status;
    }

    public UniqueField() {
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public Integer getGuessNumber() {
        return guessNumber;
    }

    public void setGuessNumber(Integer guessNumber) {
        this.guessNumber = guessNumber;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        if (this.status) {
            return "|" + number + "|";
        } else {
            return "| |";
        }
    }
}
