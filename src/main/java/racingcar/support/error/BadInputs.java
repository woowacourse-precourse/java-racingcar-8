package racingcar.support.error;

public class BadInputs {
    private BadInputs() {}

    public static IllegalArgumentException of(ErrorCode code) {
        return new IllegalArgumentException(code.message());
    }

    public static void throwError(ErrorCode code) {
        throw of(code);
    }
}
