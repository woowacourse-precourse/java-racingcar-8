package racingcar;

public enum ErrorMessages {
    INVALID_NAME_LENGTH("자동차 이름은 5자 이하여야 합니다."),
    INVALID_NUMBER_INPUT("숫자만 입력 가능합니다."),
    INVALID_GENERAL_INPUT("잘못된 입력입니다.");

    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
