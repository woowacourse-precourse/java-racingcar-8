package racingcar.exception;

public enum ErrorMessage {

    // 자동차 이름관련
    EMPTY_CAR_NAME("차 이름은 비어있을 수 없습니다."),
    INVALID_CAR_NAME_LENGTH("차 이름은 1글자 이상 5글자 이하여야 합니다."),
    INVALID_CAR_NAME_FORMAT("차 이름으로 특수문자나, 숫자는 사용할 수 없습니다."),


    // 시도횟수 관련
    INVALID_ATTEMPT_COUNT_FORMAT("시도 횟수는 숫자여야 합니다."),
    INVALID_ATTEMPT_COUNT_RANGE("시도 횟수는 1회 이상이어햐 합니다."),
    ;


    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR]" + message;
    }
}
