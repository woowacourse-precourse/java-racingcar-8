package racingcar.constants;

public enum ErrorConstants {
    EMPTY_CAR_NAME_ERROR("자동차 이름을 입력해주세요."),
    INVALID_CAR_NAME_ERROR("자동차 이름은 비어있을 수 없습니다."),
    CAR_NAME_TOO_LONG_ERROR("자동차 이름은 5자 이하여야 합니다."),
    EMPTY_ATTEMPT_COUNT_ERROR("시도 횟수를 입력해주세요."),
    INVALID_ATTEMPT_COUNT_ERROR("시도 횟수는 1 이상이어야 합니다."),
    NON_NUMERIC_ATTEMPT_COUNT_ERROR("시도 횟수는 숫자여야 합니다."),
    EMPTY_CAR_NAMES_ERROR("자동차 이름이 비어있습니다.");

    private final String errorMessage;

    ErrorConstants(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
