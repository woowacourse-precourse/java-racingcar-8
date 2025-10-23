package racingcar.validator;

import racingcar.constant.Constants;

public class InputValidators {
    public static boolean isNonEmpty(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException();
        }
        return true;
    }

    public static boolean isNumeric(String input) {
        if (!input.matches(Constants.NUMERIC_REGEX)) {
            throw new IllegalArgumentException();
        }
        return true;
    }
}
