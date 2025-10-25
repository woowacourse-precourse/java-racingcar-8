package racingcar.exception;

public enum ErrorMessage {
    INVALID_NAME_LENGTH("자동차 이름은 1자 이상 5자 이하만 가능합니다."),
    EMPTY_CAR_NAME("자동차 이름을 입력해야 합니다."),
    TRIAL_COUNT_NOT_A_POSITIVE_NUMBER("시도 횟수는 양의 정수여야 합니다."),
    TRIAL_COUNT_NOT_A_NUMBER("시도 횟수가 유효한 숫자가 아닙니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
}