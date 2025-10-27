package racingcar.domain;

import racingcar.constants.Messages;

public class InputValidator {
    public static void validateCarNamesInput(String userInput) {
        if (userInput.isEmpty()) {
            throw new IllegalArgumentException(Messages.CAR_NAME_INPUT_FORMAT_ERROR.get());
        }
    }

    public static void validateRoundsInput(String userInput) {
        if (userInput.isEmpty()) {
            throw new IllegalArgumentException(Messages.ROUNDS_INPUT_FORMAT_ERROR.get());
        }

        if (containsNonDigit(userInput)) {
            throw new IllegalArgumentException(Messages.ROUNDS_INPUT_CHARACTER_ERROR.get());
        }
    }

    private static boolean containsNonDigit(String userInput) {
        return !userInput.chars()
                .allMatch(ch -> ('0' <= ch) && (ch <= '9'));
    }
}
