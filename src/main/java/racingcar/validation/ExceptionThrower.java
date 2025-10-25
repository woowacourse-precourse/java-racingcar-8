package racingcar.validation;

public class ExceptionThrower {

    public static void illegalArgument(String message) {
        throw new IllegalArgumentException(message);
    }
}
