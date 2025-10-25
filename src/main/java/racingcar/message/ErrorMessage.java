package racingcar.message;

public enum ErrorMessage {

    TRY_COUNT_IS_NOT_POSITIVE_NUMBER("시도 횟수는 양수입니다."),

    CAR_NAME_IS_NOT_BLANK("자동차 이름은 빈 문자열일 수 없습니다."),
    CAR_NAME_MAX_LENGTH_IS_5("자동차 이름은 5글자 이하입니다."),
    ;

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

}
