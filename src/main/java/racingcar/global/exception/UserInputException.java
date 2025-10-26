package racingcar.global.exception;

public class UserInputException extends IllegalArgumentException {

    private final ErrorCode errorCode;

    public UserInputException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public UserInputException(ErrorCode errorCode, Object... args) {
        super(errorCode.getMessage(args));
        this.errorCode = errorCode;
    }
}
