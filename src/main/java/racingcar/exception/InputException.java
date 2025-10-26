package racingcar.exception;

public enum InputException implements ExceptionCode {

    INVALID_CAR_NAMES_FORMAT("자동차 이름의 입력은 쉼표(,)로 구분하며, 각 이름은 한글/영어로 구성되어야 합니다."),
    INVALID_ROUND_NUMBER_FORMAT("시도 횟수는 숫자(정수)여야 합니다.");

    private final String errorMessage;

    InputException(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String getErrorMessage() {
        return errorMessage;
    }
}
