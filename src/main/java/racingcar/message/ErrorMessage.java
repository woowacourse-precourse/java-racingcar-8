package racingcar.message;

public enum ErrorMessage {

    NUMBER_FORMAT_ERROR("시도 횟수는 숫자입니다."),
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
