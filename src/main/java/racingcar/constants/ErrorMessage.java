package racingcar.constants;

public enum ErrorMessage {
    CAR_NAME_TOO_LONG("자동차 이름은 5자 이하만 가능합니다."),
    CAR_NAME_INVALID_CHARACTERS("자동차 이름은 알파벳만 가능합니다."),
    INVALID_ATTEMPT_COUNT("시도 횟수는 0 이상의 정수여야 합니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
