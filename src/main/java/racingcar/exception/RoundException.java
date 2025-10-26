package racingcar.exception;

public enum RoundException implements ExceptionCode {

    INVALID_ROUND_NUMBER("시도할 횟수는 %d 이상의 정수여야 합니다.");
    ;

    private final String errorMessage;

    RoundException(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String getErrorMessage() {
        return errorMessage;
    }
}
