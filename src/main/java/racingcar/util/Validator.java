package racingcar.util;

public final class Validator {
    private Validator() {
    }

    public static void require(boolean condition) {
        if (!condition) {
            throw new IllegalArgumentException();
        }
    }
}