package com.br.samu.sudoko.domain;

public class ValidationResult {

    private  final boolean vaid;

    private  final String massage;

    public ValidationResult(boolean vaid, String massage) {
        this.vaid = vaid;
        this.massage = massage;
    }

    public boolean isVaid() {
        return vaid;
    }

    public String getMassage() {
        return massage;
    }

    public static ValidationResult ok() {
        return new ValidationResult(true, "OK");
    }

    public static ValidationResult error(String msg) {
        return new ValidationResult(false, msg);
    }
}
