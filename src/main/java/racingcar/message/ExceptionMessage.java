package racingcar.message;

public enum ExceptionMessage {
    EMPTY_INPUT("입력값이 비어있습니다."),
    INVALID_NAME_LENGTH("길이는 5자 이하여야 합니다.");

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
