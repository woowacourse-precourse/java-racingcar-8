package racingcar.exception;

public enum ErrorCode {
    ;


    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
