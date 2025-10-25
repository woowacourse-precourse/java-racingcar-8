package racingcar.exception;

public class InvalidAttemptCountException extends IllegalArgumentException {
    private static final String MESSAGE = "시도 횟수는 1 이상이어야 합니다.";

    public InvalidAttemptCountException() {
        super(MESSAGE);
    }
}
