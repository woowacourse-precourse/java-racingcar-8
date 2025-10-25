package racingcar.message;

public enum ExceptionMessage {
    EMPTY_INPUT("입력값이 비어있습니다.");

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
