package racingcar.utility;

import racingcar.Constant;

public class InputValidator {

    private InputValidator() {}

    public static void validateNames(String input) {
        String[] names = input.split(Constant.NAME_DELIMITER);

        for (String name : names) {
            String trimmedName = name.trim();

            if (trimmedName.isEmpty()) {
                throw new IllegalArgumentException();
            }
            if (trimmedName.contains(" ")) {
                throw new IllegalArgumentException();
            }
            if (trimmedName.length() > Constant.MAX_NAME_LENGTH) {
                throw new IllegalArgumentException();
            }
        }
    }

    public static void validateTryCount(String input) {
        try {
            int count = Integer.parseInt(input);
            if (count <= 0) {
                throw new IllegalArgumentException();
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }
}