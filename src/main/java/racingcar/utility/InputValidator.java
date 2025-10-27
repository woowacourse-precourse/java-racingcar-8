package racingcar.utility;

import racingcar.Constant;

public class InputValidator {

    private InputValidator() {}

    public static void validateCarNames(String input) {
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

    public static void validateTotalRounds(String input) {
        try {
            int Rounds = Integer.parseInt(input);
            if (Rounds <= 0) {
                throw new IllegalArgumentException();
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }
}