package racingcar.exception;

public class ExceptionUtil {
    public static void throwIllegalArgumentException(GlobalError error) {
        throw new IllegalArgumentException(error.getMessage());
    }
}
