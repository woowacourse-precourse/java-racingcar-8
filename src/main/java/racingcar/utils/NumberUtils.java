package racingcar.utils;

public class NumberUtils {

    private NumberUtils() {
    }

    public static long toLong(String number) {
        try {
            return Long.parseLong(number);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("input is not number.");
        }
    }
}
