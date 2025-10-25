package racingcar.exception;

public enum ErrorCode {

    INVALID_CAR_NAME("잘못된 자동차 이름 형식");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
