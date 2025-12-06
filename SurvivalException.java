package model;

public class SurvivalException extends Exception {
    public SurvivalException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "ОШИБКА ВЫЖИВАНИЯ: " + super.getMessage();
    }
}