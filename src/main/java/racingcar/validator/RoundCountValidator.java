package racingcar.validator;

public class RoundCountValidator {
    private RoundCountValidator() {
    }

    public static int validate(String input) {
        int count = parseToInteger(input);
        validatePositive(count);
        return count;
    }

    private static int parseToInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private static void validatePositive(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException();
        }
    }
}
