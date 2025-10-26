package racingcar.exception;

public enum InputException implements ExceptionCode {

    INVALID_CAR_NAMES_FORMAT("자동차 이름 형식이 올바르지 않습니다. (입력은 쉼표(,)를 기준으로 구분되어야 합니다)"),
    INVALID_ROUND_NUMBER_FORMAT("시도할 횟수는 숫자(정수)여야 합니다.");

    private final String errorMessage;

    InputException(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String getErrorMessage() {
        return errorMessage;
    }
}
