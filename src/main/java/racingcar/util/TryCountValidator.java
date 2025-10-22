package racingcar.util;

public final class TryCountValidator {

    private TryCountValidator() {}

    public static int validateTryCount(String input) {
        int count = parseInputAsNumber(input);
        validateIsPositive(count);
        return count;
    }

    private static int parseInputAsNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            Error.TRY_COUNT_NOT_A_NUMBER.throwException();
            return 0;
        }
    }

    private static void validateIsPositive(int count) {
        if (count <= 0) {
            Error.TRY_COUNT_NOT_POSITIVE.throwException();
        }
    }
}