package racingcar.model;

import java.text.MessageFormat;

public enum ExceptionMessage {
    INVALID_LENGTH_CAR_NAME(MessageFormat.format("자동차 이름이 너무 길어요. (최대 {0}글자)", Validator.CAR_NAME_MAX_LENGTH)),
    INVALID_CAR_LIST(MessageFormat.format("({0})를 기준으로 자동차 이름을 구분해주세요", Validator.OFFICIAL_DELIMITER)),
    NOT_NUMBER_TOTAL_TURN("시도 횟수는 숫자만 입력 가능해요"),
    INVALID_TOTAL_TURN(MessageFormat.format("시도 횟수는 {0} 이상 값만 입력 가능해요", Validator.TOTAL_TURN_MINIMUM))
    ;

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return this.message;
    }

    @Override
    public String toString() {
        return this.message;
    }
}
