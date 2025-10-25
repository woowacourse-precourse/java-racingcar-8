package racingcar.util;

public class Validator {

    public static int parseToPositiveInt(String input) {
        try {
            return validate(Integer.parseInt(input));
        } catch(NumberFormatException exception) {
            throw new IllegalArgumentException();
        }
    }

    private static int validate(int input) {
        if (input < 0) {
            throw new IllegalArgumentException();
        }
        return input;
    }
}
