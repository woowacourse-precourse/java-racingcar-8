package racingcar.message;

public enum ErrorMessage {

    TRY_COUNT_IS_NOT_POSITIVE_NUMBER("시도 횟수는 양수입니다."),
    ;

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

}
