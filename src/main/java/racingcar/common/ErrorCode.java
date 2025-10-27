package racingcar.common;

public enum ErrorCode {
    EMPTY_CAR_INPUT("자동차를 입력하지 않았습니다."),
    WRONG_CAR_INPUT("올바르지 않은 자동차 이름입니다."),
    INVALID_CAR_NAME_LENGTH("자동차 이름은 5자 이하여야 합니다."),
    EMPTY_COUNT_INPUT("주어진 횟수가 1보다 작습니다."),
    WRONG_COUNT_INPUT("올바르지 않은 횟수입니다.");

    private final String errorMessage;

    ErrorCode(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}